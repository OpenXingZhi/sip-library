package com.ceridwen.circulation.SIP.transport

import com.ceridwen.circulation.SIP.exceptions.ChecksumError
import com.ceridwen.circulation.SIP.exceptions.ConnectionFailure
import com.ceridwen.circulation.SIP.exceptions.InvalidFieldLength
import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
import com.ceridwen.circulation.SIP.exceptions.MessageNotUnderstood
import com.ceridwen.circulation.SIP.exceptions.RetriesExceeded
import com.ceridwen.circulation.SIP.exceptions.SequenceError
import com.ceridwen.circulation.SIP.messages.Message
import com.ceridwen.circulation.SIP.messages.SCResend
import java.util.Timer
import java.util.TimerTask
import org.apache.commons.lang3.StringUtils
import org.apache.commons.logging.LogFactory

abstract class Connection {
    private val options = SipConnectionOptions()
    private var sequence: Char = '9'

    fun setAddSequenceAndChecksum(flag: Boolean) {
        options.addSequenceAndChecksum = flag
    }

    fun getAddSequenceAndChecksum(): Boolean = options.addSequenceAndChecksum

    fun setStrictChecksumChecking(flag: Boolean) {
        options.strictChecksumChecking = flag
    }

    fun getStrictChecksumChecking(): Boolean = options.strictChecksumChecking

    fun setStrictSequenceChecking(flag: Boolean) {
        options.strictSequenceChecking = flag
    }

    fun getStrictSequenceChecking(): Boolean = options.strictSequenceChecking

    fun setHost(host: String?) {
        options.host = host
    }

    fun getHost(): String? = options.host

    fun setPort(port: Int) {
        options.port = port
    }

    fun getPort(): Int = options.port

    fun setConnectionTimeout(connectionTimeout: Int) {
        options.connectionTimeout = connectionTimeout
    }

    fun getConnectionTimeout(): Int = options.connectionTimeout

    fun setIdleTimeout(idleTimeout: Int) {
        options.idleTimeout = idleTimeout
    }

    fun getIdleTimeout(): Int = options.idleTimeout

    fun setRetryAttempts(retryAttempts: Int) {
        options.retryAttempts = retryAttempts
    }

    fun getRetryAttempts(): Int = options.retryAttempts

    fun setRetryWait(retryWait: Int) {
        options.retryWait = retryWait
    }

    fun getRetryWait(): Int = options.retryWait

    private fun getNextSequence(): Char {
        sequence++
        if (sequence > '9') {
            sequence = '0'
        }
        return sequence
    }

    protected fun strim(input: String): String {
        var ret = input
        while (ret[0].code == 0 && StringUtils.isNotEmpty(ret)) {
            ret = ret.substring(1)
        }
        return ret
    }

    @Synchronized
    @Throws(Exception::class)
    open fun connect() {
        connect(getRetryAttempts())
    }

    @Throws(Exception::class)
    protected abstract fun connect(retryAttempts: Int)

    abstract fun isConnected(): Boolean

    abstract fun disconnect()

    @Throws(ConnectionFailure::class)
    protected abstract fun internalSend(msg: String)

    @Throws(ConnectionFailure::class)
    protected abstract fun internalWaitfor(match: String): String

    @Throws(ConnectionFailure::class)
    fun send(msg: String) {
        var timer: Timer? = null
        val timeout = getIdleTimeout().toLong()
        if (timeout > 0) {
            timer = Timer()
            timer.schedule(KillConnectionTask(this), timeout)
        }
        try {
            internalSend(msg)
        } catch (ex: ConnectionFailure) {
            timer?.cancel()
            throw ex
        }
        timer?.cancel()
    }

    @Throws(ConnectionFailure::class)
    fun waitfor(match: String): String {
        var timer: Timer? = null
        val timeout = getIdleTimeout().toLong() + 250
        if (timeout > 0) {
            timer = Timer()
            timer.schedule(KillConnectionTask(this), timeout)
        }
        val ret = try {
            internalWaitfor(match)
        } catch (ex: ConnectionFailure) {
            timer?.cancel()
            throw ex
        }
        timer?.cancel()
        return ret
    }

    @Synchronized
    @Throws(
        RetriesExceeded::class,
        ChecksumError::class,
        SequenceError::class,
        MessageNotUnderstood::class,
        MandatoryFieldOmitted::class,
        InvalidFieldLength::class,
    )
    open fun send(msg: Message?): Message {
        if (msg == null) {
            throw MessageNotUnderstood()
        }
        try {
            var retry: Boolean
            var retries = 0
            var responseMessage: Message? = null
            do {
                retry = false
                try {
                    val request = if (getAddSequenceAndChecksum()) {
                        msg.encode(getNextSequence())
                    } else {
                        msg.encode(null as Char?)
                    }
                    log.debug(">>> $request")
                    send(request)
                    var response = waitfor(System.getProperty(PROP_RESPONSE_SUFFIX, "\r"))
                    response = strim(response)
                    log.debug("<<< $response")
                    responseMessage = if (getStrictSequenceChecking()) {
                        Message.decode(response, sequence, getStrictChecksumChecking())
                    } else {
                        Message.decode(response, null, getStrictChecksumChecking())
                    }
                    if (responseMessage is SCResend) {
                        throw MessageNotUnderstood()
                    }
                } catch (ex: ConnectionFailure) {
                    retry = retryAfter(ex, ++retries)
                } catch (ex: MessageNotUnderstood) {
                    retry = retryAfter(ex, ++retries)
                }
            } while (retry)
            return responseMessage ?: throw MessageNotUnderstood()
        } catch (e: RetriesExceeded) {
            throw e
        }
    }

    private fun retryAfter(ex: Exception, retries: Int): Boolean {
        try {
            Thread.sleep(getRetryWait().toLong())
        } catch (ex1: Exception) {
            log.debug("Thread sleep error", ex1)
        }
        if (retries > getRetryAttempts()) {
            if (ex is MessageNotUnderstood) {
                throw ex
            }
            throw RetriesExceeded(ex)
        }
        return true
    }

    companion object {
        private val log = LogFactory.getLog(Connection::class.java)
        const val PROP_REQUEST_SUFFIX: String = "com.ceridwen.circulation.SIP.transport.RequestSuffix"
        const val PROP_RESPONSE_SUFFIX: String = "com.ceridwen.circulation.SIP.transport.ResponseSuffix"
    }
}

internal class KillConnectionTask(private val connection: Connection) : TimerTask() {
    override fun run() {
        try {
            log.error("Attempting to force close timed out connection")
            connection.disconnect()
        } catch (ex: Exception) {
            log.error("Force closed timed out connection failed", ex)
        }
    }

    companion object {
        private val log = LogFactory.getLog(TimerTask::class.java)
    }
}
