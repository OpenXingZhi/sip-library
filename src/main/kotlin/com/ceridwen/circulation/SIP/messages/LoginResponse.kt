package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy

@SipMessage("94")
@Command("94")
@TestCaseDefault("940")
@TestCasePopulated("941")
class LoginResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -7739633345494042411L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var ok: Boolean? = null
        @JvmName("isOk")
        get
        @JvmName("setOk")
        set
}
