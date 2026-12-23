package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date
import com.ceridwen.circulation.SIP.types.enumerations.MediaType

@SipMessage("10")
@Command("10")
@TestCaseDefault("100NUN19700101    010000AB|AO|AQ|")
@TestCasePopulated("101YYY19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AJtitleIdentifier|AOinstitutionId|AQpermanentLocation|CHitemProperties|CK010|CLsortBin|")
class CheckInResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -3403534383487215711L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var ok: Boolean? = null
        @JvmName("isOk")
        get
        @JvmName("setOk")
        set
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.REQUIRED)
    var resensitize: Boolean? = null
        @JvmName("isResensitize")
        get
        @JvmName("setResensitize")
        set
    @SipPositionedField(start = 4, end = 4, policy = FieldPolicy.REQUIRED)
    var magneticMedia: Boolean? = null
        @JvmName("isMagneticMedia")
        get
        @JvmName("setMagneticMedia")
        set
    @SipPositionedField(start = 5, end = 5, policy = FieldPolicy.REQUIRED)
    var alert: Boolean? = null
        @JvmName("isAlert")
        get
        @JvmName("setAlert")
        set
    @SipPositionedField(start = 6, end = 23, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AQ", length = 0, policy = FieldPolicy.REQUIRED)
    var permanentLocation: String? = null
    @SipTaggedField(tag = "AJ", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var titleIdentifier: String? = null
    @SipTaggedField(tag = "CL", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var sortBin: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "CK", length = 3, policy = FieldPolicy.NOT_REQUIRED)
    var mediaType: MediaType? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
