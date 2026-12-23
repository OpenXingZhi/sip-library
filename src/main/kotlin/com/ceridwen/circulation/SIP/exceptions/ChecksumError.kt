package com.ceridwen.circulation.SIP.exceptions

open class ChecksumError : Exception {
    companion object {
        @JvmField
        val serialVersionUID: Long = 5998219695370033397L
    }
    constructor() : super()
}
