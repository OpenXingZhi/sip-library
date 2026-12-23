package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date
import com.ceridwen.circulation.SIP.types.enumerations.CurrencyType
import com.ceridwen.circulation.SIP.types.enumerations.Language
import com.ceridwen.circulation.SIP.types.flagfields.PatronStatus

@SipMessage("24")
@Command("24")
@TestCaseDefault("24              00019700101    010000AA|AE|AO|")
@TestCasePopulated("24YYYYYYYYYYYYYY02719700101    010000AApatronIdentifier|AEpersonalName|AFscreenMessage|AGprintLine|AOinstitutionId|BHGBP|BLY|BVfeeAmount|CQY|")
class PatronStatusResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 163945073911230183L
    }
    @SipPositionedField(start = 2, end = 15, policy = FieldPolicy.NOT_REQUIRED)
    var patronStatus: PatronStatus? = PatronStatus()
    @SipPositionedField(start = 16, end = 18, policy = FieldPolicy.REQUIRED)
    var language: Language? = null
    @SipPositionedField(start = 19, end = 36, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AE", length = 0, policy = FieldPolicy.REQUIRED)
    var personalName: String? = null
    @SipTaggedField(tag = "BL", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var validPatron: Boolean? = null
        @JvmName("isValidPatron")
        get
        @JvmName("setValidPatron")
        set
    @SipTaggedField(tag = "CQ", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var validPatronPassword: Boolean? = null
        @JvmName("isValidPatronPassword")
        get
        @JvmName("setValidPatronPassword")
        set
    @SipTaggedField(tag = "BH", length = 3, policy = FieldPolicy.NOT_REQUIRED)
    var currencyType: CurrencyType? = null
    @SipTaggedField(tag = "BV", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var feeAmount: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
