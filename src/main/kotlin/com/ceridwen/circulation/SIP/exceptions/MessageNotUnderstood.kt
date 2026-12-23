package com.ceridwen.circulation.SIP.exceptions

open class MessageNotUnderstood : Exception {
    companion object {
        @JvmField
        val serialVersionUID: Long = 1857825095575274480L
    }
    constructor() : super()
    constructor(ex: Throwable?) : super(ex)
}
