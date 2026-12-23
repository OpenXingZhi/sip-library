package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.RenewAll
import com.ceridwen.circulation.SIP.messages.RenewAllResponse

interface RenewAllOperation {
    fun RenewAll(msg: RenewAll): RenewAllResponse
}
