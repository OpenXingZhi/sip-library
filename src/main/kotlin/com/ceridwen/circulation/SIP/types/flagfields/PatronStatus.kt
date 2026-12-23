package com.ceridwen.circulation.SIP.types.flagfields

open class PatronStatus : AbstractFlagField {
    companion object {
        @JvmField
        val serialVersionUID: Long = -1160351918609471912L
        private const val CHARGE_PRIVILEGES_DENIED = 0
        private const val RENEWAL_PRIVILIGES_DENIED = 1
        private const val RECALL_PRIVILIGES_DENIED = 2
        private const val HOLD_PRIVILIGES_DENIED = 3
        private const val CARD_REPORTED_LOST = 4
        private const val TOO_MANY_ITEMS_CHARGED = 5
        private const val TOO_MANY_ITEMS_OVERDUE = 6
        private const val TOO_MANY_RENEWALS = 7
        private const val TOO_MANY_CLAIMS_OF_ITEMS_RETURNED = 8
        private const val TOO_MANY_ITEMS_LOST = 9
        private const val EXCESSIVE_OUTSTANDING_FINES = 10
        private const val EXCESSIVE_OUTSTANDING_FEES = 11
        private const val RECALL_OVERDUE = 12
        private const val TOO_MANY_ITEMS_BILLED = 13
    }

    constructor(flags: String) : super(flags)
    constructor() : super("")

    fun isChargePrivilegesDenied(): Boolean = isSet(CHARGE_PRIVILEGES_DENIED)
    fun setChargePrivilegesDenied(flag: Boolean) { set(CHARGE_PRIVILEGES_DENIED, flag) }

    fun isRenewalPrivilegesDenied(): Boolean = isSet(RENEWAL_PRIVILIGES_DENIED)
    fun setRenewalPrivilegesDenied(flag: Boolean) { set(RENEWAL_PRIVILIGES_DENIED, flag) }

    fun isRecallPrivilegesDenied(): Boolean = isSet(RECALL_PRIVILIGES_DENIED)
    fun setRecallPrivilegesDenied(flag: Boolean) { set(RECALL_PRIVILIGES_DENIED, flag) }

    fun isHoldPrivilegesDenied(): Boolean = isSet(HOLD_PRIVILIGES_DENIED)
    fun setHoldPrivilegesDenied(flag: Boolean) { set(HOLD_PRIVILIGES_DENIED, flag) }

    fun isCardReportedLost(): Boolean = isSet(CARD_REPORTED_LOST)
    fun setCardReportedLost(flag: Boolean) { set(CARD_REPORTED_LOST, flag) }

    fun isTooManyItemsCharged(): Boolean = isSet(TOO_MANY_ITEMS_CHARGED)
    fun setTooManyItemsCharged(flag: Boolean) { set(TOO_MANY_ITEMS_CHARGED, flag) }

    fun isTooManyItemsOverdue(): Boolean = isSet(TOO_MANY_ITEMS_OVERDUE)
    fun setTooManyItemsOverdue(flag: Boolean) { set(TOO_MANY_ITEMS_OVERDUE, flag) }

    fun isTooManyRenewals(): Boolean = isSet(TOO_MANY_RENEWALS)
    fun setTooManyRenewals(flag: Boolean) { set(TOO_MANY_RENEWALS, flag) }

    fun isTooManyClaimsOfItemsReturned(): Boolean = isSet(TOO_MANY_CLAIMS_OF_ITEMS_RETURNED)
    fun setTooManyClaimsOfItemsReturned(flag: Boolean) { set(TOO_MANY_CLAIMS_OF_ITEMS_RETURNED, flag) }

    fun isTooManyItemsLost(): Boolean = isSet(TOO_MANY_ITEMS_LOST)
    fun setTooManyItemsLost(flag: Boolean) { set(TOO_MANY_ITEMS_LOST, flag) }

    fun isExcessiveOutstandingFines(): Boolean = isSet(EXCESSIVE_OUTSTANDING_FINES)
    fun setExcessiveOutstandingFines(flag: Boolean) { set(EXCESSIVE_OUTSTANDING_FINES, flag) }

    fun isExcessiveOutstandingFees(): Boolean = isSet(EXCESSIVE_OUTSTANDING_FEES)
    fun setExcessiveOutstandingFees(flag: Boolean) { set(EXCESSIVE_OUTSTANDING_FEES, flag) }

    fun isRecallOverdue(): Boolean = isSet(RECALL_OVERDUE)
    fun setRecallOverdue(flag: Boolean) { set(RECALL_OVERDUE, flag) }

    fun isTooManyItemsBilled(): Boolean = isSet(TOO_MANY_ITEMS_BILLED)
    fun setTooManyItemsBilled(flag: Boolean) { set(TOO_MANY_ITEMS_BILLED, flag) }

    override fun getLength(): Int = 14
    override fun getValid(): CharArray = charArrayOf(' ', 'Y')
}
