package com.ceridwen.circulation.SIP.netty.server.driver

import com.ceridwen.circulation.SIP.messages.ACSStatus
import com.ceridwen.circulation.SIP.messages.SCStatus
import com.ceridwen.circulation.SIP.netty.server.driver.operation.BlockPatronOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.CheckInOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.CheckOutOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.EndPatronSessionOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.FeePaidOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.HoldOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.ItemInformationOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.ItemStatusUpdateOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.LoginOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.PatronEnableOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.PatronInformationOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.PatronStatusOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.RenewAllOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.RenewOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.RequestResendOperation
import com.ceridwen.circulation.SIP.netty.server.driver.operation.StatusOperation
import com.ceridwen.circulation.SIP.types.enumerations.ProtocolVersion
import java.util.Date

abstract class AbstractDriver : Driver {
    final override fun Status(msg: SCStatus): ACSStatus {
        val response = ACSStatus()
        if (this is BlockPatronOperation) {
            response.supportedMessages!!.setBlockPatron(true)
        }
        if (this is CheckInOperation) {
            response.supportedMessages!!.setCheckIn(true)
        }
        if (this is CheckOutOperation) {
            response.supportedMessages!!.setCheckOut(true)
        }
        if (this is EndPatronSessionOperation) {
            response.supportedMessages!!.setEndPatronSession(true)
        }
        if (this is FeePaidOperation) {
            response.supportedMessages!!.setFeePaid(true)
        }
        if (this is HoldOperation) {
            response.supportedMessages!!.setHold(true)
        }
        if (this is ItemInformationOperation) {
            response.supportedMessages!!.setItemInformation(true)
        }
        if (this is ItemStatusUpdateOperation) {
            response.supportedMessages!!.setItemStatusUpdate(true)
        }
        if (this is LoginOperation) {
            response.supportedMessages!!.setLogin(true)
        }
        if (this is PatronEnableOperation) {
            response.supportedMessages!!.setPatronEnable(true)
        }
        if (this is PatronInformationOperation) {
            response.supportedMessages!!.setPatronInformation(true)
        }
        if (this is PatronStatusOperation) {
            response.supportedMessages!!.setPatronStatusRequest(true)
        }
        if (this is RenewOperation) {
            response.supportedMessages!!.setRenew(true)
        }
        if (this is RenewAllOperation) {
            response.supportedMessages!!.setRenewAll(true)
        }
        if (this is RequestResendOperation) {
            response.supportedMessages!!.setRequestScAcsResend(true)
        }
        if (this is StatusOperation) {
            response.supportedMessages!!.setScAcsStatus(true)
        }
        response.dateTimeSync = Date()
        response.protocolVersion = ProtocolVersion.VERSION_2_00
        response.retriesAllowed = 999
        response.timeoutPeriod = 999
        response.onlineStatus = true
        return Status(response, msg)
    }

    abstract fun Status(status: ACSStatus, msg: SCStatus): ACSStatus
}
