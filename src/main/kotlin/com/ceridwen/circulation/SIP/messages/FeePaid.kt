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
import com.ceridwen.circulation.SIP.types.enumerations.PaymentType

@SipMessage("37")
@Command("37")
@TestCaseDefault("3719700101    0100000100USDAA|AO|BV|")
@TestCasePopulated("3719700101    0100000902GBPAApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BKtransactionId|BVfeeAmount|CGfeeIdentifier|")
class FeePaid : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -5641260852799759246L
    }
    @SipPositionedField(start = 2, end = 19, policy = FieldPolicy.REQUIRED)
    var transactionDate: Date? = null
    @SipPositionedField(start = 20, end = 21, policy = FieldPolicy.REQUIRED)
    var feeType: FeeType? = null
    @SipPositionedField(start = 22, end = 23, policy = FieldPolicy.REQUIRED)
    var paymentType: PaymentType? = null
    @SipPositionedField(start = 24, end = 26, policy = FieldPolicy.REQUIRED)
    var currencyType: CurrencyType? = null
    @SipTaggedField(tag = "BV", length = 0, policy = FieldPolicy.REQUIRED)
    var feeAmount: String? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AA", length = 0, policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null
    @SipTaggedField(tag = "AC", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var terminalPassword: String? = null
    @SipTaggedField(tag = "AD", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var patronPassword: String? = null
    @SipTaggedField(tag = "CG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var feeIdentifier: String? = null
    @SipTaggedField(tag = "BK", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var transactionId: String? = null
}
