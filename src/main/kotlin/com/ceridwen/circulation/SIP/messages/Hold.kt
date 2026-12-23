package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date
import com.ceridwen.circulation.SIP.types.enumerations.HoldMode
import com.ceridwen.circulation.SIP.types.enumerations.HoldType

@SipMessage("15")
@Command("15")
@TestCaseDefault("15*19700101    010000AA|AO|")
@TestCasePopulated("15-19700101    010000AApatronIdentifier|ABitemIdentifier|ACterminalPassword|ADpatronPassword|AJtitleIdentifier|AOinstitutionId|BOY|BSpickupLocation|BW19700101    010000|BY4|")
class Hold : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -6526613321625525740L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var holdMode: HoldMode? = null
    @SipPositionedField(start = 3, end = 20, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "BW", length = 18, policy = FieldPolicy.NOT_REQUIRED)
    var expirationDate: Date? = null
    @SipTaggedField(tag = "BS", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var pickupLocation: String? = null
    @SipTaggedField(tag = "BY", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var holdType: HoldType? = null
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
    @SipTaggedField(tag = "BO", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var feeAcknowledged: Boolean? = null
        @JvmName("isFeeAcknowledged")
        get
        @JvmName("setFeeAcknowledged")
        set
}
