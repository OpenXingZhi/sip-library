package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("66")
@Command("66")
@TestCaseDefault("6600000000019700101    010000AO|")
@TestCasePopulated("6611234123419700101    010000AFscreenMessage|AGprintLine|AOinstitutionId|")
class RenewAllResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 5428582577226346891L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var ok: Boolean? = null
        @JvmName("isOk")
        get
        @JvmName("setOk")
        set
    @SipPositionedField(start = 3, end = 6, policy = FieldPolicy.REQUIRED)
    var renewedCount: Int? = null
    @SipPositionedField(start = 7, end = 10, policy = FieldPolicy.REQUIRED)
    var unrenewedCount: Int? = null
    @SipPositionedField(start = 11, end = 28, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
