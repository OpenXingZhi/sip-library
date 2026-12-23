package com.ceridwen.circulation.SIP.exceptions

open class RetriesExceeded : Exception {
    companion object {
        @JvmField
        val serialVersionUID: Long = 1416841113916472161L
    }
    constructor() : super()
    constructor(ex: Throwable?) : super(ex)
}
