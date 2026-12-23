package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date

@SipMessage("11")
@Command("11")
@TestCaseDefault("11NN19700101    010000                  AA|AB|AC|AO|")
@TestCasePopulated("11YY19700101    01000019700101    010000AApatronIdentifier|ABitemIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BIY|BOY|CHitemProperties|")
class CheckOut : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 8454866593857815453L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var SCRenewalPolicy: Boolean? = null
        @JvmName("isSCRenewalPolicy")
        get
        @JvmName("setSCRenewalPolicy")
        set
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.REQUIRED)
    var noBlock: Boolean? = null
        @JvmName("isNoBlock")
        get
        @JvmName("setNoBlock")
        set
    @SipPositionedField(start = 4, end = 21, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipPositionedField(start = 22, end = 39, policy = FieldPolicy.NOT_REQUIRED)
    var nbDueDate: Date? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AB", length = 0, policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "CH", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var itemProperties: String? = null
    @SipTaggedField(tag = "AD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var patronPassword: String? = null
    @SipTaggedField(tag = "BO", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var feeAcknowledged: Boolean? = null
        @JvmName("isFeeAcknowledged")
        get
        @JvmName("setFeeAcknowledged")
        set
    @SipTaggedField(tag = "BI", length = 1, policy = FieldPolicy.NOT_REQUIRED)
    var cancel: Boolean? = null
        @JvmName("isCancel")
        get
        @JvmName("setCancel")
        set
}
