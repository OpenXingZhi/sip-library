package com.ceridwen.circulation.SIP.server

import com.ceridwen.circulation.SIP.messages.ACSStatus
import com.ceridwen.circulation.SIP.messages.BlockPatron
import com.ceridwen.circulation.SIP.messages.CheckIn
import com.ceridwen.circulation.SIP.messages.CheckInResponse
import com.ceridwen.circulation.SIP.messages.CheckOut
import com.ceridwen.circulation.SIP.messages.CheckOutResponse
import com.ceridwen.circulation.SIP.messages.EndPatronSession
import com.ceridwen.circulation.SIP.messages.EndSessionResponse
import com.ceridwen.circulation.SIP.messages.FeePaid
import com.ceridwen.circulation.SIP.messages.FeePaidResponse
import com.ceridwen.circulation.SIP.messages.Hold
import com.ceridwen.circulation.SIP.messages.HoldResponse
import com.ceridwen.circulation.SIP.messages.ItemInformation
import com.ceridwen.circulation.SIP.messages.ItemInformationResponse
import com.ceridwen.circulation.SIP.messages.ItemStatusUpdate
import com.ceridwen.circulation.SIP.messages.ItemStatusUpdateResponse
import com.ceridwen.circulation.SIP.messages.Login
import com.ceridwen.circulation.SIP.messages.LoginResponse
import com.ceridwen.circulation.SIP.messages.PatronEnable
import com.ceridwen.circulation.SIP.messages.PatronEnableResponse
import com.ceridwen.circulation.SIP.messages.PatronInformation
import com.ceridwen.circulation.SIP.messages.PatronInformationResponse
import com.ceridwen.circulation.SIP.messages.PatronStatusRequest
import com.ceridwen.circulation.SIP.messages.PatronStatusResponse
import com.ceridwen.circulation.SIP.messages.Renew
import com.ceridwen.circulation.SIP.messages.RenewAll
import com.ceridwen.circulation.SIP.messages.RenewAllResponse
import com.ceridwen.circulation.SIP.messages.RenewResponse
import com.ceridwen.circulation.SIP.messages.SCStatus

@Deprecated("")
class MessageHandlerDummyImpl : MessageHandler {
    override fun Status(msg: SCStatus): ACSStatus {
        val response = ACSStatus()
        response.supportedMessages!!.setBlockPatron(true)
        response.supportedMessages!!.setCheckIn(true)
        response.supportedMessages!!.setCheckOut(true)
        response.supportedMessages!!.setEndPatronSession(true)
        response.supportedMessages!!.setFeePaid(true)
        response.supportedMessages!!.setHold(true)
        response.supportedMessages!!.setItemInformation(true)
        response.supportedMessages!!.setItemStatusUpdate(true)
        response.supportedMessages!!.setLogin(true)
        response.supportedMessages!!.setPatronEnable(true)
        response.supportedMessages!!.setPatronInformation(true)
        response.supportedMessages!!.setPatronStatusRequest(true)
        response.supportedMessages!!.setRenew(true)
        response.supportedMessages!!.setRenewAll(true)
        response.supportedMessages!!.setScAcsStatus(true)
        response.supportedMessages!!.setRequestScAcsResend(true)
        return response
    }

    override fun BlockPatron(msg: BlockPatron): PatronStatusResponse = PatronStatusResponse()

    override fun CheckIn(msg: CheckIn): CheckInResponse = CheckInResponse()

    override fun CheckOut(msg: CheckOut): CheckOutResponse = CheckOutResponse()

    override fun EndPatronSession(msg: EndPatronSession): EndSessionResponse = EndSessionResponse()

    override fun FeePaid(msg: FeePaid): FeePaidResponse = FeePaidResponse()

    override fun Hold(msg: Hold): HoldResponse = HoldResponse()

    override fun ItemInformation(msg: ItemInformation): ItemInformationResponse = ItemInformationResponse()

    override fun ItemStatusUpdate(msg: ItemStatusUpdate): ItemStatusUpdateResponse = ItemStatusUpdateResponse()

    override fun Login(msg: Login): LoginResponse = LoginResponse()

    override fun PatronEnable(msg: PatronEnable): PatronEnableResponse = PatronEnableResponse()

    override fun PatronInformation(msg: PatronInformation): PatronInformationResponse = PatronInformationResponse()

    override fun PatronStatus(msg: PatronStatusRequest): PatronStatusResponse = PatronStatusResponse()

    override fun Renew(msg: Renew): RenewResponse = RenewResponse()

    override fun RenewAll(msg: RenewAll): RenewAllResponse = RenewAllResponse()
}
