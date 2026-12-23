package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("09")
@Command("09")
@TestCaseDefault("09N19700101    010000                  AB|AC|AO|AP|")
@TestCasePopulated("09Y19700101    01000019700101    010000ABitemIdentifier|ACterminalPassword|AOinstitutionId|APcurrentLocation|BIY|CHitemProperties|")
class CheckIn : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -7321140594135175919L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var noBlock: Boolean? = null
        @JvmName("isNoBlock")
        get
        @JvmName("setNoBlock")
        set
    @SipPositionedField(start = 3, end = 20, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipPositionedField(start = 21, end = 38, policy = FieldPolicy.NOT_REQUIRED)
    var returnDate: Date? = null
    @SipTaggedField(tag = "AP", length = 0, policy = FieldPolicy.REQUIRED)
    var currentLocation: String? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "BI", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var cancel: Boolean? = null
        @JvmName("isCancel")
        get
        @JvmName("setCancel")
        set
}
