package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("16")
@Command("16")
@TestCaseDefault("160N19700101    010000AA|AO|")
@TestCasePopulated("161Y19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AJtitleIdentifier|AOinstitutionId|BR123456789|BSpickupLocation|BW19700101    010000|")
class HoldResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 2267131763722749419L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var ok: Boolean? = null
        @JvmName("isOk")
        get
        @JvmName("setOk")
        set
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.REQUIRED)
    var available: Boolean? = null
        @JvmName("isAvailable")
        get
        @JvmName("setAvailable")
        set
    @SipPositionedField(start = 4, end = 21, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "BW", length = 18, policy = FieldPolicy.NOT_REQUIRED)
    var expirationDate: Date? = null
    @SipTaggedField(tag = "BR", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var queuePosition: Int? = null
    @SipTaggedField(tag = "BS", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var pickupLocation: String? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AJ", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var titleIdentifier: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
