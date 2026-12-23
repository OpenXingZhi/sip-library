package com.ceridwen.circulation.SIP.types.enumerations

enum class HoldMode(private val code: String) : AbstractEnumeration {
    CHANGE("*"),
    ADD("+"),
    DELETE("-");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
