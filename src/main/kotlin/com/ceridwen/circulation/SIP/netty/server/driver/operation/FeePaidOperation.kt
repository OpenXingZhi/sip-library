package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.FeePaid
import com.ceridwen.circulation.SIP.messages.FeePaidResponse

interface FeePaidOperation {
    fun FeePaid(msg: FeePaid): FeePaidResponse
}
