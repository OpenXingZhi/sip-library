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
import com.ceridwen.circulation.SIP.types.flagfields.Summary

@SipMessage("63")
@Command("63")
@TestCaseDefault("6300019700101    010000          AA|AO|")
@TestCasePopulated("6302719700101    010000     Y    AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BP123456789|BQ123456789|")
class PatronInformation : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 4603960140773936894L
    }
    @SipPositionedField(start = 2, end = 4, policy = FieldPolicy.REQUIRED)
    var language: Language? = null
    @SipPositionedField(start = 5, end = 22, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipPositionedField(start = 23, end = 32, policy = FieldPolicy.NOT_REQUIRED)
    var summary: Summary? = Summary()
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "AD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var patronPassword: String? = null
    @SipTaggedField(tag = "BP", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var startItem: Int? = null
    @SipTaggedField(tag = "BQ", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var endItem: Int? = null
}
