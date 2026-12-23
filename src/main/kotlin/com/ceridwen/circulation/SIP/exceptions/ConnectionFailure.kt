package com.ceridwen.circulation.SIP.exceptions

open class ConnectionFailure : Exception {
    companion object {
        @JvmField
        val serialVersionUID: Long = 5184375852496129646L
    }
    constructor() : super()
    constructor(cause: Throwable?) : super(cause)
}
