package com.ceridwen.circulation.SIP.netty.server

import com.ceridwen.circulation.SIP.logging.SipLogging
import com.ceridwen.circulation.SIP.netty.server.driver.DriverFactory
import io.netty.bootstrap.ServerBootstrap
import io.netty.channel.ChannelFuture
import io.netty.channel.ChannelOption
import io.netty.channel.EventLoopGroup
import io.netty.channel.nio.NioEventLoopGroup
import io.netty.channel.socket.nio.NioServerSocketChannel
import io.netty.handler.logging.LogLevel
import io.netty.handler.logging.LoggingHandler
import io.netty.handler.ssl.SslContext
import io.netty.handler.ssl.SslContextBuilder
import io.netty.util.concurrent.GenericFutureListener
import io.netty.util.internal.StringUtil
import java.io.File

class SIPDaemon : GenericFutureListener<ChannelFuture> {
    private val name: String
    private val ip: String
    private val port: Int
    private val keyCertChainFile: File?
    private val keyFile: File?
    private val keyPassword: String?
    private val driverFactory: DriverFactory
    private val strictChecksumChecking: Boolean

    private var f: ChannelFuture? = null
    private var bossGroup: EventLoopGroup? = null
    private var workerGroup: EventLoopGroup? = null

    constructor(
        name: String,
        ip: String,
        port: Int,
        keyCertChainFile: File?,
        keyFile: File?,
        driverFactory: DriverFactory,
        strictChecksumChecking: Boolean,
    ) : this(name, ip, port, keyCertChainFile, keyFile, null, driverFactory, strictChecksumChecking)

    constructor(
        name: String,
        ip: String,
        port: Int,
        driverFactory: DriverFactory,
        strictChecksumChecking: Boolean,
    ) : this(name, ip, port, null, null, null, driverFactory, strictChecksumChecking)

    constructor(
        name: String,
        ip: String,
        port: Int,
        keyCertChainFile: File?,
        keyFile: File?,
        keyPassword: String?,
        driverFactory: DriverFactory,
        strictChecksumChecking: Boolean,
    ) {
        this.name = name
        this.ip = ip
        this.port = port
        this.keyCertChainFile = keyCertChainFile
        this.keyFile = keyFile
        this.keyPassword = keyPassword
        this.driverFactory = driverFactory
        this.strictChecksumChecking = strictChecksumChecking
    }

    fun getName(): String = name

    fun getIp(): String = ip

    fun getPort(): Int = port

    fun isStrictChecksumChecking(): Boolean = strictChecksumChecking

    @Throws(Exception::class)
    fun start() {
        SipLogging.info(TAG, "Server $name on $ip $port starting...")
        val sslCtx: SslContext? = if (keyCertChainFile == null || keyFile == null) {
            null
        } else if (StringUtil.isNullOrEmpty(keyPassword)) {
            SslContextBuilder.forServer(keyCertChainFile, keyFile).build()
        } else {
            SslContextBuilder.forServer(keyCertChainFile, keyFile, keyPassword).build()
        }

        bossGroup = NioEventLoopGroup(1)
        workerGroup = NioEventLoopGroup()

        try {
            val b = ServerBootstrap()
            b.group(bossGroup, workerGroup)
                .channel(NioServerSocketChannel::class.java)
                .handler(LoggingHandler(LogLevel.INFO))
                .childHandler(SIPServerInitializer(driverFactory, strictChecksumChecking, sslCtx))
                .option(ChannelOption.SO_BACKLOG, 128)
                .childOption(ChannelOption.SO_KEEPALIVE, true)

            f = b.bind(ip, port).sync()
            f!!.channel().closeFuture().addListener(this)
            SipLogging.info(TAG, "Server $name on $ip $port startup complete.")
        } catch (ex: Exception) {
            workerGroup!!.shutdownGracefully()
            bossGroup!!.shutdownGracefully()
        }
    }

    fun stop() {
        SipLogging.info(TAG, "Server $name on $ip $port shutting down...")
        if (f != null) {
            f!!.channel().close()
        }
        workerGroup!!.shutdownGracefully()
        bossGroup!!.shutdownGracefully()
        SipLogging.info(TAG, "Server $name on $ip $port shutdown complete.")
    }

    @Throws(Exception::class)
    override fun operationComplete(arg0: ChannelFuture) {
        SipLogging.info(TAG, "Server $name on $ip $port shutting down...")
        workerGroup!!.shutdownGracefully()
        bossGroup!!.shutdownGracefully()
        SipLogging.info(TAG, "Server $name on $ip $port shutdown complete.")
    }

    companion object {
        private const val TAG = "SIPDaemon"
    }
}
