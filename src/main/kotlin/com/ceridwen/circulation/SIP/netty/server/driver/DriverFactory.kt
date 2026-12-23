package com.ceridwen.circulation.SIP.netty.server.driver

interface DriverFactory {
    fun getDriver(): Driver
}
