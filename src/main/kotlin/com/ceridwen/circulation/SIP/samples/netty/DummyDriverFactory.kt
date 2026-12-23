package com.ceridwen.circulation.SIP.samples.netty

import com.ceridwen.circulation.SIP.netty.server.driver.Driver
import com.ceridwen.circulation.SIP.netty.server.driver.DriverFactory

class DummyDriverFactory : DriverFactory {
    override fun getDriver(): Driver = DummyDriver()
}
