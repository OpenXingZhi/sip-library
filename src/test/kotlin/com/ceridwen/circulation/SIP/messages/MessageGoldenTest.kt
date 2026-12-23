package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class MessageGoldenTest(private val case: GoldenCase) {
    @Test
    fun disableEncodeAutoPopulate() {
        if (case.label == "SCResend" || case.label == "ACSResend") return
        try {
            case.empty().encode(null, false)
            fail("Missing mandatory fields not caught")
        } catch (_: MandatoryFieldOmitted) {
            assertTrue(true)
        }
    }

    @Test
    fun disableDecodeAutoPopulate() {
        if (case.label == "SCResend" || case.label == "ACSResend") return
        try {
            Message.decode(case.command, null, false, false)
            fail("Missing mandatory fields not caught")
        } catch (_: MandatoryFieldOmitted) {
            assertTrue(true)
        }
    }

    @Test
    fun defaultEncode() {
        val expected = case.defaultWire ?: return fail("Message has no TestCaseDefault annotation")
        assertEquals(expected, case.empty().encode(null, true))
    }

    @Test
    fun populatedEncode() {
        val expected = case.populatedWire ?: return fail("Message has no TestCasePopulated annotation")
        assertEquals(expected, case.populated().encode(null, false))
    }

    @Test
    fun defaultDecode() {
        val expected = case.defaultWire ?: return fail("Message has no TestCaseDefault annotation")
        val decoded = Message.decode(expected, null, false, false)
        assertEquals(wire(case.defaultMessage()), wire(decoded))
    }

    @Test
    fun populatedDecode() {
        val expected = case.populatedWire ?: return fail("Message has no TestCasePopulated annotation")
        val decoded = Message.decode(expected, null, false, false)
        assertEquals(wire(case.populated()), wire(decoded))
    }

    @Test
    fun defaultRoundTrip() {
        val encoded = case.empty().encode('0', true)
        val decoded = Message.decode(encoded, '0', true, false)
        assertEquals(encoded, decoded.encode('0', false))
    }

    @Test
    fun populatedRoundTrip() {
        val encoded = case.populated().encode('0', false)
        val decoded = Message.decode(encoded, '0', true, false)
        assertEquals(encoded, decoded.encode('0', false))
    }

    private fun wire(message: Message): String = message.encode(null, false)

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun data(): List<Array<Any>> = goldenCases.map { arrayOf(it) }
    }
}
