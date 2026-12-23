package com.ceridwen.circulation.SIP.types.enumerations

enum class ProtocolVersion(private val code: String) : AbstractEnumeration {
    VERSION_2_00("2.00"),
    VERSION_1_00("1.00");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
