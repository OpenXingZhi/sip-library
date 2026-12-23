package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.CheckIn
import com.ceridwen.circulation.SIP.messages.CheckInResponse

interface CheckInOperation {
    fun CheckIn(msg: CheckIn): CheckInResponse
}
