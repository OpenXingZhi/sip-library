package com.ceridwen.circulation.SIP.messages

import com.ceridwen.circulation.SIP.codec.Wire
import com.ceridwen.circulation.SIP.types.enumerations.*
import java.util.Date

val goldenEpoch: Date = Wire.demangleDate("19700101    010000")!!

fun emptyACSResend(): ACSResend = ACSResend().apply {
}

fun defaultACSResend(): ACSResend = ACSResend().apply {
}

fun populatedACSResend(): ACSResend = ACSResend().apply {
}

fun emptyACSStatus(): ACSStatus = ACSStatus().apply {
    dateTimeSync = goldenEpoch
}

fun defaultACSStatus(): ACSStatus = ACSStatus().apply {
    onlineStatus = false
    checkInOk = false
    checkOutOk = false
    ACSRenewalPolicy = false
    statusUpdateOk = false
    offlineOk = false
    timeoutPeriod = 0
    retriesAllowed = 0
    dateTimeSync = goldenEpoch
    protocolVersion = ProtocolVersion.VERSION_2_00
    institutionId = ""
}

fun populatedACSStatus(): ACSStatus = ACSStatus().apply {
    onlineStatus = true
    checkInOk = true
    checkOutOk = true
    ACSRenewalPolicy = true
    statusUpdateOk = true
    offlineOk = true
    timeoutPeriod = 123
    retriesAllowed = 123
    dateTimeSync = goldenEpoch
    protocolVersion = ProtocolVersion.VERSION_1_00
    institutionId = "institutionId"
    libraryName = "libraryName"

        supportedMessages!!.setBlockPatron(true)
        supportedMessages!!.setCheckIn(true)
        supportedMessages!!.setCheckOut(true)
        supportedMessages!!.setEndPatronSession(true)
        supportedMessages!!.setFeePaid(true)
        supportedMessages!!.setHold(true)
        supportedMessages!!.setItemInformation(true)
        supportedMessages!!.setItemStatusUpdate(true)
        supportedMessages!!.setLogin(true)
        supportedMessages!!.setPatronEnable(true)
        supportedMessages!!.setPatronInformation(true)
        supportedMessages!!.setPatronStatusRequest(true)
        supportedMessages!!.setRenew(true)
        supportedMessages!!.setRenewAll(true)
        supportedMessages!!.setRequestScAcsResend(true)
        supportedMessages!!.setScAcsStatus(true)
    terminalLocation = "terminalLocation"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyBlockPatron(): BlockPatron = BlockPatron().apply {
    transactionDate = goldenEpoch
}

fun defaultBlockPatron(): BlockPatron = BlockPatron().apply {
    cardRetained = false
    transactionDate = goldenEpoch
    institutionId = ""
    blockedCardMessage = ""
    patronIdentifier = ""
    terminalPassword = ""
}

fun populatedBlockPatron(): BlockPatron = BlockPatron().apply {
    cardRetained = true
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    blockedCardMessage = "blockedCardMessage"
    patronIdentifier = "patronIdentifier"
    terminalPassword = "terminalPassword"
}

fun emptyCheckIn(): CheckIn = CheckIn().apply {
    transactionDate = goldenEpoch
}

fun defaultCheckIn(): CheckIn = CheckIn().apply {
    noBlock = false
    transactionDate = goldenEpoch
    currentLocation = ""
    institutionId = ""
    itemIdentifier = ""
    terminalPassword = ""
}

fun populatedCheckIn(): CheckIn = CheckIn().apply {
    noBlock = true
    transactionDate = goldenEpoch
    returnDate = goldenEpoch
    currentLocation = "currentLocation"
    institutionId = "institutionId"
    itemIdentifier = "itemIdentifier"
    terminalPassword = "terminalPassword"
    itemProperties = "itemProperties"
    cancel = true
}

fun emptyCheckInResponse(): CheckInResponse = CheckInResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultCheckInResponse(): CheckInResponse = CheckInResponse().apply {
    ok = false
    resensitize = false
    alert = false
    transactionDate = goldenEpoch
    institutionId = ""
    itemIdentifier = ""
    permanentLocation = ""
}

fun populatedCheckInResponse(): CheckInResponse = CheckInResponse().apply {
    ok = true
    resensitize = true
    magneticMedia = true
    alert = true
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    itemIdentifier = "itemIdentifier"
    permanentLocation = "permanentLocation"
    titleIdentifier = "titleIdentifier"
    sortBin = "sortBin"
    patronIdentifier = "patronIdentifier"
    mediaType = MediaType.BOOK_WITH_AUDIO_TAPE
    itemProperties = "itemProperties"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyCheckOut(): CheckOut = CheckOut().apply {
    transactionDate = goldenEpoch
}

fun defaultCheckOut(): CheckOut = CheckOut().apply {
    SCRenewalPolicy = false
    noBlock = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    itemIdentifier = ""
    terminalPassword = ""
}

fun populatedCheckOut(): CheckOut = CheckOut().apply {
    SCRenewalPolicy = true
    noBlock = true
    transactionDate = goldenEpoch
    nbDueDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    itemIdentifier = "itemIdentifier"
    terminalPassword = "terminalPassword"
    itemProperties = "itemProperties"
    patronPassword = "patronPassword"
    feeAcknowledged = true
    cancel = true
}

fun emptyCheckOutResponse(): CheckOutResponse = CheckOutResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultCheckOutResponse(): CheckOutResponse = CheckOutResponse().apply {
    ok = false
    renewalOk = false
    desensitize = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    itemIdentifier = ""
    titleIdentifier = ""
    dueDate = ""
}

fun populatedCheckOutResponse(): CheckOutResponse = CheckOutResponse().apply {
    ok = true
    renewalOk = true
    magneticMedia = true
    desensitize = true
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    dueDate = "dueDate"
    feeType = FeeType.HOLD_FEE
    securityInhibit = true
    currencyType = CurrencyType.UK_POUNDS
    feeAmount = "feeAmount"
    mediaType = MediaType.BOOK_WITH_AUDIO_TAPE
    itemProperties = "itemProperties"
    transactionId = "transactionId"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyEndPatronSession(): EndPatronSession = EndPatronSession().apply {
    transactionDate = goldenEpoch
}

fun defaultEndPatronSession(): EndPatronSession = EndPatronSession().apply {
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    terminalPassword = ""
    patronPassword = ""
}

fun populatedEndPatronSession(): EndPatronSession = EndPatronSession().apply {
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    terminalPassword = "terminalPassword"
    patronPassword = "patronPassword"
}

fun emptyEndSessionResponse(): EndSessionResponse = EndSessionResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultEndSessionResponse(): EndSessionResponse = EndSessionResponse().apply {
    endSession = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedEndSessionResponse(): EndSessionResponse = EndSessionResponse().apply {
    endSession = true
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyFeePaid(): FeePaid = FeePaid().apply {
    transactionDate = goldenEpoch
}

fun defaultFeePaid(): FeePaid = FeePaid().apply {
    transactionDate = goldenEpoch
    feeType = FeeType.OTHER
    paymentType = PaymentType.CASH
    currencyType = CurrencyType.US_DOLLARS
    feeAmount = ""
    institutionId = ""
    patronIdentifier = ""
}

fun populatedFeePaid(): FeePaid = FeePaid().apply {
    transactionDate = goldenEpoch
    feeType = FeeType.HOLD_FEE
    paymentType = PaymentType.CREDIT_CARD
    currencyType = CurrencyType.UK_POUNDS
    feeAmount = "feeAmount"
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    terminalPassword = "terminalPassword"
    patronPassword = "patronPassword"
    feeIdentifier = "feeIdentifier"
    transactionId = "transactionId"
}

fun emptyFeePaidResponse(): FeePaidResponse = FeePaidResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultFeePaidResponse(): FeePaidResponse = FeePaidResponse().apply {
    paymentAccepted = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedFeePaidResponse(): FeePaidResponse = FeePaidResponse().apply {
    paymentAccepted = true
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    transactionId = "transactionId"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyHold(): Hold = Hold().apply {
    transactionDate = goldenEpoch
}

fun defaultHold(): Hold = Hold().apply {
    holdMode = HoldMode.CHANGE
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedHold(): Hold = Hold().apply {
    holdMode = HoldMode.DELETE
    transactionDate = goldenEpoch
    expirationDate = goldenEpoch
    pickupLocation = "pickupLocation"
    holdType = HoldType.SUBLOCATION_COPY
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    patronPassword = "patronPassword"
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    terminalPassword = "terminalPassword"
    feeAcknowledged = true
}

fun emptyHoldResponse(): HoldResponse = HoldResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultHoldResponse(): HoldResponse = HoldResponse().apply {
    ok = false
    available = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedHoldResponse(): HoldResponse = HoldResponse().apply {
    ok = true
    available = true
    transactionDate = goldenEpoch
    expirationDate = goldenEpoch
    queuePosition = 123456789
    pickupLocation = "pickupLocation"
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyItemInformation(): ItemInformation = ItemInformation().apply {
    transactionDate = goldenEpoch
}

fun defaultItemInformation(): ItemInformation = ItemInformation().apply {
    transactionDate = goldenEpoch
    institutionId = ""
    itemIdentifier = ""
}

fun populatedItemInformation(): ItemInformation = ItemInformation().apply {
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    itemIdentifier = "itemIdentifier"
    terminalPassword = "terminalPassword"
}

fun emptyItemInformationResponse(): ItemInformationResponse = ItemInformationResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultItemInformationResponse(): ItemInformationResponse = ItemInformationResponse().apply {
    circulationStatus = CirculationStatus.OTHER
    securityMarker = SecurityMarker.OTHER
    feeType = FeeType.OTHER
    transactionDate = goldenEpoch
    holdQueueLength = 0
    itemIdentifier = ""
    titleIdentifier = ""
}

fun populatedItemInformationResponse(): ItemInformationResponse = ItemInformationResponse().apply {
    circulationStatus = CirculationStatus.MISSING
    securityMarker = SecurityMarker.WHISPER_TAPE
    feeType = FeeType.HOLD_FEE
    transactionDate = goldenEpoch
    holdQueueLength = 12345
    dueDate = "dueDate"
    recallDate = goldenEpoch
    holdPickupDate = goldenEpoch
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    owner = "owner"
    currencyType = CurrencyType.UK_POUNDS
    feeAmount = "feeAmount"
    mediaType = MediaType.BOOK_WITH_AUDIO_TAPE
    permanentLocation = "permanentLocation"
    currentLocation = "currentLocation"
    itemProperties = "itemProperties"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyItemStatusUpdate(): ItemStatusUpdate = ItemStatusUpdate().apply {
    transactionDate = goldenEpoch
}

fun defaultItemStatusUpdate(): ItemStatusUpdate = ItemStatusUpdate().apply {
    transactionDate = goldenEpoch
    institutionId = ""
    itemIdentifier = ""
    itemProperties = ""
}

fun populatedItemStatusUpdate(): ItemStatusUpdate = ItemStatusUpdate().apply {
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    itemIdentifier = "itemIdentifier"
    terminalPassword = "terminalPassword"
    itemProperties = "itemProperties"
}

fun emptyItemStatusUpdateResponse(): ItemStatusUpdateResponse = ItemStatusUpdateResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultItemStatusUpdateResponse(): ItemStatusUpdateResponse = ItemStatusUpdateResponse().apply {
    ok = false
    transactionDate = goldenEpoch
    itemIdentifier = ""
}

fun populatedItemStatusUpdateResponse(): ItemStatusUpdateResponse = ItemStatusUpdateResponse().apply {
    ok = true
    transactionDate = goldenEpoch
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    itemProperties = "itemProperties"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyLogin(): Login = Login().apply {
}

fun defaultLogin(): Login = Login().apply {
    UIDAlgorithm = " "
    PWDAlgorithm = " "
    loginUserId = ""
    loginPassword = ""
}

fun populatedLogin(): Login = Login().apply {
    UIDAlgorithm = "U"
    PWDAlgorithm = "P"
    loginUserId = "loginUserId"
    loginPassword = "loginPassword"
    locationCode = "locationCode"
}

fun emptyLoginResponse(): LoginResponse = LoginResponse().apply {
}

fun defaultLoginResponse(): LoginResponse = LoginResponse().apply {
    ok = false
}

fun populatedLoginResponse(): LoginResponse = LoginResponse().apply {
    ok = true
}

fun emptyPatronEnable(): PatronEnable = PatronEnable().apply {
    transactionDate = goldenEpoch
}

fun defaultPatronEnable(): PatronEnable = PatronEnable().apply {
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedPatronEnable(): PatronEnable = PatronEnable().apply {
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    terminalPassword = "terminalPassword"
    patronPassword = "patronPassword"
}

fun emptyPatronEnableResponse(): PatronEnableResponse = PatronEnableResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultPatronEnableResponse(): PatronEnableResponse = PatronEnableResponse().apply {
    language = Language.UNKNOWN
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    personalName = ""
}

fun populatedPatronEnableResponse(): PatronEnableResponse = PatronEnableResponse().apply {

        patronStatus!!.setCardReportedLost(true)
        patronStatus!!.setChargePrivilegesDenied(true)
        patronStatus!!.setExcessiveOutstandingFees(true)
        patronStatus!!.setExcessiveOutstandingFines(true)
        patronStatus!!.setHoldPrivilegesDenied(true)
        patronStatus!!.setRecallOverdue(true)
        patronStatus!!.setRecallPrivilegesDenied(true)
        patronStatus!!.setRenewalPrivilegesDenied(true)
        patronStatus!!.setTooManyClaimsOfItemsReturned(true)
        patronStatus!!.setTooManyItemsBilled(true)
        patronStatus!!.setTooManyItemsCharged(true)
        patronStatus!!.setTooManyItemsLost(true)
        patronStatus!!.setTooManyItemsOverdue(true)
        patronStatus!!.setTooManyRenewals(true)
    language = Language.TAIWANESE
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    personalName = "personalName"
    validPatronPassword = true
    screenMessage = "screenMessage"
    printLine = "printLine"
    validPatron = true
}

fun emptyPatronInformation(): PatronInformation = PatronInformation().apply {
    transactionDate = goldenEpoch
}

fun defaultPatronInformation(): PatronInformation = PatronInformation().apply {
    language = Language.UNKNOWN
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedPatronInformation(): PatronInformation = PatronInformation().apply {
    language = Language.TAIWANESE
    transactionDate = goldenEpoch

        summary!!.setChargedItems(true)
        summary!!.setFeeItems(true)
        summary!!.setFineItems(true)
        summary!!.setHoldItems(true)
        summary!!.setOverdueItems(true)
        summary!!.setRecallItems(true)
        summary!!.setUnavaibleHolds(true)
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    terminalPassword = "terminalPassword"
    patronPassword = "patronPassword"
    startItem = 123456789
    endItem = 123456789
}

fun emptyPatronInformationResponse(): PatronInformationResponse = PatronInformationResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultPatronInformationResponse(): PatronInformationResponse = PatronInformationResponse().apply {
    language = Language.UNKNOWN
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    personalName = ""
}

fun populatedPatronInformationResponse(): PatronInformationResponse = PatronInformationResponse().apply {

        patronStatus!!.setCardReportedLost(true)
        patronStatus!!.setChargePrivilegesDenied(true)
        patronStatus!!.setExcessiveOutstandingFees(true)
        patronStatus!!.setExcessiveOutstandingFines(true)
        patronStatus!!.setHoldPrivilegesDenied(true)
        patronStatus!!.setRecallOverdue(true)
        patronStatus!!.setRecallPrivilegesDenied(true)
        patronStatus!!.setRenewalPrivilegesDenied(true)
        patronStatus!!.setTooManyClaimsOfItemsReturned(true)
        patronStatus!!.setTooManyItemsBilled(true)
        patronStatus!!.setTooManyItemsCharged(true)
        patronStatus!!.setTooManyItemsLost(true)
        patronStatus!!.setTooManyItemsOverdue(true)
        patronStatus!!.setTooManyRenewals(true)
    language = Language.TAIWANESE
    transactionDate = goldenEpoch
    holdItemsCount = 1234
    overdueItemsCount = 1234
    chargedItemsCount = 1234
    fineItemsCount = 1234
    recallItemsCount = 1234
    unavailableHoldsCount = 1234
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    personalName = "personalName"
    holdItemsLimit = 1234
    overdueItemsLimit = 1234
    chargedItemsLimit = 1234
    validPatron = true
    validPatronPassword = true
    currencyType = CurrencyType.UK_POUNDS
    feeAmount = "feeAmount"
    feeLimit = "feeLimit"
    holdItems = arrayOf("holdItems1", "holdItems2")
    overdueItems = arrayOf("overdueItems1", "overdueItems2")
    chargedItems = arrayOf("chargedItems1", "chargedItems2")
    fineItems = arrayOf("fineItems1", "fineItems2")
    recallItems = arrayOf("recallItems1", "recallItems2")
    unavailableHoldItems = arrayOf("unavailableHoldItems1", "unavailableHoldItems2")
    homeAddress = "homeAddress"
    emailAddress = "emailAddress"
    homePhoneNumber = "homePhoneNumber"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyPatronStatusRequest(): PatronStatusRequest = PatronStatusRequest().apply {
    transactionDate = goldenEpoch
}

fun defaultPatronStatusRequest(): PatronStatusRequest = PatronStatusRequest().apply {
    language = Language.UNKNOWN
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    terminalPassword = ""
    patronPassword = ""
}

fun populatedPatronStatusRequest(): PatronStatusRequest = PatronStatusRequest().apply {
    language = Language.TAIWANESE
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    terminalPassword = "terminalPassword"
    patronPassword = "patronPassword"
}

fun emptyPatronStatusResponse(): PatronStatusResponse = PatronStatusResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultPatronStatusResponse(): PatronStatusResponse = PatronStatusResponse().apply {
    language = Language.UNKNOWN
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    personalName = ""
}

fun populatedPatronStatusResponse(): PatronStatusResponse = PatronStatusResponse().apply {

        patronStatus!!.setCardReportedLost(true)
        patronStatus!!.setChargePrivilegesDenied(true)
        patronStatus!!.setExcessiveOutstandingFees(true)
        patronStatus!!.setExcessiveOutstandingFines(true)
        patronStatus!!.setHoldPrivilegesDenied(true)
        patronStatus!!.setRecallOverdue(true)
        patronStatus!!.setRecallPrivilegesDenied(true)
        patronStatus!!.setRenewalPrivilegesDenied(true)
        patronStatus!!.setTooManyClaimsOfItemsReturned(true)
        patronStatus!!.setTooManyItemsBilled(true)
        patronStatus!!.setTooManyItemsCharged(true)
        patronStatus!!.setTooManyItemsLost(true)
        patronStatus!!.setTooManyItemsOverdue(true)
        patronStatus!!.setTooManyRenewals(true)
    language = Language.TAIWANESE
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    personalName = "personalName"
    validPatron = true
    validPatronPassword = true
    currencyType = CurrencyType.UK_POUNDS
    feeAmount = "feeAmount"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyRenew(): Renew = Renew().apply {
    transactionDate = goldenEpoch
}

fun defaultRenew(): Renew = Renew().apply {
    thirdPartyAllowed = false
    noBlock = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedRenew(): Renew = Renew().apply {
    thirdPartyAllowed = true
    noBlock = true
    transactionDate = goldenEpoch
    nbDueDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    patronPassword = "patronPassword"
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    terminalPassword = "terminalPassword"
    itemProperties = "itemProperties"
    feeAcknowledged = true
}

fun emptyRenewAll(): RenewAll = RenewAll().apply {
    transactionDate = goldenEpoch
}

fun defaultRenewAll(): RenewAll = RenewAll().apply {
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
}

fun populatedRenewAll(): RenewAll = RenewAll().apply {
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    patronPassword = "patronPassword"
    terminalPassword = "terminalPassword"
    feeAcknowledged = true
}

fun emptyRenewAllResponse(): RenewAllResponse = RenewAllResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultRenewAllResponse(): RenewAllResponse = RenewAllResponse().apply {
    ok = false
    renewedCount = 0
    unrenewedCount = 0
    transactionDate = goldenEpoch
    institutionId = ""
}

fun populatedRenewAllResponse(): RenewAllResponse = RenewAllResponse().apply {
    ok = true
    renewedCount = 1234
    unrenewedCount = 1234
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptyRenewResponse(): RenewResponse = RenewResponse().apply {
    transactionDate = goldenEpoch
}

fun defaultRenewResponse(): RenewResponse = RenewResponse().apply {
    ok = false
    renewalOk = false
    desensitize = false
    transactionDate = goldenEpoch
    institutionId = ""
    patronIdentifier = ""
    itemIdentifier = ""
    titleIdentifier = ""
    dueDate = ""
}

fun populatedRenewResponse(): RenewResponse = RenewResponse().apply {
    ok = true
    renewalOk = true
    magneticMedia = true
    desensitize = true
    transactionDate = goldenEpoch
    institutionId = "institutionId"
    patronIdentifier = "patronIdentifier"
    itemIdentifier = "itemIdentifier"
    titleIdentifier = "titleIdentifier"
    dueDate = "dueDate"
    feeType = FeeType.HOLD_FEE
    securityInhibit = true
    currencyType = CurrencyType.UK_POUNDS
    feeAmount = "feeAmount"
    mediaType = MediaType.BOOK_WITH_AUDIO_TAPE
    itemProperties = "itemProperties"
    transactionId = "transactionId"
    screenMessage = "screenMessage"
    printLine = "printLine"
}

fun emptySCResend(): SCResend = SCResend().apply {
}

fun defaultSCResend(): SCResend = SCResend().apply {
}

fun populatedSCResend(): SCResend = SCResend().apply {
}

fun emptySCStatus(): SCStatus = SCStatus().apply {
}

fun defaultSCStatus(): SCStatus = SCStatus().apply {
    statusCode = StatusCode.OK
    maxPrintWidth = 0
    protocolVersion = ProtocolVersion.VERSION_2_00
}

fun populatedSCStatus(): SCStatus = SCStatus().apply {
    statusCode = StatusCode.SHUTTING_DOWN
    maxPrintWidth = 123
    protocolVersion = ProtocolVersion.VERSION_1_00
}

data class GoldenCase(
    val label: String,
    val command: String,
    val defaultWire: String?,
    val populatedWire: String?,
    val empty: () -> Message,
    val defaultMessage: () -> Message,
    val populated: () -> Message,
) {
    override fun toString(): String = label
}

val goldenCases: List<GoldenCase> = listOf(
    GoldenCase("ACSResend", "97", "97AZFEF5", "97AZFEF5", ::emptyACSResend, ::defaultACSResend, ::populatedACSResend),
    GoldenCase("ACSStatus", "98", "98NNNNNN00000019700101    0100002.00AO|BXNNNNNNNNNNNNNNNN|", "98YYYYYY12312319700101    0100001.00AFscreenMessage|AGprintLine|AMlibraryName|ANterminalLocation|AOinstitutionId|BXYYYYYYYYYYYYYYYY|", ::emptyACSStatus, ::defaultACSStatus, ::populatedACSStatus),
    GoldenCase("BlockPatron", "01", "01N19700101    010000AA|AC|AL|AO|", "01Y19700101    010000AApatronIdentifier|ACterminalPassword|ALblockedCardMessage|AOinstitutionId|", ::emptyBlockPatron, ::defaultBlockPatron, ::populatedBlockPatron),
    GoldenCase("CheckIn", "09", "09N19700101    010000                  AB|AC|AO|AP|", "09Y19700101    01000019700101    010000ABitemIdentifier|ACterminalPassword|AOinstitutionId|APcurrentLocation|BIY|CHitemProperties|", ::emptyCheckIn, ::defaultCheckIn, ::populatedCheckIn),
    GoldenCase("CheckInResponse", "10", "100NUN19700101    010000AB|AO|AQ|", "101YYY19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AJtitleIdentifier|AOinstitutionId|AQpermanentLocation|CHitemProperties|CK010|CLsortBin|", ::emptyCheckInResponse, ::defaultCheckInResponse, ::populatedCheckInResponse),
    GoldenCase("CheckOut", "11", "11NN19700101    010000                  AA|AB|AC|AO|", "11YY19700101    01000019700101    010000AApatronIdentifier|ABitemIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BIY|BOY|CHitemProperties|", ::emptyCheckOut, ::defaultCheckOut, ::populatedCheckOut),
    GoldenCase("CheckOutResponse", "12", "120NUN19700101    010000AA|AB|AH|AJ|AO|", "121YYY19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AHdueDate|AJtitleIdentifier|AOinstitutionId|BHGBP|BKtransactionId|BT09|BVfeeAmount|CHitemProperties|CIY|CK010|", ::emptyCheckOutResponse, ::defaultCheckOutResponse, ::populatedCheckOutResponse),
    GoldenCase("EndPatronSession", "35", "3519700101    010000AA|AC|AD|AO|", "3519700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|", ::emptyEndPatronSession, ::defaultEndPatronSession, ::populatedEndPatronSession),
    GoldenCase("EndSessionResponse", "36", "36N19700101    010000AA|AO|", "36Y19700101    010000AApatronIdentifier|AFscreenMessage|AGprintLine|AOinstitutionId|", ::emptyEndSessionResponse, ::defaultEndSessionResponse, ::populatedEndSessionResponse),
    GoldenCase("FeePaid", "37", "3719700101    0100000100USDAA|AO|BV|", "3719700101    0100000902GBPAApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BKtransactionId|BVfeeAmount|CGfeeIdentifier|", ::emptyFeePaid, ::defaultFeePaid, ::populatedFeePaid),
    GoldenCase("FeePaidResponse", "38", "38N19700101    010000AA|AO|", "38Y19700101    010000AApatronIdentifier|AFscreenMessage|AGprintLine|AOinstitutionId|BKtransactionId|", ::emptyFeePaidResponse, ::defaultFeePaidResponse, ::populatedFeePaidResponse),
    GoldenCase("Hold", "15", "15*19700101    010000AA|AO|", "15-19700101    010000AApatronIdentifier|ABitemIdentifier|ACterminalPassword|ADpatronPassword|AJtitleIdentifier|AOinstitutionId|BOY|BSpickupLocation|BW19700101    010000|BY4|", ::emptyHold, ::defaultHold, ::populatedHold),
    GoldenCase("HoldResponse", "16", "160N19700101    010000AA|AO|", "161Y19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AJtitleIdentifier|AOinstitutionId|BR123456789|BSpickupLocation|BW19700101    010000|", ::emptyHoldResponse, ::defaultHoldResponse, ::populatedHoldResponse),
    GoldenCase("ItemInformation", "17", "1719700101    010000AB|AO|", "1719700101    010000ABitemIdentifier|ACterminalPassword|AOinstitutionId|", ::emptyItemInformation, ::defaultItemInformation, ::populatedItemInformation),
    GoldenCase("ItemInformationResponse", "18", "1801000119700101    010000AB|AJ|CF00000|", "1813030919700101    010000ABitemIdentifier|AFscreenMessage|AGprintLine|AHdueDate|AJtitleIdentifier|APcurrentLocation|AQpermanentLocation|BGowner|BHGBP|BVfeeAmount|CF12345|CHitemProperties|CJ19700101    010000|CK010|CM19700101    010000|", ::emptyItemInformationResponse, ::defaultItemInformationResponse, ::populatedItemInformationResponse),
    GoldenCase("ItemStatusUpdate", "19", "1919700101    010000AB|AO|CH|", "1919700101    010000ABitemIdentifier|ACterminalPassword|AOinstitutionId|CHitemProperties|", ::emptyItemStatusUpdate, ::defaultItemStatusUpdate, ::populatedItemStatusUpdate),
    GoldenCase("ItemStatusUpdateResponse", "20", "20019700101    010000AB|", "20119700101    010000ABitemIdentifier|AFscreenMessage|AGprintLine|AJtitleIdentifier|CHitemProperties|", ::emptyItemStatusUpdateResponse, ::defaultItemStatusUpdateResponse, ::populatedItemStatusUpdateResponse),
    GoldenCase("Login", "93", "93  CN|CO|", "93UPCNloginUserId|COloginPassword|CPlocationCode|", ::emptyLogin, ::defaultLogin, ::populatedLogin),
    GoldenCase("LoginResponse", "94", "940", "941", ::emptyLoginResponse, ::defaultLoginResponse, ::populatedLoginResponse),
    GoldenCase("PatronEnable", "25", "2519700101    010000AA|AO|", "2519700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|", ::emptyPatronEnable, ::defaultPatronEnable, ::populatedPatronEnable),
    GoldenCase("PatronEnableResponse", "26", "26              00019700101    010000AA|AE|AO|", "26YYYYYYYYYYYYYY02719700101    010000AApatronIdentifier|AEpersonalName|AFscreenMessage|AGprintLine|AOinstitutionId|BLY|CQY|", ::emptyPatronEnableResponse, ::defaultPatronEnableResponse, ::populatedPatronEnableResponse),
    GoldenCase("PatronInformation", "63", "6300019700101    010000          AA|AO|", "6302719700101    010000     Y    AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BP123456789|BQ123456789|", ::emptyPatronInformation, ::defaultPatronInformation, ::populatedPatronInformation),
    GoldenCase("PatronInformationResponse", "64", "64              00019700101    010000                        AA|AE|AO|", "64YYYYYYYYYYYYYY02719700101    010000123412341234123412341234AApatronIdentifier|AEpersonalName|AFscreenMessage|AGprintLine|AOinstitutionId|ASholdItems1|ASholdItems2|AToverdueItems1|AToverdueItems2|AUchargedItems1|AUchargedItems2|AVfineItems1|AVfineItems2|BDhomeAddress|BEemailAddress|BFhomePhoneNumber|BHGBP|BLY|BUrecallItems1|BUrecallItems2|BVfeeAmount|BZ1234|CA1234|CB1234|CCfeeLimit|CDunavailableHoldItems1|CDunavailableHoldItems2|CQY|", ::emptyPatronInformationResponse, ::defaultPatronInformationResponse, ::populatedPatronInformationResponse),
    GoldenCase("PatronStatusRequest", "23", "2300019700101    010000AA|AC|AD|AO|", "2302719700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|", ::emptyPatronStatusRequest, ::defaultPatronStatusRequest, ::populatedPatronStatusRequest),
    GoldenCase("PatronStatusResponse", "24", "24              00019700101    010000AA|AE|AO|", "24YYYYYYYYYYYYYY02719700101    010000AApatronIdentifier|AEpersonalName|AFscreenMessage|AGprintLine|AOinstitutionId|BHGBP|BLY|BVfeeAmount|CQY|", ::emptyPatronStatusResponse, ::defaultPatronStatusResponse, ::populatedPatronStatusResponse),
    GoldenCase("Renew", "29", "29NN19700101    010000                  AA|AO|", "29YY19700101    01000019700101    010000AApatronIdentifier|ABitemIdentifier|ACterminalPassword|ADpatronPassword|AJtitleIdentifier|AOinstitutionId|BOY|CHitemProperties|", ::emptyRenew, ::defaultRenew, ::populatedRenew),
    GoldenCase("RenewAll", "65", "6519700101    010000AA|AO|", "6519700101    010000AApatronIdentifier|ACterminalPassword|ADpatronPassword|AOinstitutionId|BOY|", ::emptyRenewAll, ::defaultRenewAll, ::populatedRenewAll),
    GoldenCase("RenewAllResponse", "66", "6600000000019700101    010000AO|", "6611234123419700101    010000AFscreenMessage|AGprintLine|AOinstitutionId|", ::emptyRenewAllResponse, ::defaultRenewAllResponse, ::populatedRenewAllResponse),
    GoldenCase("RenewResponse", "30", "300NUN19700101    010000AA|AB|AH|AJ|AO|", "301YYY19700101    010000AApatronIdentifier|ABitemIdentifier|AFscreenMessage|AGprintLine|AHdueDate|AJtitleIdentifier|AOinstitutionId|BHGBP|BKtransactionId|BT09|BVfeeAmount|CHitemProperties|CIY|CK010|", ::emptyRenewResponse, ::defaultRenewResponse, ::populatedRenewResponse),
    GoldenCase("SCResend", "96", "96AZFEF6", "96AZFEF6", ::emptySCResend, ::defaultSCResend, ::populatedSCResend),
    GoldenCase("SCStatus", "99", "9900002.00", "9921231.00", ::emptySCStatus, ::defaultSCStatus, ::populatedSCStatus),
)
