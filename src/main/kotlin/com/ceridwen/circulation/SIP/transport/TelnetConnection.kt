package com.ceridwen.circulation.SIP.transport

import com.ceridwen.circulation.SIP.exceptions.ConnectionFailure
import com.ceridwen.circulation.SIP.exceptions.RetriesExceeded
import com.ceridwen.circulation.SIP.logging.SipLogging
import com.ceridwen.circulation.SIP.messages.Message
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import javax.net.SocketFactory
import org.apache.commons.net.telnet.TelnetClient

open class TelnetConnection : Connection() {
    private var username: String? = null
    private var password: String? = null
    private var loggedOnText: String? = null
    private val client = TelnetClient()
    private var input: BufferedReader? = null
    private var output: BufferedWriter? = null

    fun setUsername(username: String?) {
        this.username = username
    }

    fun getUsername(): String? = username

    fun setPassword(password: String?) {
        this.password = password
    }

    fun getPassword(): String? = password

    fun setLoggedOnText(loggedOnText: String?) {
        this.loggedOnText = loggedOnText
    }

    fun getLoggedOnText(): String? = loggedOnText

    override fun isConnected(): Boolean = client.isConnected

    @Throws(Exception::class)
    override fun connect(retryAttempts: Int) {
        try {
            client.disconnect()
        } catch (_: Exception) {
        }
        SipLogging.debug(TAG, "Attempting connection: $retryAttempts")
        try {
            client.setSocketFactory(TimeoutSocketFactory(getConnectionTimeout()))
            client.defaultTimeout = getIdleTimeout()
            client.connect(getHost(), getPort())
            client.soTimeout = getIdleTimeout()
            output = BufferedWriter(OutputStreamWriter(client.outputStream, Message.getCharsetEncoding()))
            input = BufferedReader(InputStreamReader(client.inputStream, Message.getCharsetEncoding()))
        } catch (e: Exception) {
            if (retryAttempts > 0) {
                sleepBeforeRetry()
                connect(retryAttempts - 1)
            } else {
                throw RetriesExceeded(e)
            }
        }
        try {
            login(getUsername(), getPassword())
            waitfor(getLoggedOnText()!!)
        } catch (e: Exception) {
            disconnect()
            if (retryAttempts > 0) {
                sleepBeforeRetry()
                connect(retryAttempts - 1)
            } else {
                throw RetriesExceeded(e)
            }
        }
    }

    @Throws(ConnectionFailure::class)
    private fun login(user: String?, pass: String?) {
        waitfor("login:")
        send(user!!)
        waitfor("Password:")
        send(pass!!)
    }

    private fun sleepBeforeRetry() {
        try {
            Thread.sleep(getRetryWait().toLong())
        } catch (ex: Exception) {
            SipLogging.debug(TAG, "Thread sleep error", ex)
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
                message.append(String(buffer, 0, len))
            } while (message.toString().lastIndexOf(match) < 0 && System.currentTimeMillis() < giveup)
        } catch (ex: Exception) {
            throw ConnectionFailure(ex)
        }
        val text = message.toString()
        val cutoff = text.lastIndexOf(match)
        return text.substring(0, cutoff)
    }

    @Synchronized
    override fun disconnect() {
        try {
            client.disconnect()
        } catch (_: Exception) {
        }
    }

    companion object {
        private const val TAG = "TelnetConnection"
    }
}

private class TimeoutSocketFactory(private val timeoutMillis: Int) : SocketFactory() {
    private fun connectWithTimeout(address: InetSocketAddress, localAddress: InetSocketAddress? = null): Socket =
        Socket().apply {
            if (localAddress != null) {
                bind(localAddress)
            }
            connect(address, timeoutMillis)
        }

    override fun createSocket(host: String, port: Int): Socket =
        connectWithTimeout(InetSocketAddress(host, port))

    override fun createSocket(host: String, port: Int, localHost: InetAddress, localPort: Int): Socket =
        connectWithTimeout(InetSocketAddress(host, port), InetSocketAddress(localHost, localPort))

    override fun createSocket(host: InetAddress, port: Int): Socket =
        connectWithTimeout(InetSocketAddress(host, port))

    override fun createSocket(address: InetAddress, port: Int, localAddress: InetAddress, localPort: Int): Socket =
        connectWithTimeout(InetSocketAddress(address, port), InetSocketAddress(localAddress, localPort))
}
