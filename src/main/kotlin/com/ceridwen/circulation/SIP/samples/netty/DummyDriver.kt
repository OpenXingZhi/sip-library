package com.ceridwen.circulation.SIP.samples.netty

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
import com.ceridwen.circulation.SIP.netty.server.driver.AbstractDriver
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

class DummyDriver :
    AbstractDriver(),
    BlockPatronOperation,
    CheckInOperation,
    CheckOutOperation,
    EndPatronSessionOperation,
    FeePaidOperation,
    HoldOperation,
    ItemInformationOperation,
    ItemStatusUpdateOperation,
    LoginOperation,
    PatronEnableOperation,
    PatronInformationOperation,
    PatronStatusOperation,
    RenewAllOperation,
    RenewOperation {
    override fun Status(status: ACSStatus, msg: SCStatus): ACSStatus {
        status.ACSRenewalPolicy = false
        status.checkInOk = true
        status.checkOutOk = true
        status.offlineOk = false
        status.statusUpdateOk = true
        return status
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
