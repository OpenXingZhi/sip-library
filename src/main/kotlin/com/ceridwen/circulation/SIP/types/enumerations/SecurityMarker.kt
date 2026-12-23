package com.ceridwen.circulation.SIP.types.enumerations

enum class SecurityMarker(private val code: String) : AbstractEnumeration {
    OTHER("00"),
    NONE("01"),
    TATTLE_TAPE("02"),
    WHISPER_TAPE("03");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
