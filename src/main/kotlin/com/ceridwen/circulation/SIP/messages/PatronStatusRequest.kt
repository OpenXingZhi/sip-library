package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date
import com.ceridwen.circulation.SIP.types.enumerations.Language

@SipMessage("23")
@Command("23")
@TestCaseDefault("2300019700101    010000AA|AC|AD|AO|")
@TestCasePopulated("2302719700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|")
class PatronStatusRequest : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -4867507215519281871L
    }
    @SipPositionedField(start = 2, end = 4, policy = FieldPolicy.REQUIRED)
    var language: Language? = null
    @SipPositionedField(start = 5, end = 22, policy = FieldPolicy.REQUIRED)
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
