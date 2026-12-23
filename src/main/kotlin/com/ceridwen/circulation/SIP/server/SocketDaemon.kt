package com.ceridwen.circulation.SIP.server

import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.IOException
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import org.apache.commons.logging.LogFactory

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
            logger.info("Server daemon listening on port $port")
            while (running) {
                try {
                    val server = listener!!.accept()
                    val thread = ConnectionThread(server, broker)
                    thread.start()
                } catch (ex: SocketException) {
                    // listener closed
                }
            }
            logger.info("Server daemon shut down complete")
        } catch (ioe: IOException) {
            logger.fatal("IOException on socket listen", ioe)
        }
    }

    fun shutdown() {
        logger.info("Server daemon shutting down")
        running = false
        try {
            listener!!.close()
        } catch (e: IOException) {
        }
    }

    companion object {
        private val logger = LogFactory.getLog(SocketDaemon::class.java)
    }
}

internal class ConnectionThread(private val server: Socket, private val broker: MessageBroker) : Thread() {
    protected fun getCharset(): String = System.getProperty(PROP_CHARSET, PROP_DEFAULT_CHARSET)

    override fun run() {
        try {
            logger.info("New connection from ${server.inetAddress}")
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
            logger.info("IOException on socket listen: ", ioe)
        }
    }

    companion object {
        private const val PROP_CHARSET = "com.ceridwen.circulation.SIP.charset"
        private const val PROP_DEFAULT_CHARSET = "Cp850"
        private val logger = LogFactory.getLog(ConnectionThread::class.java)
    }
}
