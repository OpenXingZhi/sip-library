package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.PatronStatusRequest
import com.ceridwen.circulation.SIP.messages.PatronStatusResponse

interface PatronStatusOperation {
    fun PatronStatus(msg: PatronStatusRequest): PatronStatusResponse
}
