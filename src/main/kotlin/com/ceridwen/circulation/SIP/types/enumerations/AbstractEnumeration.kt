package com.ceridwen.circulation.SIP.types.enumerations

interface AbstractEnumeration {
    override fun toString(): String
    fun getCode(): String
    fun getKey(code: String): AbstractEnumeration?
}
