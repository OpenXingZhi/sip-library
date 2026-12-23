package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("01")
@Command("01")
@TestCaseDefault("01N19700101    010000AA|AC|AL|AO|")
@TestCasePopulated("01Y19700101    010000AApatronIdentifier|ACterminalPassword|ALblockedCardMessage|AOinstitutionId|")
class BlockPatron : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 7336173091305475737L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var cardRetained: Boolean? = null
        @JvmName("isCardRetained")
        get
        @JvmName("setCardRetained")
        set
    @SipPositionedField(start = 3, end = 20, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AL", length = 0, policy = FieldPolicy.REQUIRED)
    var blockedCardMessage: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.REQUIRED)
    var terminalPassword: String? = null
}
