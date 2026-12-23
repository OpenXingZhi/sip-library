package com.ceridwen.circulation.SIP.server

import com.ceridwen.circulation.SIP.logging.SipLogging
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.IOException
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException

@Deprecated("")
class SocketDaemon(ipAddress: String, port: Int, handler: MessageHandler) : Thread() {
    private val ipaddress: String = ipAddress
    private val port: Int = port
    private val broker = MessageBroker(handler)
    private var running = false
    private var listener: ServerSocket? = null

    fun setStrictChecksumChecking(flag: Boolean) {
        broker.setStrictChecksumChecking(flag)
    }

    fun getStrictChecksumChecking(): Boolean = broker.getStrictChecksumChecking()

    override fun run() {
        try {
            running = true
            listener = ServerSocket(port, 0, InetAddress.getByName(ipaddress))
            SipLogging.info(TAG, "Server daemon listening on port $port")
            while (running) {
                try {
                    val server = listener!!.accept()
                    val thread = ConnectionThread(server, broker)
                    thread.start()
                } catch (ex: SocketException) {
                    // listener closed
                }
            }
            SipLogging.info(TAG, "Server daemon shut down complete")
        } catch (ioe: IOException) {
            SipLogging.error(TAG, "IOException on socket listen", ioe)
        }
    }

    fun shutdown() {
        SipLogging.info(TAG, "Server daemon shutting down")
        running = false
        try {
            listener!!.close()
        } catch (e: IOException) {
        }
    }

    companion object {
        private const val TAG = "SocketDaemon"
    }
}

internal class ConnectionThread(private val server: Socket, private val broker: MessageBroker) : Thread() {
    protected fun getCharset(): String = System.getProperty(PROP_CHARSET, PROP_DEFAULT_CHARSET)

    override fun run() {
        try {
            SipLogging.info(TAG, "New connection from ${server.inetAddress}")
            val inputReader = BufferedReader(InputStreamReader(server.getInputStream(), getCharset()))
            val out = BufferedWriter(OutputStreamWriter(server.getOutputStream(), getCharset()))
            var input: String? = inputReader.readLine()
            do {
                val processed = broker.process(input)
                val resp = (processed ?: "null") + "\r"
                out.write(resp)
                out.flush()
                input = inputReader.readLine()
            } while (input != null)
            server.close()
        } catch (ioe: IOException) {
            SipLogging.info(TAG, "IOException on socket listen: ", ioe)
        }
    }

    companion object {
        private const val PROP_CHARSET = "com.ceridwen.circulation.SIP.charset"
        private const val PROP_DEFAULT_CHARSET = "Cp850"
        private const val TAG = "ConnectionThread"
    }
}
