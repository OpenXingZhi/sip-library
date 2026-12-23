package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.codec.SipRegistries
import com.ceridwen.circulation.SIP.codec.Wire
import com.ceridwen.circulation.SIP.exceptions.ChecksumError
import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
import com.ceridwen.circulation.SIP.transport.SocketConnection
import com.ceridwen.circulation.SIP.types.enumerations.MediaType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProtocolWireTest {
    @Test
    fun checkoutAlphabeticalAndSpecificationOrder() {
        val message = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = true
            transactionDate = Wire.demangleDate("19960212    100514")
            nbDueDate = Wire.demangleDate("19960212    100514")
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
        }
        val alpha = message.encode(null, false)
        assertTrue(alpha.contains("AA004|AB0207326|AC|AO|"))
        assertTrue(alpha.startsWith("11NY"))
        assertFalse(alpha.contains("CN"))
        System.setProperty(Message.PROP_VARIABLE_FIELD_ORDERING, Message.PROP_VARIABLE_FIELD_ORDERING_SPECIFICATION)
        try {
            val spec = message.encode(null, false)
            assertTrue(spec.contains("AO|AA004|AB0207326|AC|"))
        } finally {
            System.setProperty(Message.PROP_VARIABLE_FIELD_ORDERING, Message.PROP_VARIABLE_FIELD_ORDERING_ALPHABETICAL)
        }
    }

    @Test
    fun extraTaggedFieldsEncodeAndDecodeInterlibCn() {
        val date = Wire.demangleDate("19960212    100514")
        val checkout = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = date
            nbDueDate = date
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
            extraTaggedFields["CN"] = "acs2001"
        }
        val encodedAlpha = checkout.encode('3', false)
        assertTrue(encodedAlpha.startsWith("11NN"))
        assertTrue(encodedAlpha.contains("AA004|AB0207326|AC|AO|CNacs2001|"))
        assertTrue(Regex("AY3AZ[0-9A-F]{4}$").containsMatchIn(encodedAlpha))

        System.setProperty(Message.PROP_VARIABLE_FIELD_ORDERING, Message.PROP_VARIABLE_FIELD_ORDERING_SPECIFICATION)
        try {
            val encodedSpec = checkout.encode('3', false)
            assertTrue(encodedSpec.contains("AO|AA004|AB0207326|AC|CNacs2001|"))
        } finally {
            System.setProperty(Message.PROP_VARIABLE_FIELD_ORDERING, Message.PROP_VARIABLE_FIELD_ORDERING_ALPHABETICAL)
        }

        val checkIn = CheckIn().apply {
            noBlock = false
            transactionDate = date
            returnDate = date
            currentLocation = "loc"
            institutionId = ""
            itemIdentifier = "0207326"
            terminalPassword = ""
            extraTaggedFields["CN"] = "acs2001"
        }
        val encodedIn = checkIn.encode('2', false)
        assertTrue(encodedIn.startsWith("09N"))
        assertTrue(encodedIn.contains("AB0207326|AC|AO|APloc|CNacs2001|"))
        assertTrue(Regex("AY2AZ[0-9A-F]{4}$").containsMatchIn(encodedIn))

        val decodedIn = Message.decode(encodedIn, '2', true, false) as CheckIn
        assertEquals("acs2001", decodedIn.extraTaggedFields["CN"])
        assertNull(decodedIn.extraTaggedFields["AY"])
        assertNull(decodedIn.extraTaggedFields["AZ"])

        val checkoutNoCn = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = date
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
        }.encode('3', false)
        assertFalse(checkoutNoCn.contains("CN"))
    }

    @Test
    fun extraTaggedFieldsDoNotDuplicateDeclaredTags() {
        val date = Wire.demangleDate("19960212    100514")
        val checkout = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = date
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
            extraTaggedFields["AA"] = "override"
        }.encode(null, false)
        assertEquals(1, Regex("AA[^|]*\\|").findAll(checkout).count())
        assertTrue(checkout.contains("AA004|"))
    }

    @Test
    fun decodeAcsCheckoutAndCheckInResponses() {
        val checkout = "121NNY20131111    163307AO|AA440506|AE张三|BLN|AB0009030|AJ彩图世界名著100集．黄星篇|AH2013-12-11|CHATYPR12.0/12.0|AF图书【0009030】借书处理成功！ 应还日期(2013-12-11)|AG读者[440506]借书 彩图世界名著100集．黄星篇[0009030]成功应还日期:2013-12-11|AY3AZD2A1"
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
        assertEquals("张三", out.extraTaggedFields["AE"])
        assertEquals("N", out.extraTaggedFields["BL"])
        assertNull(out.extraTaggedFields["AY"])
        assertNull(out.extraTaggedFields["AZ"])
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
        assertEquals("02", inn.extraTaggedFields["ST"])
        assertEquals("HL_CN02]]湖里中文期刊", inn.extraTaggedFields["CT"])
        assertEquals("", inn.extraTaggedFields["CF"])
        assertEquals("I18/2148-3", inn.extraTaggedFields["KC"])
        assertNull(inn.extraTaggedFields["AY"])
        assertNull(inn.extraTaggedFields["AZ"])
        assertTrue(inn.screenMessage!!.contains("外馆图书"))
    }

    @Test
    fun decodeCheckoutResponseAllowsDesensitizeUnknown() {
        val frame = "121NUU20131111    163307AO|AA440506|AB0009030|AJtitle|AH2013-12-11|"
        val out = Message.decode(frame, null, false, false) as CheckOutResponse
        assertEquals(true, out.ok)
        assertNull(out.magneticMedia)
        assertNull(out.desensitize)
    }

    @Test
    fun malformedFixedFieldBadChecksumAndStrim() {
        try {
            Message.decode("12", null, false, false)
            org.junit.Assert.fail("short fixed field accepted")
        } catch (_: MandatoryFieldOmitted) {
        }
        assertFalse(Wire.checkChecksum("12"))
        assertNull(Wire.sequenceCharacter("12"))
        val good = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = Wire.demangleDate("19700101    010000")
            nbDueDate = Wire.demangleDate("19700101    010000")
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = ""
        }.encode('3', false)
        assertTrue(Wire.checkChecksum(good.dropLast(4) + good.takeLast(4).lowercase()))
        val bad = good.dropLast(1) + "0"
        try {
            Message.decode(bad, '3', true, false)
            org.junit.Assert.fail("bad checksum accepted")
        } catch (_: ChecksumError) {
        }

        val connection = object : SocketConnection() {
            fun exposeStrim(input: String): String = strim(input)
        }
        assertEquals("", connection.exposeStrim(""))
        assertEquals("121NNY", connection.exposeStrim("\u0000\u0000121NNY\r\n"))
    }

    @Test
    fun toStringMasksSensitiveTags() {
        val login = Login().apply {
            UIDAlgorithm = "0"
            PWDAlgorithm = "0"
            loginUserId = "acs"
            loginPassword = "secret-password"
            locationCode = "loc"
        }
        val text = login.toString()
        assertTrue(text.startsWith("Login["))
        assertFalse(text.contains("secret-password"))
        assertTrue(text.contains("CO***|"))

        val checkout = CheckOut().apply {
            SCRenewalPolicy = false
            noBlock = false
            transactionDate = Wire.demangleDate("19700101    010000")
            institutionId = ""
            patronIdentifier = "004"
            itemIdentifier = "0207326"
            terminalPassword = "term-secret"
            patronPassword = "pin-secret"
        }
        val checkoutText = checkout.toString()
        assertTrue(checkoutText.startsWith("CheckOut["))
        assertFalse(checkoutText.contains("term-secret"))
        assertFalse(checkoutText.contains("pin-secret"))
        assertTrue(checkoutText.contains("AC***|"))
        assertTrue(checkoutText.contains("AD***|"))
    }

    @Test
    fun everyBuiltinCommandResolves() {
        val commands = SipRegistries.commands()
        assertEquals(31, commands.size)
        assertEquals(CheckOut::class.java.name, commands["11"])
        assertEquals(CheckIn::class.java.name, commands["09"])
        assertEquals(CheckOutResponse::class.java.name, commands["12"])
        assertEquals(CheckInResponse::class.java.name, commands["10"])
        assertEquals("11", SipRegistries.commandFor(CheckOut::class.java))
        assertEquals("09", SipRegistries.commandFor(CheckIn::class.java))
        assertEquals("12", SipRegistries.commandFor(CheckOutResponse::class.java))
        assertEquals("10", SipRegistries.commandFor(CheckInResponse::class.java))
    }
}
