package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.codec.SipRegistries
import com.ceridwen.circulation.SIP.exceptions.ChecksumError
import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
import com.ceridwen.circulation.SIP.types.enumerations.MediaType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProtocolWireTest {
    @Test
    fun checkoutAlphabeticalAndSpecificationOrder() {
        val message = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = true
            transactionDate = com.ceridwen.circulation.SIP.codec.Wire.demangleDate("19960212    100514")
            nbDueDate = com.ceridwen.circulation.SIP.codec.Wire.demangleDate("19960212    100514")
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
        }
        val alpha = message.encode(null, false)
        assertTrue(alpha.contains("AA004|AB0207326|AC|AO|"))
        assertTrue(alpha.startsWith("11NY"))
        System.setProperty(Message.PROP_VARIABLE_FIELD_ORDERING, Message.PROP_VARIABLE_FIELD_ORDERING_SPECIFICATION)
        try {
            val spec = message.encode(null, false)
            assertTrue(spec.contains("AO|AA004|AB0207326|AC|"))
        } finally {
            System.setProperty(Message.PROP_VARIABLE_FIELD_ORDERING, Message.PROP_VARIABLE_FIELD_ORDERING_ALPHABETICAL)
        }
    }

    @Test
    fun decodeAcsCheckoutAndCheckInResponses() {
        val checkout = "121NNY20131111    163307AO|AA440506|AB0009030|AJ彩图世界名著100集．黄星篇|AH2013-12-11|CHATYPR12.0/12.0|AF图书【0009030】借书处理成功！ 应还日期(2013-12-11)|AG读者[440506]借书 彩图世界名著100集．黄星篇[0009030]成功应还日期:2013-12-11|AY3AZD2A1"
        val out = Message.decode(checkout, null, false, false) as CheckOutResponse
        assertEquals(true, out.ok)
        assertEquals(false, out.renewalOk)
        assertEquals(false, out.magneticMedia)
        assertEquals(true, out.desensitize)
        assertEquals("", out.institutionId)
        assertEquals("440506", out.patronIdentifier)
        assertEquals("0009030", out.itemIdentifier)
        assertEquals("彩图世界名著100集．黄星篇", out.titleIdentifier)
        assertEquals("2013-12-11", out.dueDate)
        assertEquals("ATYPR12.0/12.0", out.itemProperties)
        assertTrue(out.screenMessage!!.contains("借书处理成功"))
        assertTrue(out.printLine!!.contains("0009030"))

        val checkin = "101YNN20131111    165920AO|AB0009030|AQ999_ZWSK-中文书库|AJ彩图世界名著100集．黄星篇|AA440506|ST02|CK001|CTHL_CN02]]湖里中文期刊|CF|KCI18/2148-3|CH湖里区中文期刊ATNPR12.0/12.0|CLsort bin A1|AF该图书是外馆图书。请遵照规则处理2013-12-11|AG图书 彩图世界名著100集．黄星篇[0009030]已于:20131111归还2013-12-11|AY2AZA3FF"
        val inn = Message.decode(checkin, null, false, false) as CheckInResponse
        assertEquals(true, inn.ok)
        assertEquals("0009030", inn.itemIdentifier)
        assertEquals("999_ZWSK-中文书库", inn.permanentLocation)
        assertEquals("彩图世界名著100集．黄星篇", inn.titleIdentifier)
        assertEquals("440506", inn.patronIdentifier)
        assertEquals(MediaType.values().first { it.toString() == "001" }, inn.mediaType)
        assertEquals("湖里区中文期刊ATNPR12.0/12.0", inn.itemProperties)
        assertEquals("sort bin A1", inn.sortBin)
        assertTrue(inn.screenMessage!!.contains("外馆图书"))
    }

    @Test
    fun malformedFixedFieldAndBadChecksum() {
        try {
            Message.decode("12", null, false, false)
            org.junit.Assert.fail("short fixed field accepted")
        } catch (_: MandatoryFieldOmitted) {
        }
        val good = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = com.ceridwen.circulation.SIP.codec.Wire.demangleDate("19700101    010000")
            nbDueDate = com.ceridwen.circulation.SIP.codec.Wire.demangleDate("19700101    010000")
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
        }.encode('3', false)
        val bad = good.dropLast(1) + "0"
        try {
            Message.decode(bad, '3', true, false)
            org.junit.Assert.fail("bad checksum accepted")
        } catch (_: ChecksumError) {
        }
    }

    @Test
    fun everyBuiltinCommandResolvesAndDuplicateContributionFails() {
        val commands = SipRegistries.commands()
        assertEquals(31, commands.size)
        assertEquals(CheckOut::class.java.name, commands["11"])
        assertEquals(CheckIn::class.java.name, commands["09"])
        assertEquals(CheckOutResponse::class.java.name, commands["12"])
        assertEquals(CheckInResponse::class.java.name, commands["10"])
        val first = object : com.ceridwen.circulation.SIP.annotations.CodecRegistration {
            override val command = "ZZ"
            override val messageClassName = CheckOut::class.java.name
            override fun newMessage() = CheckOut()
            override fun encodeBody(message: Any, autoPop: Boolean, specificationOrder: Boolean) = "ZZ"
            override fun decodeBody(message: Any, frame: String, autoPop: Boolean) = Unit
        }
        val second = object : com.ceridwen.circulation.SIP.annotations.CodecRegistration {
            override val command = "ZZ"
            override val messageClassName = CheckIn::class.java.name
            override fun newMessage() = CheckIn()
            override fun encodeBody(message: Any, autoPop: Boolean, specificationOrder: Boolean) = "ZZ"
            override fun decodeBody(message: Any, frame: String, autoPop: Boolean) = Unit
        }
        SipRegistries.registerContribution(first)
        try {
            SipRegistries.registerContribution(second)
            org.junit.Assert.fail("duplicate command accepted")
        } catch (ex: IllegalStateException) {
            assertTrue(ex.message!!.contains("ZZ"))
        }
    }
}
