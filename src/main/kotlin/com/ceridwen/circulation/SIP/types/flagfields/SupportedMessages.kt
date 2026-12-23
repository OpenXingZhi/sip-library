package com.ceridwen.circulation.SIP.types.flagfields

open class SupportedMessages : AbstractFlagField {
    companion object {
        @JvmField
        val serialVersionUID: Long = -7794339322282396820L
        private const val PATRON_STATUS_REQUEST = 0
        private const val CHECK_OUT = 1
        private const val CHECK_IN = 2
        private const val BLOCK_PATRON = 3
        private const val SC_ACS_STATUS = 4
        private const val REQUEST_SC_ACS_RESEND = 5
        private const val LOGIN = 6
        private const val PATRON_INFORMATION = 7
        private const val END_PATRON_SESSION = 8
        private const val FEE_PAID = 9
        private const val ITEM_INFORMATION = 10
        private const val ITEM_STATUS_UPDATE = 11
        private const val PATRON_ENABLE = 12
        private const val HOLD = 13
        private const val RENEW = 14
        private const val RENEW_ALL = 15
    }

    constructor(flags: String) : super(flags)
    constructor() : super("")

    fun isPatronStatusRequest(): Boolean = isSet(PATRON_STATUS_REQUEST)
    fun setPatronStatusRequest(flag: Boolean) { set(PATRON_STATUS_REQUEST, flag) }

    fun isCheckOut(): Boolean = isSet(CHECK_OUT)
    fun setCheckOut(flag: Boolean) { set(CHECK_OUT, flag) }

    fun isCheckIn(): Boolean = isSet(CHECK_IN)
    fun setCheckIn(flag: Boolean) { set(CHECK_IN, flag) }

    fun isBlockPatron(): Boolean = isSet(BLOCK_PATRON)
    fun setBlockPatron(flag: Boolean) { set(BLOCK_PATRON, flag) }

    fun isScAcsStatus(): Boolean = isSet(SC_ACS_STATUS)
    fun setScAcsStatus(flag: Boolean) { set(SC_ACS_STATUS, flag) }

    fun isRequestScAcsResend(): Boolean = isSet(REQUEST_SC_ACS_RESEND)
    fun setRequestScAcsResend(flag: Boolean) { set(REQUEST_SC_ACS_RESEND, flag) }

    fun isLogin(): Boolean = isSet(LOGIN)
    fun setLogin(flag: Boolean) { set(LOGIN, flag) }

    fun isPatronInformation(): Boolean = isSet(PATRON_INFORMATION)
    fun setPatronInformation(flag: Boolean) { set(PATRON_INFORMATION, flag) }

    fun isEndPatronSession(): Boolean = isSet(END_PATRON_SESSION)
    fun setEndPatronSession(flag: Boolean) { set(END_PATRON_SESSION, flag) }

    fun isFeePaid(): Boolean = isSet(FEE_PAID)
    fun setFeePaid(flag: Boolean) { set(FEE_PAID, flag) }

    fun isItemInformation(): Boolean = isSet(ITEM_INFORMATION)
    fun setItemInformation(flag: Boolean) { set(ITEM_INFORMATION, flag) }

    fun isItemStatusUpdate(): Boolean = isSet(ITEM_STATUS_UPDATE)
    fun setItemStatusUpdate(flag: Boolean) { set(ITEM_STATUS_UPDATE, flag) }

    fun isPatronEnable(): Boolean = isSet(PATRON_ENABLE)
    fun setPatronEnable(flag: Boolean) { set(PATRON_ENABLE, flag) }

    fun isHold(): Boolean = isSet(HOLD)
    fun setHold(flag: Boolean) { set(HOLD, flag) }

    fun isRenew(): Boolean = isSet(RENEW)
    fun setRenew(flag: Boolean) { set(RENEW, flag) }

    fun isRenewAll(): Boolean = isSet(RENEW_ALL)
    fun setRenewAll(flag: Boolean) { set(RENEW_ALL, flag) }

    override fun getLength(): Int = 16
    override fun getValid(): CharArray = charArrayOf('N', 'Y')
}
