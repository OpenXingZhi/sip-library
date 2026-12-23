package com.ceridwen.circulation.SIP.logging

import java.util.logging.Level
import java.util.logging.Logger

enum class SipLogLevel {
    DEBUG,
    INFO,
    WARN,
    ERROR,
}

fun interface SipLogger {
    fun log(level: SipLogLevel, tag: String, message: String, throwable: Throwable?)
}

object SipLogging {
    @Volatile
    var logger: SipLogger = SipLogger { level, tag, message, throwable ->
        val julLevel = when (level) {
            SipLogLevel.DEBUG -> Level.FINE
            SipLogLevel.INFO -> Level.INFO
            SipLogLevel.WARN -> Level.WARNING
            SipLogLevel.ERROR -> Level.SEVERE
        }
        val jul = Logger.getLogger(tag)
        if (throwable != null) {
            jul.log(julLevel, message, throwable)
        } else {
            jul.log(julLevel, message)
        }
    }

    internal fun debug(tag: String, message: String, throwable: Throwable? = null) =
        logger.log(SipLogLevel.DEBUG, tag, message, throwable)

    internal fun info(tag: String, message: String, throwable: Throwable? = null) =
        logger.log(SipLogLevel.INFO, tag, message, throwable)

    internal fun warn(tag: String, message: String, throwable: Throwable? = null) =
        logger.log(SipLogLevel.WARN, tag, message, throwable)

    internal fun error(tag: String, message: String, throwable: Throwable? = null) =
        logger.log(SipLogLevel.ERROR, tag, message, throwable)
}
