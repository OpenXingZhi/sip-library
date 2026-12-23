package com.ceridwen.circulation.SIP.exceptions

open class SequenceError : Exception {
    companion object {
        @JvmField
        val serialVersionUID: Long = 7965130185519794036L
    }
    constructor() : super()
}
