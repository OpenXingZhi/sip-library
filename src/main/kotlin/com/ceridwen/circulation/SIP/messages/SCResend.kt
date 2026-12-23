package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.annotations.Command
import com.ceridwen.circulation.SIP.annotations.SipMessage
import com.ceridwen.circulation.SIP.annotations.SipPositionedField
import com.ceridwen.circulation.SIP.annotations.SipTaggedField
import com.ceridwen.circulation.SIP.annotations.TestCaseDefault
import com.ceridwen.circulation.SIP.annotations.TestCasePopulated
import com.ceridwen.circulation.SIP.fields.FieldPolicy

@SipMessage("96")
@Command("96")
@TestCaseDefault("96AZFEF6")
@TestCasePopulated("96AZFEF6")
class SCResend : Message() {
    companion object {
        @JvmField
        val serialVersionUID: Long = 7077005327500597112L
    }
    override fun addChecksum(command: String, sequence: Char?): String {
        val check = "AZ"
        return try { command + check + calculateChecksum(command + check) } catch (_: Exception) { command }
    }
}
