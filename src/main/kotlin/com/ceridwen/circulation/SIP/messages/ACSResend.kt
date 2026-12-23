package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy

@SipMessage("97")
@Command("97")
@TestCaseDefault("97AZFEF5")
@TestCasePopulated("97AZFEF5")
class ACSResend : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 1455544775405713654L
    }
    override fun addChecksum(command: String, sequence: Char?): String {
        val check = "AZ"
        return try { command + check + calculateChecksum(command + check) } catch (_: Exception) { command }
    }
}
