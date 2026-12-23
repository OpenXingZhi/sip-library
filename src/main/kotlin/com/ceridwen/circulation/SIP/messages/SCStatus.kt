package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import com.ceridwen.circulation.SIP.types.enumerations.ProtocolVersion
import com.ceridwen.circulation.SIP.types.enumerations.StatusCode

@SipMessage("99")
@Command("99")
@TestCaseDefault("9900002.00")
@TestCasePopulated("9921231.00")
class SCStatus : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -6198644705404364776L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var statusCode: StatusCode? = null
    @SipPositionedField(start = 3, end = 5, policy = FieldPolicy.REQUIRED)
    var maxPrintWidth: Int? = null
    @SipPositionedField(start = 6, end = 9, policy = FieldPolicy.REQUIRED)
    var protocolVersion: ProtocolVersion? = null
}
