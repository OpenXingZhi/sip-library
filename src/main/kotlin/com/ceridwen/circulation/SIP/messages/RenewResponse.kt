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
import com.ceridwen.circulation.SIP.types.enumerations.FeeType
import com.ceridwen.circulation.SIP.types.enumerations.MediaType

@SipMessage("30")
@Command("30")
@TestCaseDefault("300NUN19700101    010000AA|AB|AH|AJ|AO|")
@TestCasePopulated("301YYY19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AHdueDate|AJtitleIdentifier|AOinstitutionId|BHGBP|BKtransactionId|BT09|BVfeeAmount|CHitemProperties|CIY|CK010|")
class RenewResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 434658072913047721L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var ok: Boolean? = null
        @JvmName("isOk")
        get
        @JvmName("setOk")
        set
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.REQUIRED)
    var renewalOk: Boolean? = null
        @JvmName("isRenewalOk")
        get
        @JvmName("setRenewalOk")
        set
    @SipPositionedField(start = 4, end = 4, policy = FieldPolicy.REQUIRED)
    var magneticMedia: Boolean? = null
        @JvmName("isMagneticMedia")
        get
        @JvmName("setMagneticMedia")
        set
    @SipPositionedField(start = 5, end = 5, policy = FieldPolicy.REQUIRED)
    var desensitize: Boolean? = null
        @JvmName("isDesensitize")
        get
        @JvmName("setDesensitize")
        set
    @SipPositionedField(start = 6, end = 23, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AJ", length = 0, policy = FieldPolicy.REQUIRED)
    var titleIdentifier: String? = null
    @SipTaggedField(tag = "AH", length = 0, policy = FieldPolicy.REQUIRED)
    var dueDate: String? = null
    @SipTaggedField(tag = "BT", length = 2, policy = FieldPolicy.NOT_REQUIRED)
    var feeType: FeeType? = null
    @SipTaggedField(tag = "CI", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var securityInhibit: Boolean? = null
        @JvmName("isSecurityInhibit")
        get
        @JvmName("setSecurityInhibit")
        set
    @SipTaggedField(tag = "BH", length = 3, policy = FieldPolicy.NOT_REQUIRED)
    var currencyType: CurrencyType? = null
    @SipTaggedField(tag = "BV", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var feeAmount: String? = null
    @SipTaggedField(tag = "CK", length = 3, policy = FieldPolicy.NOT_REQUIRED)
    var mediaType: MediaType? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "BK", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var transactionId: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
