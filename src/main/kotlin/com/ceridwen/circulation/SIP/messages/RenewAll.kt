package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("65")
@Command("65")
@TestCaseDefault("6519700101    010000AA|AO|")
@TestCasePopulated("6519700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BOY|")
class RenewAll : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -7106820916482094784L
    }
    @SipPositionedField(start = 2, end = 19, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var patronPassword: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "BO", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var feeAcknowledged: Boolean? = null
        @JvmName("isFeeAcknowledged")
        get
        @JvmName("setFeeAcknowledged")
        set
}
