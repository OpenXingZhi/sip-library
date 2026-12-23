package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy

@SipMessage("93")
@Command("93")
@TestCaseDefault("93  CN|CO|")
@TestCasePopulated("93UPCNloginUserId|COloginPassword|CPlocationCode|")
class Login : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -5732581787865741081L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.NOT_REQUIRED)
    var UIDAlgorithm: String? = null
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.NOT_REQUIRED)
    var PWDAlgorithm: String? = null
    @SipTaggedField(tag = "CN", length = 0, policy = FieldPolicy.REQUIRED)
    var loginUserId: String? = null
    @SipTaggedField(tag = "CO", length = 0, policy = FieldPolicy.REQUIRED)
    var loginPassword: String? = null
    @SipTaggedField(tag = "CP", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var locationCode: String? = null
}
