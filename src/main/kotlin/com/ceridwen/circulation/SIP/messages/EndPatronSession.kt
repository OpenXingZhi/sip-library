package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("35")
@Command("35")
@TestCaseDefault("3519700101    010000AA|AC|AD|AO|")
@TestCasePopulated("3519700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|")
class EndPatronSession : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -1263417214546161837L
    }
    @SipPositionedField(start = 2, end = 19, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "AD", length = 0, policy = FieldPolicy.REQUIRED)
    var patronPassword: String? = null
}
