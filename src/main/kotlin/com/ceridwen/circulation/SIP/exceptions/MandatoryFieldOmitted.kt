package com.ceridwen.circulation.SIP.exceptions

open class MandatoryFieldOmitted(private val field: String) : Exception("$field cannot be empty") {
    companion object {
        @JvmField
        val serialVersionUID: Long = -152536357897100116L
    }
}
