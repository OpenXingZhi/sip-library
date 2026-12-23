package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date
import com.ceridwen.circulation.SIP.types.enumerations.CirculationStatus
import com.ceridwen.circulation.SIP.types.enumerations.CurrencyType
import com.ceridwen.circulation.SIP.types.enumerations.FeeType
import com.ceridwen.circulation.SIP.types.enumerations.MediaType
import com.ceridwen.circulation.SIP.types.enumerations.SecurityMarker

@SipMessage("18")
@Command("18")
@TestCaseDefault("1801000119700101    010000AB|AJ|CF00000|")
@TestCasePopulated("1813030919700101    010000ABitemIdentifier|AFscreenMessage|AGprintLine|AHdueDate|AJtitleIdentifier|APcurrentLocation|AQpermanentLocation|BGowner|BHGBP|BVfeeAmount|CF12345|CHitemProperties|CJ19700101    010000|CK010|CM19700101    010000|")
class ItemInformationResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 6408854778106704492L
    }
    @SipPositionedField(start = 2, end = 3, policy = FieldPolicy.REQUIRED)
    var circulationStatus: CirculationStatus? = null
    @SipPositionedField(start = 4, end = 5, policy = FieldPolicy.REQUIRED)
    var securityMarker: SecurityMarker? = null
    @SipPositionedField(start = 6, end = 7, policy = FieldPolicy.REQUIRED)
    var feeType: FeeType? = null
    @SipPositionedField(start = 8, end = 25, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "CF", length = 5, policy = FieldPolicy.REQUIRED)
    var holdQueueLength: Int? = null
    @SipTaggedField(tag = "AH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var dueDate: String? = null
    @SipTaggedField(tag = "CJ", length = 18, policy = FieldPolicy.NOT_REQUIRED)
    var recallDate: Date? = null
    @SipTaggedField(tag = "CM", length = 18, policy = FieldPolicy.NOT_REQUIRED)
    var holdPickupDate: Date? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AJ", length = 0, policy = FieldPolicy.REQUIRED)
    var titleIdentifier: String? = null
    @SipTaggedField(tag = "BG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var owner: String? = null
    @SipTaggedField(tag = "BH", length = 3, policy = FieldPolicy.NOT_REQUIRED)
    var currencyType: CurrencyType? = null
    @SipTaggedField(tag = "BV", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var feeAmount: String? = null
    @SipTaggedField(tag = "CK", length = 3, policy = FieldPolicy.NOT_REQUIRED)
    var mediaType: MediaType? = null
    @SipTaggedField(tag = "AQ", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var permanentLocation: String? = null
    @SipTaggedField(tag = "AP", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var currentLocation: String? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
