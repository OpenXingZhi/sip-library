package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.PatronEnable
import com.ceridwen.circulation.SIP.messages.PatronEnableResponse

interface PatronEnableOperation {
    fun PatronEnable(msg: PatronEnable): PatronEnableResponse
}
