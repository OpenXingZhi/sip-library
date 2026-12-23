package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.ACSStatus
import com.ceridwen.circulation.SIP.messages.SCStatus

interface StatusOperation {
    fun Status(msg: SCStatus): ACSStatus
}
