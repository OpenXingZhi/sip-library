package com.ceridwen.circulation.SIP.netty.server.driver.operation

import com.ceridwen.circulation.SIP.messages.Login
import com.ceridwen.circulation.SIP.messages.LoginResponse

interface LoginOperation {
    fun Login(msg: Login): LoginResponse
}
