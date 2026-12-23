package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.ItemStatusUpdate
import com.ceridwen.circulation.SIP.messages.ItemStatusUpdateResponse

interface ItemStatusUpdateOperation {
    fun ItemStatusUpdate(msg: ItemStatusUpdate): ItemStatusUpdateResponse
}
