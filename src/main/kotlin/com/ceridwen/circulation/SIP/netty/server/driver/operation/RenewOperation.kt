package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.Renew
import com.ceridwen.circulation.SIP.messages.RenewResponse

interface RenewOperation {
    fun Renew(msg: Renew): RenewResponse
}
