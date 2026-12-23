package com.ceridwen.circulation.SIP.transport

import java.io.File
import java.io.FileInputStream
import java.net.Socket
import java.nio.file.Files
import java.security.KeyFactory
import java.security.KeyStore
import java.security.SecureRandom
import java.security.cert.Certificate
import java.security.cert.CertificateFactory
import java.security.spec.PKCS8EncodedKeySpec
import java.util.Base64
import javax.net.ssl.KeyManagerFactory
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLParameters
import javax.net.ssl.SSLSocket
import javax.net.ssl.TrustManagerFactory

open class SSLSocketConnection : SocketConnection() {
    private var clientCertificate: File? = null
    private var clientPrivateKey: File? = null
    private var clientPrivateKeyPassword: String? = null
    private var serverCertificateCA: File? = null

    fun getServerCertificateCA(): File? = serverCertificateCA

    fun setServerCertificateCA(serverCertificateCA: File?) {
        this.serverCertificateCA = serverCertificateCA
    }

    fun getClientCertificate(): File? = clientCertificate

    fun setClientCertificate(clientCertificate: File?) {
        this.clientCertificate = clientCertificate
    }

    fun getClientPrivateKey(): File? = clientPrivateKey

    fun setClientPrivateKey(clientPrivateKey: File?) {
        this.clientPrivateKey = clientPrivateKey
    }

    fun getClientPrivateKeyPassword(): String? = clientPrivateKeyPassword

    fun setClientPrivateKeyPassword(clientPrivateKeyPassword: String?) {
        this.clientPrivateKeyPassword = clientPrivateKeyPassword
    }

    private fun setParameters(socket: Socket): Socket {
        if ("true" == System.getProperty(PROP_DISABLESSLHOSTCHECK, "false")) {
            val sslParams = SSLParameters()
            sslParams.endpointIdentificationAlgorithm = "HTTPS"
            (socket as SSLSocket).sslParameters = sslParams
        }
        return socket
    }

    @Throws(Exception::class)
    override fun getSocket(): Socket {
        var keyManagerFactory: KeyManagerFactory? = KeyManagerFactory.getInstance("SunX509")
        val trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
        val keyStore = KeyStore.getInstance("PKCS12")
        val trustStore = KeyStore.getInstance("PKCS12")
        val certificates = CertificateFactory.getInstance("X.509")
        val keys = KeyFactory.getInstance("RSA")
        val privateKey = clientPrivateKey
        val certificate = clientCertificate
        if (privateKey != null && certificate != null) {
            keyStore.load(null)
            var data = String(Files.readAllBytes(privateKey.toPath()))
            val marker = "-----"
            data = data.replace(marker + "BEGIN PRIVATE KEY" + marker, "")
            data = data.replace(marker + "END PRIVATE KEY" + marker, "")
            data = data.replace("\\s".toRegex(), "")
            val decoded = Base64.getDecoder().decode(data)
            val chain = certificates.generateCertificates(FileInputStream(certificate)).toTypedArray()
            if (clientPrivateKeyPassword == null) {
                keyStore.setKeyEntry("client", keys.generatePrivate(PKCS8EncodedKeySpec(decoded)), null, chain)
                keyManagerFactory!!.init(keyStore, null)
            } else {
                val password = clientPrivateKeyPassword!!.toCharArray()
                keyStore.setKeyEntry("client", keys.generatePrivate(PKCS8EncodedKeySpec(decoded)), password, chain)
                keyManagerFactory!!.init(keyStore, password)
            }
        } else {
            keyManagerFactory = null
        }
        val authority = serverCertificateCA
        if (authority != null) {
            trustStore.load(null)
            trustStore.setCertificateEntry("ca", certificates.generateCertificate(FileInputStream(authority)))
            trustManagerFactory.init(trustStore)
        } else if (keyManagerFactory == null) {
            return setParameters(SSLContext.getDefault().socketFactory.createSocket())
        } else {
            trustManagerFactory.init(null as KeyStore?)
        }
        val context = SSLContext.getInstance("TLS")
        context.init(
            keyManagerFactory?.keyManagers,
            trustManagerFactory.trustManagers,
            SecureRandom(),
        )
        return setParameters(context.socketFactory.createSocket())
    }

    companion object {
        const val PROP_DISABLESSLHOSTCHECK: String = "com.ceridwen.circulation.SIP.disableSSLHostCheck"
    }
}
