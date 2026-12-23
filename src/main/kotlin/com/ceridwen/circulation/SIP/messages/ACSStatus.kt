package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy
import java.util.Date
import com.ceridwen.circulation.SIP.types.enumerations.ProtocolVersion
import com.ceridwen.circulation.SIP.types.flagfields.SupportedMessages

@SipMessage("98")
@Command("98")
@TestCaseDefault("98NNNNNN00000019700101    0100002.00AO|BXNNNNNNNNNNNNNNNN|")
@TestCasePopulated("98YYYYYY12312319700101    0100001.00AFscreenMessage|AGprintLine|AMlibraryName|ANterminalLocation|AOinstitutionId|BXYYYYYYYYYYYYYYYY|")
class ACSStatus : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = -611426325284828647L
    }
    @SipPositionedField(start = 2, end = 2, policy = FieldPolicy.REQUIRED)
    var onlineStatus: Boolean? = null
        @JvmName("isOnlineStatus")
        get
        @JvmName("setOnlineStatus")
        set
    @SipPositionedField(start = 3, end = 3, policy = FieldPolicy.REQUIRED)
    var checkInOk: Boolean? = null
        @JvmName("isCheckInOk")
        get
        @JvmName("setCheckInOk")
        set
    @SipPositionedField(start = 4, end = 4, policy = FieldPolicy.REQUIRED)
    var checkOutOk: Boolean? = null
        @JvmName("isCheckOutOk")
        get
        @JvmName("setCheckOutOk")
        set
    @SipPositionedField(start = 5, end = 5, policy = FieldPolicy.REQUIRED)
    var ACSRenewalPolicy: Boolean? = null
        @JvmName("isACSRenewalPolicy")
        get
        @JvmName("setACSRenewalPolicy")
        set
    @SipPositionedField(start = 6, end = 6, policy = FieldPolicy.REQUIRED)
    var statusUpdateOk: Boolean? = null
        @JvmName("isStatusUpdateOk")
        get
        @JvmName("setStatusUpdateOk")
        set
    @SipPositionedField(start = 7, end = 7, policy = FieldPolicy.REQUIRED)
    var offlineOk: Boolean? = null
        @JvmName("isOfflineOk")
        get
        @JvmName("setOfflineOk")
        set
    @SipPositionedField(start = 8, end = 10, policy = FieldPolicy.REQUIRED)
    var timeoutPeriod: Int? = null
    @SipPositionedField(start = 11, end = 13, policy = FieldPolicy.REQUIRED)
    var retriesAllowed: Int? = null
    @SipPositionedField(start = 14, end = 31, policy = FieldPolicy.REQUIRED)
    var dateTimeSync: Date? = null
    @SipPositionedField(start = 32, end = 35, policy = FieldPolicy.REQUIRED)
    var protocolVersion: ProtocolVersion? = null
    @SipTaggedField(tag = "AO", length = 0, policy = FieldPolicy.REQUIRED)
    var institutionId: String? = null
    @SipTaggedField(tag = "AM", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var libraryName: String? = null
    @SipTaggedField(tag = "BX", length = 16, policy = FieldPolicy.REQUIRED)
    var supportedMessages: SupportedMessages? = SupportedMessages()
    @SipTaggedField(tag = "AN", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var terminalLocation: String? = null
    @SipTaggedField(tag = "AF", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var screenMessage: String? = null
    @SipTaggedField(tag = "AG", length = 0, policy = FieldPolicy.NOT_REQUIRED)
    var printLine: String? = null
}
