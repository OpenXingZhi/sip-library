package com.xingzhi.circulation.fixture

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import com.ceridwen.circulation.SIP.messages.Message
import java.util.Date

@SipMessage("11")
@Command("11")
class InterlibCheckOut : Message() {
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

    @SipTaggedField(tag = "AO", policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null

    @SipTaggedField(tag = "AA", policy = FieldPolicy.REQUIRED)
    var patronIdentifier: String? = null

    @SipTaggedField(tag = "AB", policy = FieldPolicy.REQUIRED)
    var itemIdentifier: String? = null

    @SipTaggedField(tag = "AC", policy = FieldPolicy.REQUIRED)
    var terminalPassword: String? = null

    @SipTaggedField(tag = "CN", policy = FieldPolicy.NOT_REQUIRED)
    var loginUserId: String? = null
}
