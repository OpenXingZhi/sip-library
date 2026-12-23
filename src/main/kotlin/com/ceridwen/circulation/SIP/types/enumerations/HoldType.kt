package com.ceridwen.circulation.SIP.types.enumerations

enum class HoldType(private val code: String) : AbstractEnumeration {
    OTHER("1"),
    ANY_COPY("2"),
    SPECIFIC_COPY("3"),
    SUBLOCATION_COPY("4");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
