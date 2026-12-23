package com.ceridwen.circulation.SIP.transport

import com.ceridwen.circulation.SIP.exceptions.ConnectionFailure
import com.ceridwen.circulation.SIP.exceptions.RetriesExceeded
import com.ceridwen.circulation.SIP.logging.SipLogging
import com.ceridwen.circulation.SIP.messages.Message
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.InetSocketAddress
import java.net.Socket

open class SocketConnection : Connection(), AutoCloseable {
    private var socket: Socket? = null
    private var input: BufferedReader? = null
    private var output: BufferedWriter? = null

    @Throws(Exception::class)
    protected open fun getSocket(): Socket = Socket()

    @Throws(Exception::class)
    override fun connect(retryAttempts: Int) {
        try {
            socket = getSocket()
            socket!!.connect(InetSocketAddress(getHost(), getPort()), getConnectionTimeout())
            socket!!.soTimeout = getIdleTimeout()
            output = BufferedWriter(OutputStreamWriter(socket!!.getOutputStream(), Message.getCharsetEncoding()))
            input = BufferedReader(InputStreamReader(socket!!.getInputStream(), Message.getCharsetEncoding()))
        } catch (ex: Exception) {
            if (retryAttempts > 0) {
                try {
                    Thread.sleep(getRetryWait().toLong())
                } catch (ex1: Exception) {
                    SipLogging.debug(TAG, "Thread sleep error", ex1)
                }
                connect(retryAttempts - 1)
            } else {
                throw RetriesExceeded(ex)
            }
        }
    }

    override fun isConnected(): Boolean = socket!!.isConnected

    override fun disconnect() {
        try {
            socket!!.close()
        } catch (_: Exception) {
        }
    }

    @Throws(ConnectionFailure::class)
    override fun internalSend(msg: String) {
        try {
            output!!.write(msg)
            output!!.write(System.getProperty(PROP_REQUEST_SUFFIX, "\r"))
            output!!.flush()
        } catch (ex: Exception) {
            throw ConnectionFailure(ex)
        }
    }

    @Throws(ConnectionFailure::class)
    override fun internalWaitfor(match: String): String {
        val message = StringBuilder()
        val buffer = CharArray(2048)
        val giveup = System.currentTimeMillis() + getIdleTimeout()
        try {
            do {
                val len = input!!.read(buffer)
                if (len < 0) {
                    break
                }
                message.append(String(buffer, 0, len))
            } while (message.lastIndexOf(match) < 0 && System.currentTimeMillis() < giveup)
        } catch (ex: Exception) {
            throw ConnectionFailure(ex)
        }
        val text = message.toString()
        val cutoff = text.lastIndexOf(match)
        if (cutoff < 0) {
            throw ConnectionFailure(java.io.EOFException("Response terminator not received"))
        }
        return text.substring(0, cutoff)
    }

    @Throws(Exception::class)
    override fun close() {
        socket!!.close()
        input!!.close()
        output!!.close()
    }

    companion object {
        private const val TAG = "SocketConnection"
    }
}
