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

@SipMessage("64")
@Command("64")
@TestCaseDefault("64              00019700101    010000                        AA|AE|AO|")
@TestCasePopulated("64YYYYYYYYYYYYYY02719700101    010000123412341234123412341234AApatronIdentifier|AEpersonalName|AFscreenMessage|AGprintLine|AOinstitutionId|ASholdItems1|ASholdItems2|AToverdueItems1|AToverdueItems2|AUchargedItems1|AUchargedItems2|AVfineItems1|AVfineItems2|BDhomeAddress|BEemailAddress|BFhomePhoneNumber|BHGBP|BLY|BUrecallItems1|BUrecallItems2|BVfeeAmount|BZ1234|CA1234|CB1234|CCfeeLimit|CDunavailableHoldItems1|CDunavailableHoldItems2|CQY|")
class PatronInformationResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 5284231102576474180L
    }
    @SipPositionedField(start = 2, end = 15, policy = FieldPolicy.NOT_REQUIRED)
    var patronStatus: PatronStatus? = PatronStatus()
    @SipPositionedField(start = 16, end = 18, policy = FieldPolicy.REQUIRED)
    var language: Language? = null
    @SipPositionedField(start = 19, end = 36, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipPositionedField(start = 37, end = 40, policy = FieldPolicy.NOT_REQUIRED)
    var holdItemsCount: Int? = null
    @SipPositionedField(start = 41, end = 44, policy = FieldPolicy.NOT_REQUIRED)
    var overdueItemsCount: Int? = null
    @SipPositionedField(start = 45, end = 48, policy = FieldPolicy.NOT_REQUIRED)
    var chargedItemsCount: Int? = null
    @SipPositionedField(start = 49, end = 52, policy = FieldPolicy.NOT_REQUIRED)
    var fineItemsCount: Int? = null
    @SipPositionedField(start = 53, end = 56, policy = FieldPolicy.NOT_REQUIRED)
    var recallItemsCount: Int? = null
    @SipPositionedField(start = 57, end = 60, policy = FieldPolicy.NOT_REQUIRED)
    var unavailableHoldsCount: Int? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AE", length = 0, policy = FieldPolicy.REQUIRED)
    var personalName: String? = null
    @SipTaggedField(tag = "BZ", length = 4, policy = FieldPolicy.NOT_REQUIRED)
    var holdItemsLimit: Int? = null
    @SipTaggedField(tag = "CA", length = 4, policy = FieldPolicy.NOT_REQUIRED)
    var overdueItemsLimit: Int? = null
    @SipTaggedField(tag = "CB", length = 4, policy = FieldPolicy.NOT_REQUIRED)
    var chargedItemsLimit: Int? = null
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
    @SipTaggedField(tag = "CC", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var feeLimit: String? = null
    @SipTaggedField(tag = "AS", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var holdItems: Array<String>? = null
    @SipTaggedField(tag = "AT", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var overdueItems: Array<String>? = null
    @SipTaggedField(tag = "AU", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var chargedItems: Array<String>? = null
    @SipTaggedField(tag = "AV", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var fineItems: Array<String>? = null
    @SipTaggedField(tag = "BU", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var recallItems: Array<String>? = null
    @SipTaggedField(tag = "CD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var unavailableHoldItems: Array<String>? = null
    @SipTaggedField(tag = "BD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var homeAddress: String? = null
    @SipTaggedField(tag = "BE", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var emailAddress: String? = null
    @SipTaggedField(tag = "BF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var homePhoneNumber: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
