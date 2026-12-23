package com.ceridwen.circulation.SIP.netty.server.driver

import com.ceridwen.circulation.SIP.netty.server.driver.operation.RequestResendOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.StatusOperation

interface Driver : RequestResendOperation, StatusOperation
