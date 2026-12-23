package com.ceridwen.circulation.SIP.types.enumerations

enum class StatusCode(private val code: String) : AbstractEnumeration {
    OK("0"),
    OUT_OF_PAPER("1"),
    SHUTTING_DOWN("2");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
