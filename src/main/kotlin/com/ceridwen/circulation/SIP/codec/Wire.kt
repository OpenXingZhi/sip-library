package com.ceridwen.circulation.SIP.codec

import com.ceridwen.circulation.SIP.exceptions.InvalidFieldLength
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import com.ceridwen.circulation.SIP.messages.Message
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date

object Wire {
    enum class BoolStyle { YN, OK, MAGNETIC }
    enum class ValueKind { STRING, OTHER }

    private const val DATE_PATTERN = "yyyyMMdd    HHmmss"

    fun charsetEncoding(): String =
        System.getProperty(Message.PROP_CHARSET, "cp850")

    fun mangleDate(date: Date): String = SimpleDateFormat(DATE_PATTERN).format(date)

    fun demangleDate(date: String): Date? = try {
        SimpleDateFormat(DATE_PATTERN).parse(date)
    } catch (_: ParseException) {
        null
    }

    fun calculateChecksum(data: String): String {
        val bytes = data.toByteArray(charset(charsetEncoding()))
        var checksum = 0
        for (b in bytes) {
            checksum += b.toInt() and 0xff
        }
        checksum = -checksum and 0xffff
        return String.format("%04X", checksum)
    }

    fun checkChecksum(message: String): Boolean {
        if (message.length < 6) {
            return false
        }
        try {
            val tail = message.substring(message.length - 6)
            if (!tail.startsWith("AZ")) {
                return true
            }
            val truncated = message.substring(0, message.length - 4)
            val check = tail.substring(2)
            return calculateChecksum(truncated).equals(check, ignoreCase = true)
        } catch (_: java.io.UnsupportedEncodingException) {
            return true
        }
    }

    fun sequenceCharacter(message: String?): Char? {
        if (message == null || message.length < 9) {
            return null
        }
        return try {
            val tail = message.substring(message.length - 9)
            if (!tail.startsWith("AY")) {
                null
            } else {
                tail[2]
            }
        } catch (_: Exception) {
            null
        }
    }

    fun pad(input: String, width: Int): String {
        val ret = StringBuilder(input)
        while (ret.length <= width - 1) {
            ret.append(' ')
        }
        return ret.toString()
    }

    fun encodeBoolean(value: Boolean?, name: String, policy: FieldPolicy, autoPop: Boolean, style: BoolStyle): String? {
        if (value == null) {
            if (policy == FieldPolicy.REQUIRED) {
                if (style == BoolStyle.MAGNETIC) {
                    return "U"
                }
                if (!autoPop) {
                    throw com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted(name)
                }
                return if (style == BoolStyle.OK) "0" else "N"
            }
            return null
        }
        return when (style) {
            BoolStyle.OK -> if (value) "1" else "0"
            else -> if (value) "Y" else "N"
        }
    }

    fun encodeDate(value: Date?, name: String, policy: FieldPolicy, autoPop: Boolean): String? {
        if (value != null) {
            return mangleDate(value)
        }
        if (policy == FieldPolicy.REQUIRED) {
            if (!autoPop) {
                throw com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted(name)
            }
            return mangleDate(Date())
        }
        return null
    }

    fun encodeInt(value: Int?, length: Int, name: String, policy: FieldPolicy, autoPop: Boolean): String? {
        if (value != null) {
            return if (length != 0) String.format("%0${length}d", value) else value.toString()
        }
        if (policy == FieldPolicy.REQUIRED) {
            if (!autoPop) {
                throw com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted(name)
            }
            return if (length != 0) String.format("%0${length}d", 0) else "0"
        }
        return null
    }

    fun encodeObject(
        value: Any?,
        name: String,
        policy: FieldPolicy,
        autoPop: Boolean,
        fallback: (() -> String)? = null,
    ): String? {
        if (value != null) {
            return value.toString()
        }
        if (policy == FieldPolicy.REQUIRED) {
            if (!autoPop) {
                throw com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted(name)
            }
            return fallback?.invoke()
        }
        return null
    }

    fun encodeArray(value: Array<String>?): Array<String>? = value

    fun asValues(value: String?): Array<String>? = if (value == null) null else arrayOf(value)

    fun collectTag(
        out: MutableList<Pair<String, Array<String>>>,
        tag: String,
        values: Array<String>?,
        length: Int,
        name: String,
        kind: ValueKind,
        policy: FieldPolicy,
    ) {
        if (values != null && values.isNotEmpty() && values[0].isNotEmpty()) {
            if (length != 0) {
                for (value in values) {
                    if (kind == ValueKind.STRING) {
                        if (value.length > length) {
                            throw InvalidFieldLength(name, length)
                        }
                    } else if (value.length != length) {
                        throw InvalidFieldLength(name, length)
                    }
                }
            }
            out += tag to values
        } else if (policy == FieldPolicy.REQUIRED) {
            out += tag to arrayOf("")
        }
    }

    fun collectExtraTags(
        out: MutableList<Pair<String, Array<String>>>,
        extra: Map<String, String>,
    ) {
        if (extra.isEmpty()) {
            return
        }
        for ((tag, value) in extra) {
            require(tag.length == 2) { "SIP tag must be two characters: '$tag'" }
            if (out.any { it.first == tag }) {
                continue
            }
            out += tag to arrayOf(value)
        }
    }

    fun appendTags(
        body: StringBuilder,
        tags: List<Pair<String, Array<String>>>,
        specificationOrder: Boolean,
    ) {
        val ordered = if (specificationOrder) tags else tags.sortedBy { it.first }
        for ((tag, values) in ordered) {
            for (value in values) {
                body.append(tag).append(value).append('|')
            }
        }
    }

    fun parseBoolean(value: String): Boolean? = if (value.equals("U", ignoreCase = true)) {
        null
    } else {
        value.equals("Y", ignoreCase = true) || value.equals("1", ignoreCase = true)
    }

    fun parseDate(value: String): Date? = demangleDate(value)

    fun parseInt(value: String): Int? {
        if (value.trim().isEmpty()) {
            return null
        }
        return Integer.valueOf(value.trim())
    }

    fun parseTags(data: String, offset: Int): List<Pair<String, String>> {
        var status = 1
        var fieldTag = StringBuilder()
        var fieldData = StringBuilder()
        val tags = mutableListOf<Pair<String, String>>()
        var n = offset
        while (n < data.length) {
            when (status) {
                1 -> {
                    fieldTag = StringBuilder()
                    fieldTag.append(data[n])
                    status = 2
                }
                2 -> {
                    fieldData = StringBuilder()
                    fieldTag.append(data[n])
                    status = 3
                }
                3 -> {
                    if (data[n] == '|') {
                        val tag = fieldTag.toString()
                        if (tag != "AY" && tag != "AZ") {
                            tags += tag to fieldData.toString()
                        }
                        status = 1
                    } else {
                        fieldData.append(data[n])
                    }
                }
            }
            n++
        }
        return tags
    }
}
