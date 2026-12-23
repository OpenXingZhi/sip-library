package com.ceridwen.circulation.SIP.types.enumerations

enum class CirculationStatus(private val code: String) : AbstractEnumeration {
    OTHER("01"),
    ON_ORDER("02"),
    AVAILABLE("03"),
    CHARGED("04"),
    CHARGED_UNTIL_RECALL_DATE("05"),
    IN_PROCESS("06"),
    RECALLED("07"),
    ON_HOLD_SHELF("08"),
    AWAITING_RESHELVING("09"),
    IN_TRANSIT("10"),
    CLAIMED_RETURN("11"),
    LOST("12"),
    MISSING("13");

    override fun toString(): String = getCode()

    override fun getCode(): String = code

    override fun getKey(code: String): AbstractEnumeration? =
        entries.firstOrNull { it.getCode() == code }
}
