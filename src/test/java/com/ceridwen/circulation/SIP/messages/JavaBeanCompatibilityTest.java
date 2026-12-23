package com.ceridwen.circulation.SIP.messages;

import com.ceridwen.circulation.SIP.exceptions.InvalidFieldLength;
import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted;
import com.ceridwen.circulation.SIP.exceptions.MessageNotUnderstood;
import com.ceridwen.circulation.SIP.netty.server.SIPDaemon;
import com.ceridwen.circulation.SIP.samples.netty.DummyDriver;
import com.ceridwen.circulation.SIP.transport.SocketConnection;
import org.junit.Assert;
import org.junit.Test;

public class JavaBeanCompatibilityTest {
    @Test
    public void checkoutBeansAndDriverSignatures() throws Exception {
        CheckOut message = new CheckOut();
        message.setPatronIdentifier("004");
        message.setItemIdentifier("0207326");
        message.setInstitutionId("");
        message.setTerminalPassword("");
        message.setSCRenewalPolicy(Boolean.FALSE);
        message.setNoBlock(Boolean.FALSE);
        message.setTransactionDate(new java.text.SimpleDateFormat("yyyyMMdd    HHmmss").parse("19700101    010000"));
        Assert.assertEquals("004", message.getPatronIdentifier());
        Assert.assertEquals("0207326", message.getItemIdentifier());
        Assert.assertEquals("", message.getInstitutionId());
        Assert.assertEquals("", message.getTerminalPassword());
        Assert.assertEquals(Boolean.FALSE, message.isSCRenewalPolicy());
        Assert.assertTrue(message.toString().contains("CheckOut"));
        String body = message.encode(null, false);
        Assert.assertTrue(body.contains("AA004|AB0207326|AC|AO|"));
        try {
            new SocketConnection().send(message);
            Assert.fail("unconnected send succeeded");
        } catch (Exception ignored) {
        }
        Assert.assertNotNull(SIPDaemon.class);
        Assert.assertNotNull(new DummyDriver().CheckOut(message));
        try {
            message.encode(null, false);
        } catch (MandatoryFieldOmitted | InvalidFieldLength | MessageNotUnderstood ex) {
            Assert.fail(ex.toString());
        }
    }
}
