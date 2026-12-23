package com.ceridwen.circulation.SIP.processor

import com.google.devtools.ksp.processing.CodeGenerator
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.KSPLogger
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.processing.SymbolProcessorProvider
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSAnnotation
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSType
import com.google.devtools.ksp.validate

class SipSymbolProcessorProvider : SymbolProcessorProvider {
    override fun create(environment: SymbolProcessorEnvironment): SymbolProcessor =
        SipSymbolProcessor(environment.codeGenerator, environment.logger)
}

class SipSymbolProcessor(
    private val codeGenerator: CodeGenerator,
    private val logger: KSPLogger,
) : SymbolProcessor {
    private var generated = false

    override fun process(resolver: Resolver): List<KSAnnotated> {
        if (generated) {
            return emptyList()
        }
        val annotated = resolver.getSymbolsWithAnnotation(SIP_MESSAGE).toList()
        val deferred = annotated.filter { !it.validate() }
        val classes = annotated.filterIsInstance<KSClassDeclaration>().filter { it.validate() }
        if (deferred.isNotEmpty()) {
            return deferred
        }
        if (classes.isEmpty()) {
            return emptyList()
        }
        val models = classes.map { parse(it) }.sortedBy { it.simpleName }
        val commands = mutableMapOf<String, MessageModel>()
        for (model in models) {
            val previous = commands.put(model.command, model)
            if (previous != null) {
                logger.error(
                    "Duplicate SIP command ${model.command} on ${model.simpleName} and ${previous.simpleName}",
                    model.declaration,
                )
            }
        }
        if (models.any { it.failed }) {
            return deferred
        }
        val files = models.mapNotNull { it.declaration.containingFile }.toTypedArray()
        val hash = models.joinToString(",") { it.qualifiedName }.hashCode().toUInt().toString(16)
        val provider = "SipRegistryProvider_$hash"
        val out = codeGenerator.createNewFile(
            Dependencies(true, *files),
            GENERATED,
            "GeneratedSipCodecs_$hash",
        )
        out.bufferedWriter().use { it.write(render(models, provider)) }
        val service = codeGenerator.createNewFileByPath(
            Dependencies(true, *files),
            "META-INF/services/com.ceridwen.circulation.SIP.annotations.CodecRegistrationProvider",
            "",
        )
        service.bufferedWriter().use { it.write("$GENERATED.$provider\n") }
        generated = true
        return deferred
    }

    private fun parse(declaration: KSClassDeclaration): MessageModel {
        val command = declaration.annotations.first { it.fqn() == SIP_MESSAGE }.string("command")
        if (command.isEmpty()) {
            logger.error("${declaration.simpleName.asString()} has an empty @SipMessage command", declaration)
        }
        val ctor = declaration.primaryConstructor
        if (ctor != null && ctor.parameters.any { !it.hasDefault }) {
            logger.error(
                "${declaration.simpleName.asString()} must have a no-argument constructor",
                declaration,
            )
        }
        val fields = mutableListOf<FieldModel>()
        val tags = mutableSetOf<String>()
        var cursor = 2
        val positioned = mutableListOf<FieldModel>()
        var failed = command.isEmpty()
        for (prop in declaration.getAllProperties()) {
            if (prop.parentDeclaration != declaration) {
                continue
            }
            val pos = prop.annotations.firstOrNull { it.fqn() == SIP_POSITIONED }
            val tag = prop.annotations.firstOrNull { it.fqn() == SIP_TAGGED }
            if (pos == null && tag == null) {
                continue
            }
            if (pos != null && tag != null) {
                logger.error("${prop.simpleName.asString()} has both positioned and tagged annotations", prop)
                failed = true
                continue
            }
            val type = prop.type.resolve()
            val kind = kindOf(type)
            if (kind == null) {
                logger.error("Unsupported SIP field type ${type.declaration.qualifiedName?.asString()}", prop)
                failed = true
                continue
            }
            val name = prop.simpleName.asString()
            if (pos != null) {
                val start = pos.int("start")
                val end = pos.int("end")
                val policy = pos.policy("policy")
                if (end < start) {
                    logger.error("$name positioned end is before start", prop)
                    failed = true
                }
                val width = end - start + 1
                val overlap = positioned.any { start <= it.end && end >= it.start }
                if (overlap) {
                    logger.error("$name overlaps another fixed field", prop)
                    failed = true
                }
                if (start != cursor) {
                    logger.error("$name fixed field starts at $start, expected $cursor", prop)
                    failed = true
                }
                cursor = end + 1
                val field = FieldModel(name, kind, type.declaration.qualifiedName!!.asString(), policy, start, end, "", width, true)
                positioned += field
                fields += field
            } else {
                val tagName = tag!!.string("tag")
                val length = tag.int("length")
                val policy = tag.policy("policy")
                if (tagName.length != 2) {
                    logger.error("$name tag must be two characters", prop)
                    failed = true
                }
                if (!tags.add(tagName)) {
                    logger.error("Duplicate tag $tagName", prop)
                    failed = true
                }
                fields += FieldModel(name, kind, type.declaration.qualifiedName!!.asString(), policy, -1, -1, tagName, length, false)
            }
        }
        return MessageModel(
            declaration,
            declaration.simpleName.asString(),
            declaration.qualifiedName!!.asString(),
            command,
            fields,
            failed,
        )
    }

    private fun kindOf(type: KSType): String? {
        val qn = type.declaration.qualifiedName?.asString()
        return when (qn) {
            "kotlin.Boolean" -> "BOOL"
            "kotlin.Int" -> "INT"
            "kotlin.String" -> "STR"
            "java.util.Date" -> "DATE"
            "kotlin.Array" -> {
                val arg = type.arguments.firstOrNull()?.type?.resolve()?.declaration?.qualifiedName?.asString()
                if (arg == "kotlin.String") "ARR" else null
            }
            else -> {
                val decl = type.declaration as? KSClassDeclaration ?: return null
                when {
                    decl.extends("com.ceridwen.circulation.SIP.types.flagfields.AbstractFlagField") -> "FLAG"
                    decl.extends("com.ceridwen.circulation.SIP.types.enumerations.AbstractEnumeration") -> "ENUM"
                    else -> null
                }
            }
        }
    }

    private fun render(models: List<MessageModel>, provider: String): String {
        val codecs = models.joinToString("\n\n") { renderCodec(it) }
        val list = models.joinToString(", ") { "${it.simpleName}Codec" }
        return """
            |@file:Suppress("UNUSED_EXPRESSION")
            |package com.ceridwen.circulation.SIP.generated
            |
            |import com.ceridwen.circulation.SIP.annotations.CodecRegistration
            |import com.ceridwen.circulation.SIP.annotations.CodecRegistrationProvider
            |import com.ceridwen.circulation.SIP.codec.Wire
            |import com.ceridwen.circulation.SIP.exceptions.InvalidFieldLength
            |import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
            |import com.ceridwen.circulation.SIP.fields.FieldPolicy
            |
            |$codecs
            |
            |class $provider : CodecRegistrationProvider {
            |    override fun registrations(): List<CodecRegistration> = listOf($list)
            |}
            |
        """.trimMargin()
    }

    private fun renderCodec(model: MessageModel): String {
        val encode = model.fields.joinToString("\n") { encodeField(it) }
        val decodePos = model.fields.filter { it.positioned }.joinToString("\n") { decodePositioned(it) }
        val decodeTag = model.fields.filter { !it.positioned }.joinToString("\n") { decodeTagArm(it) }
        val required = model.fields.joinToString("\n") { requiredCheck(it) }
        val endExpr = model.fields.filter { it.positioned }.joinToString("\n") { "        if (fixedEnd < ${it.end}) fixedEnd = ${it.end}" }
        return """
            |object ${model.simpleName}Codec : CodecRegistration {
            |    override val command: String = "${model.command}"
            |    override val messageClassName: String = "${model.qualifiedName}"
            |    override fun newMessage(): Any = ${model.qualifiedName}()
            |    override fun encodeBody(message: Any, autoPop: Boolean, specificationOrder: Boolean): String {
            |        val msg = message as ${model.qualifiedName}
            |        val body = StringBuilder("${model.command}")
            |        val fixed = sortedMapOf<Int, String>()
            |        val tags = mutableListOf<Pair<String, Array<String>>>()
            |$encode
            |        for ((start, text) in fixed) {
            |            if (fixed.containsKey(start) && body.length != start) {
            |                throw AssertionError("Positioning error inserting field at " + start + " for class " + msg.javaClass.name)
            |            }
            |            body.append(text)
            |        }
            |        val ordered = if (specificationOrder) tags else tags.sortedBy { it.first }
            |        for ((tag, values) in ordered) {
            |            for (value in values) {
            |                body.append(tag).append(value).append('|')
            |            }
            |        }
            |        return body.toString()
            |    }
            |    override fun decodeBody(message: Any, frame: String, autoPop: Boolean) {
            |        val msg = message as ${model.qualifiedName}
            |        var fixedEnd = 2
            |$decodePos
            |$endExpr
            |        val seen = HashMap<String, MutableList<String>>()
            |        for ((tag, data) in Wire.parseTags(frame, fixedEnd + 1)) {
            |            val bucket = seen.getOrPut(tag) { mutableListOf() }
            |            bucket += data
            |        }
            |$decodeTag
            |$required
            |    }
            |}
        """.trimMargin()
    }

    private fun encodeField(field: FieldModel): String {
        val raw = rawExpr(field, "msg.${field.name}")
        return if (field.positioned) {
            val strict = field.kind == "BOOL" || field.kind == "DATE" || field.kind == "INT"
            """
            |        run {
            |            val raw = $raw
            |            val text = raw ?: ""
            |            val width = ${field.end - field.start + 1}
            |            if (text.length > width) throw InvalidFieldLength("${field.name}", width)
            |            if ($strict && text.isNotEmpty() && text.length != width) {
            |                throw AssertionError("FixedFieldDescriptor for ${field.name}, start/end (${field.start},${field.end}) invalid")
            |            }
            |            if (fixed.containsKey(${field.start})) {
            |                throw AssertionError("Positioning error inserting field at ${field.start}")
            |            }
            |            fixed[${field.start}] = Wire.pad(text, width)
            |        }
            """.trimMargin()
        } else {
            val kind = if (field.kind == "STR" || field.kind == "ARR") "Wire.ValueKind.STRING" else "Wire.ValueKind.OTHER"
            val values = if (field.kind == "ARR") raw else "Wire.asValues($raw)"
            """
            |        Wire.collectTag(tags, "${field.tag}", $values, ${field.length}, "${field.name}", $kind, FieldPolicy.${field.policy})
            """.trimMargin()
        }
    }

    private fun rawExpr(field: FieldModel, access: String): String {
        val policy = "FieldPolicy.${field.policy}"
        val length = if (field.positioned) field.end - field.start + 1 else field.length
        return when (field.kind) {
            "BOOL" -> {
                val style = when {
                    field.name.equals("ok", true) -> "Wire.BoolStyle.OK"
                    field.name.equals("magneticMedia", true) -> "Wire.BoolStyle.MAGNETIC"
                    else -> "Wire.BoolStyle.YN"
                }
                "Wire.encodeBoolean($access, \"${field.name}\", $policy, autoPop, $style)"
            }
            "DATE" -> "Wire.encodeDate($access, \"${field.name}\", $policy, autoPop)"
            "INT" -> "Wire.encodeInt($access, $length, \"${field.name}\", $policy, autoPop)"
            "ARR" -> "Wire.encodeArray($access)"
            "ENUM" -> "Wire.encodeObject($access, \"${field.name}\", $policy, autoPop) { ${field.typeName}.values()[0].toString() }"
            else -> "Wire.encodeObject($access, \"${field.name}\", $policy, autoPop, null)"
        }
    }

    private fun decodePositioned(field: FieldModel): String {
        val assign = assign(field, "value")
        return """
            |        run {
            |            val value = if (frame.length > ${field.end}) frame.substring(${field.start}, ${field.end + 1}) else {
            |                if (!autoPop) throw MandatoryFieldOmitted("${field.name}")
            |                ""
            |            }
            |            $assign
            |        }
        """.trimMargin()
    }

    private fun decodeTagArm(field: FieldModel): String {
        val data = if (field.kind == "ARR") {
            """
            |        seen["${field.tag}"]?.forEach { data ->
            |            val current = msg.${field.name}
            |            msg.${field.name} = if (current == null) arrayOf(data) else current + data
            |        }
            """.trimMargin()
        } else {
            """
            |        seen["${field.tag}"]?.lastOrNull()?.let { data ->
            |            ${assign(field, "data")}
            |        }
            """.trimMargin()
        }
        return data
    }

    private fun assign(field: FieldModel, expr: String): String = when (field.kind) {
        "BOOL" -> "msg.${field.name} = Wire.parseBoolean($expr)"
        "DATE" -> "msg.${field.name} = Wire.parseDate($expr)"
        "INT" -> "msg.${field.name} = Wire.parseInt($expr)"
        "STR" -> "msg.${field.name} = $expr"
        "FLAG" -> "msg.${field.name} = ${field.typeName}($expr)"
        "ENUM" -> "msg.${field.name} = ${field.typeName}.values().firstOrNull()?.getKey($expr) as ${field.typeName}?"
        else -> "msg.${field.name} = $expr"
    }

    private fun requiredCheck(field: FieldModel): String {
        if (field.name.equals("magneticMedia", true)) {
            return ""
        }
        if (field.policy != "REQUIRED") {
            return ""
        }
        val fill = when (field.kind) {
            "BOOL" -> "msg.${field.name} = false"
            "STR" -> "msg.${field.name} = \"\""
            "FLAG" -> "msg.${field.name} = ${field.typeName}(\"\")"
            "ENUM" -> "msg.${field.name} = ${field.typeName}.values().firstOrNull()?.getKey(\"\") as ${field.typeName}?"
            else -> "Unit"
        }
        return """
            |        if (msg.${field.name} == null) {
            |            if (!autoPop) throw MandatoryFieldOmitted("${field.name}")
            |            $fill
            |        }
        """.trimMargin()
    }

    private fun KSAnnotation.fqn(): String = annotationType.resolve().declaration.qualifiedName?.asString() ?: ""

    private fun KSAnnotation.string(name: String): String = arguments.first { it.name?.asString() == name }.value as String

    private fun KSAnnotation.int(name: String): Int = (arguments.first { it.name?.asString() == name }.value as Number).toInt()

    private fun KSAnnotation.policy(name: String): String {
        val value = arguments.first { it.name?.asString() == name }.value
        return when (value) {
            is KSType -> value.declaration.simpleName.asString()
            else -> value.toString().substringAfterLast('.')
        }
    }

    private fun KSClassDeclaration.extends(qualified: String): Boolean {
        if (qualifiedName?.asString() == qualified) return true
        return superTypes.any { sup ->
            val decl = sup.resolve().declaration as? KSClassDeclaration ?: return@any false
            decl.qualifiedName?.asString() == qualified || decl.extends(qualified)
        }
    }

    private data class MessageModel(
        val declaration: KSClassDeclaration,
        val simpleName: String,
        val qualifiedName: String,
        val command: String,
        val fields: List<FieldModel>,
        val failed: Boolean,
    )

    private data class FieldModel(
        val name: String,
        val kind: String,
        val typeName: String,
        val policy: String,
        val start: Int,
        val end: Int,
        val tag: String,
        val length: Int,
        val positioned: Boolean,
    )

    companion object {
        private const val SIP_MESSAGE = "com.ceridwen.circulation.SIP.annotations.SipMessage"
        private const val SIP_POSITIONED = "com.ceridwen.circulation.SIP.annotations.SipPositionedField"
        private const val SIP_TAGGED = "com.ceridwen.circulation.SIP.annotations.SipTaggedField"
        private const val GENERATED = "com.ceridwen.circulation.SIP.generated"
    }
}
