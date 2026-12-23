package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("17")
@Command("17")
@TestCaseDefault("1719700101    010000AB|AO|")
@TestCasePopulated("1719700101    010000ABitemIdentifier|ACterminalPassword|AOinstitutionId|")
class ItemInformation : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 7398126890693645623L
    }
    @SipPositionedField(start = 2, end = 19, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var terminalPassword: String? = null
}
