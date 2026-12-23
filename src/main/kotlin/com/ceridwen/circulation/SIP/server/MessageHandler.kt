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
interface MessageHandler {
    fun Status(msg: SCStatus): ACSStatus
    fun BlockPatron(msg: BlockPatron): PatronStatusResponse
    fun CheckIn(msg: CheckIn): CheckInResponse
    fun CheckOut(msg: CheckOut): CheckOutResponse
    fun EndPatronSession(msg: EndPatronSession): EndSessionResponse
    fun FeePaid(msg: FeePaid): FeePaidResponse
    fun Hold(msg: Hold): HoldResponse
    fun ItemInformation(msg: ItemInformation): ItemInformationResponse
    fun ItemStatusUpdate(msg: ItemStatusUpdate): ItemStatusUpdateResponse
    fun Login(msg: Login): LoginResponse
    fun PatronEnable(msg: PatronEnable): PatronEnableResponse
    fun PatronInformation(msg: PatronInformation): PatronInformationResponse
    fun PatronStatus(msg: PatronStatusRequest): PatronStatusResponse
    fun Renew(msg: Renew): RenewResponse
    fun RenewAll(msg: RenewAll): RenewAllResponse
}
