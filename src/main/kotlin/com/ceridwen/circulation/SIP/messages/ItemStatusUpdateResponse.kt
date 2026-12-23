package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("20")
@Command("20")
@TestCaseDefault("20019700101    010000AB|")
@TestCasePopulated("20119700101    010000ABitemIdentifier|AFscreenMessage|AGprintLine|AJtitleIdentifier|CHitemProperties|")
class ItemStatusUpdateResponse : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 428496319623237121L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var ok: Boolean? = null
        @JvmName("isOk")
        get
        @JvmName("setOk")
        set
    @SipPositionedField(start = 3, end = 20, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AJ", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var titleIdentifier: String? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
