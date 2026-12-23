package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.BlockPatron
import com.ceridwen.circulation.SIP.messages.PatronStatusResponse

interface BlockPatronOperation {
    fun BlockPatron(msg: BlockPatron): PatronStatusResponse
}
