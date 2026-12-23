package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("29")
@Command("29")
@TestCaseDefault("29NN19700101    010000                  AA|AO|")
@TestCasePopulated("29YY19700101    01000019700101    010000AApatronIdentifier|ABitemIdentifier|ACterminalPassword|ADpatronPassword|AJtitleIdentifier|AOinstitutionId|BOY|CHitemProperties|")
class Renew : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 158409818027250051L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var thirdPartyAllowed: Boolean? = null
        @JvmName("isThirdPartyAllowed")
        get
        @JvmName("setThirdPartyAllowed")
        set
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.REQUIRED)
    var noBlock: Boolean? = null
        @JvmName("isNoBlock")
        get
        @JvmName("setNoBlock")
        set
    @SipPositionedField(start = 4, end = 21, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipPositionedField(start = 22, end = 39, policy = FieldPolicy.NOT_REQUIRED)
    var nbDueDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var patronPassword: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AJ", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var titleIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "BO", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var feeAcknowledged: Boolean? = null
        @JvmName("isFeeAcknowledged")
        get
        @JvmName("setFeeAcknowledged")
        set
}
