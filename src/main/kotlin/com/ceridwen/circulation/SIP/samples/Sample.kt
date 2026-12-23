package com.ceridwen.circulation.SIP.samples

import com.ceridwen.circulation.SIP.exceptions.ChecksumError
import com.ceridwen.circulation.SIP.exceptions.InvalidFieldLength
import com.ceridwen.circulation.SIP.exceptions.MandatoryFieldOmitted
import com.ceridwen.circulation.SIP.exceptions.MessageNotUnderstood
import com.ceridwen.circulation.SIP.exceptions.RetriesExceeded
import com.ceridwen.circulation.SIP.exceptions.SequenceError
import com.ceridwen.circulation.SIP.messages.ACSStatus
import com.ceridwen.circulation.SIP.messages.CheckOut
import com.ceridwen.circulation.SIP.messages.CheckOutResponse
import com.ceridwen.circulation.SIP.messages.Message
import com.ceridwen.circulation.SIP.messages.SCStatus
import com.ceridwen.circulation.SIP.netty.server.SIPDaemon
import com.ceridwen.circulation.SIP.samples.netty.DummyDriverFactory
import com.ceridwen.circulation.SIP.transport.SSLSocketConnection
import com.ceridwen.circulation.SIP.transport.SocketConnection
import com.ceridwen.circulation.SIP.types.enumerations.ProtocolVersion
import io.netty.handler.ssl.util.SelfSignedCertificate
import java.util.Date
import java.util.logging.Level
import java.util.logging.Logger

class Sample {
    companion object {
        private const val SSL = false
        private var ssc: SelfSignedCertificate? = null

        @JvmStatic
        fun main(args: Array<String>) {
            try {
                System.setProperty("com.ceridwen.circulation.SIP.charset", "ISO8859_1")
                val server: SIPDaemon = if (SSL) {
                    ssc = SelfSignedCertificate()
                    SIPDaemon("Sample", "localhost", 12345, ssc!!.certificate(), ssc!!.privateKey(), DummyDriverFactory(), true)
                } else {
                    SIPDaemon("Sample", "localhost", 12345, DummyDriverFactory(), true)
                }
                server.start()
                checkOut()
                server.stop()
            } catch (ex: Exception) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
            }
        }

        @JvmStatic
        fun checkOut() {
            val connection: SocketConnection = if (SSL) {
                SSLSocketConnection().also { it.setServerCertificateCA(ssc!!.certificate()) }
            } else {
                SocketConnection()
            }
            connection.setHost("localhost")
            connection.setPort(12345)
            connection.setConnectionTimeout(30000)
            connection.setIdleTimeout(30000)
            connection.setRetryAttempts(2)
            connection.setRetryWait(500)

            try {
                connection.connect()
            } catch (ex: Exception) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            }

            val scStatusRequest = SCStatus()
            scStatusRequest.protocolVersion = ProtocolVersion.VERSION_2_00

            val scStatusResponse: Message = try {
                connection.send(scStatusRequest)
            } catch (ex: RetriesExceeded) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: MessageNotUnderstood) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: ChecksumError) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: SequenceError) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: MandatoryFieldOmitted) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: InvalidFieldLength) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            }

            if (scStatusResponse !is ACSStatus) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, "Error - Status Request did not return valid response from server.")
                return
            }

            println(scStatusResponse)

            if (!scStatusResponse.supportedMessages!!.isCheckOut()) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, "Check out not supported")
                return
            }

            val checkOutRequest = CheckOut()
            checkOutRequest.patronIdentifier = "2000000"
            checkOutRequest.itemIdentifier = "300000000"
            checkOutRequest.SCRenewalPolicy = true
            checkOutRequest.transactionDate = Date()

            val checkOutResponse: Message = try {
                connection.send(checkOutRequest)
            } catch (ex: RetriesExceeded) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: MessageNotUnderstood) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: ChecksumError) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: SequenceError) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: MandatoryFieldOmitted) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            } catch (ex: InvalidFieldLength) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, null, ex)
                return
            }

            if (checkOutResponse !is CheckOutResponse) {
                Logger.getLogger(Sample::class.java.name).log(Level.SEVERE, "Error - CheckOut Request did not return valid response from server")
                return
            }
            println(checkOutResponse)
            connection.disconnect()
        }
    }
}
