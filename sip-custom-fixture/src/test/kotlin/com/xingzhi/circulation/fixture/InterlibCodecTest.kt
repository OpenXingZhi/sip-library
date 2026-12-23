package com.xingzhi.circulation.fixture

import com.ceridwen.circulation.SIP.codec.Wire
import org.junit.Assert.assertTrue
import org.junit.Test

class InterlibCodecTest {
    @Test
    fun checkoutEmitsExplicitCnWithoutManualRegistration() {
        val message = InterlibCheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = Wire.demangleDate("19960212    100514")
            nbDueDate = Wire.demangleDate("19960212    100514")
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
            loginUserId = "acs2001"
        }
        val body = message.encode('3', false)
        assertTrue(body.startsWith("11NN"))
        assertTrue(body.contains("AA004|AB0207326|AC|AO|CNacs2001|"))
        assertTrue(body.contains("AY3AZ"))
        assertTrue(body.endsWith(body.takeLast(4)))
        assertTrue(Regex("AZ[0-9A-F]{4}$").containsMatchIn(body))
    }
}
