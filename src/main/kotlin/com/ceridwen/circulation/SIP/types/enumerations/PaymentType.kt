package com.ceridwen.circulation.SIP.types.enumerations

enum class PaymentType(private val code: String) : AbstractEnumeration {
    CASH("00"),
    VISA("01"),
    CREDIT_CARD("02");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
