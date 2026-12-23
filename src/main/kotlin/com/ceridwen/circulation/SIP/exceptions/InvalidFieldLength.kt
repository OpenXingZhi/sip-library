package com.ceridwen.circulation.SIP.exceptions

open class InvalidFieldLength(private val field: String, private val maxLength: Int) :
    Exception("$field - Field Length: $maxLength characters") {
    companion object {
        @JvmField
        val serialVersionUID: Long = 5690108640895112742L
    }
}
