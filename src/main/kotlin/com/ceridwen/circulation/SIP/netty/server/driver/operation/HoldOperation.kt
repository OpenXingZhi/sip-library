package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.Hold
import com.ceridwen.circulation.SIP.messages.HoldResponse

interface HoldOperation {
    fun Hold(msg: Hold): HoldResponse
}
