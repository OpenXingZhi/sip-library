package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.ItemInformation
import com.ceridwen.circulation.SIP.messages.ItemInformationResponse

interface ItemInformationOperation {
    fun ItemInformation(msg: ItemInformation): ItemInformationResponse
}
