package com.ceridwen.circulation.SIP.transport

internal data class SipConnectionOptions(
    var host: String? = null,
    var port: Int = 0,
    var connectionTimeout: Int = 0,
    var idleTimeout: Int = 0,
    var retryAttempts: Int = 0,
    var retryWait: Int = 0,
    var addSequenceAndChecksum: Boolean = true,
    var strictSequenceChecking: Boolean = false,
    var strictChecksumChecking: Boolean = false,
)
