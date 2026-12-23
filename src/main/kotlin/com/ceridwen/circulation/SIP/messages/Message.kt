package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.codec.SipRegistries
import com.ceridwen.circulation.SIP.codec.Wire
import com.ceridwen.circulation.SIP.exceptions.ChecksumError
import com.ceridwen.circulation.SIP.exceptions.InvalidFieldLength
import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
import com.ceridwen.circulation.SIP.exceptions.MessageNotUnderstood
import com.ceridwen.circulation.SIP.exceptions.SequenceError
import java.io.Serializable

abstract class Message : Serializable {
    var sequenceCharacter: Char? = null
        @JvmName("getSequenceCharacter")
        get
        @JvmName("setSequenceCharacter")
        set

    val extraTaggedFields: MutableMap<String, String> = LinkedHashMap()

    @Throws(MandatoryFieldOmitted::class, InvalidFieldLength::class, MessageNotUnderstood::class)
    open fun encode(): String = encode(sequenceCharacter)

    @Throws(MandatoryFieldOmitted::class, InvalidFieldLength::class, MessageNotUnderstood::class)
    open fun encode(autoPop: Boolean): String = encode(sequenceCharacter, autoPop)

    @Throws(MandatoryFieldOmitted::class, InvalidFieldLength::class, MessageNotUnderstood::class)
    open fun encode(sequence: Char?): String {
        val pop = System.getProperty(PROP_AUTOPOPULATE, PROP_AUTOPOPULATE_BIDIRECTIONAL)
        val autoPop = pop.equals(PROP_AUTOPOPULATE_ENCODE, true) || pop.equals(PROP_AUTOPOPULATE_DEFAULT, true)
        return encode(sequence, autoPop)
    }

    @Throws(MandatoryFieldOmitted::class, InvalidFieldLength::class, MessageNotUnderstood::class)
    open fun encode(sequence: Char?, autoPop: Boolean): String {
        val order = System.getProperty(PROP_VARIABLE_FIELD_ORDERING, PROP_VARIABLE_FIELD_ORDERING_DEFAULT)
        val specification = order.equals(PROP_VARIABLE_FIELD_ORDERING_SPECIFICATION, true)
        val body = SipRegistries.codecFor(javaClass).encodeBody(this, autoPop, specification)
        return addChecksum(body, sequence)
    }

    override fun toString(): String = runCatching {
        val masked = encode(sequenceCharacter, true)
            .replace(SENSITIVE_TAG_PATTERN, "$1***|")
        "${javaClass.simpleName}[$masked]"
    }.getOrElse { javaClass.name }

    protected open fun addChecksum(command: String, sequence: Char?): String {
        if (sequence == null) {
            return command
        }
        val prefix = "AY$sequence" + "AZ"
        return try {
            command + prefix + Wire.calculateChecksum(command + prefix)
        } catch (_: Exception) {
            command
        }
    }

    companion object {
        @JvmField
        val serialVersionUID: Long = 1609258005567594730L

        private val SENSITIVE_TAG_PATTERN = Regex("(AC|AD|CO)[^|]*\\|")

        const val PROP_CHARSET: String = "com.ceridwen.circulation.SIP.charset"
        const val PROP_AUTOPOPULATE: String = "com.ceridwen.circulation.SIP.messages.AutoPopulationEmptyRequiredFields"
        const val PROP_VARIABLE_FIELD_ORDERING: String = "com.ceridwen.circulation.SIP.VariableFieldOrdering"
        const val PROP_AUTOPOPULATE_OFF: String = "off"
        const val PROP_AUTOPOPULATE_DECODE: String = "decode"
        const val PROP_AUTOPOPULATE_ENCODE: String = "encode"
        const val PROP_AUTOPOPULATE_BIDIRECTIONAL: String = "bidirectional"
        const val PROP_AUTOPOPULATE_DEFAULT: String = PROP_AUTOPOPULATE_BIDIRECTIONAL
        const val PROP_VARIABLE_FIELD_ORDERING_ALPHABETICAL: String = "alphabetical"
        const val PROP_VARIABLE_FIELD_ORDERING_SPECIFICATION: String = "specification"
        const val PROP_VARIABLE_FIELD_ORDERING_DEFAULT: String = PROP_VARIABLE_FIELD_ORDERING_ALPHABETICAL

        @JvmStatic
        fun getCharsetEncoding(): String = Wire.charsetEncoding()

        @JvmStatic
        @Throws(java.io.UnsupportedEncodingException::class)
        fun calculateChecksum(data: String): String = Wire.calculateChecksum(data)

        @JvmStatic
        @Throws(
            MandatoryFieldOmitted::class,
            ChecksumError::class,
            SequenceError::class,
            MessageNotUnderstood::class,
        )
        fun decode(message: String, sequence: Char?, checksumCheck: Boolean): Message {
            val pop = System.getProperty(PROP_AUTOPOPULATE, PROP_AUTOPOPULATE_BIDIRECTIONAL)
            val autoPop = pop.equals(PROP_AUTOPOPULATE_DECODE, true) || pop.equals(PROP_AUTOPOPULATE_DEFAULT, true)
            return decode(message, sequence, checksumCheck, autoPop)
        }

        @JvmStatic
        @Throws(
            MandatoryFieldOmitted::class,
            ChecksumError::class,
            SequenceError::class,
            MessageNotUnderstood::class,
        )
        fun decode(message: String?, sequence: Char?, checksumCheck: Boolean, autoPop: Boolean): Message {
            if (checksumCheck) {
                if (message == null || !Wire.checkChecksum(message)) {
                    throw ChecksumError()
                }
            }
            val sequenceCharacter = Wire.sequenceCharacter(message)
            if (sequence != null && sequenceCharacter != null && sequence != sequenceCharacter) {
                throw SequenceError()
            }
            if (message == null || message.length < 2) {
                throw MessageNotUnderstood()
            }
            val command = message.substring(0, 2)
            val codec = SipRegistries.codecForCommand(command) ?: throw MessageNotUnderstood()
            val decoded = codec.newMessage()
            codec.decodeBody(decoded, message, autoPop)
            decoded.sequenceCharacter = sequenceCharacter
            return decoded
        }
    }
}
