package com.ceridwen.circulation.SIP.types.flagfields

open class Summary : AbstractFlagField {
    companion object {
        @JvmField
        val serialVersionUID: Long = 5874238608719119875L
        private const val HOLD_ITEMS = 0
        private const val OVERDUE_ITEMS = 1
        private const val CHARGED_ITEMS = 2
        private const val FINE_ITEMS = 3
        private const val RECALL_ITEMS = 4
        private const val UNAVAILABLE_HOLDS = 5
        private const val FEE_ITEMS = 6
    }

    constructor(flags: String) : super(flags)
    constructor() : super("")

    override fun set(field: Int, flag: Boolean) {
        if (flag) clear()
        super.set(field, flag)
    }

    fun isHoldItems(): Boolean = isSet(HOLD_ITEMS)
    fun setHoldItems(flag: Boolean) { set(HOLD_ITEMS, flag) }

    fun isOverdueItems(): Boolean = isSet(OVERDUE_ITEMS)
    fun setOverdueItems(flag: Boolean) { set(OVERDUE_ITEMS, flag) }

    fun isChargedItems(): Boolean = isSet(CHARGED_ITEMS)
    fun setChargedItems(flag: Boolean) { set(CHARGED_ITEMS, flag) }

    fun isFineItems(): Boolean = isSet(FINE_ITEMS)
    fun setFineItems(flag: Boolean) { set(FINE_ITEMS, flag) }

    fun isRecallItems(): Boolean = isSet(RECALL_ITEMS)
    fun setRecallItems(flag: Boolean) { set(RECALL_ITEMS, flag) }

    fun isUnavaibleHolds(): Boolean = isSet(UNAVAILABLE_HOLDS)
    fun setUnavaibleHolds(flag: Boolean) { set(UNAVAILABLE_HOLDS, flag) }

    fun isFeeItems(): Boolean = isSet(FEE_ITEMS)
    fun setFeeItems(flag: Boolean) { set(FEE_ITEMS, flag) }

    override fun getLength(): Int = 7
    override fun getValid(): CharArray = charArrayOf(' ', 'Y')
}
