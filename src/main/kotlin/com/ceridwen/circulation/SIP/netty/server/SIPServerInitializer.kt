package com.ceridwen.circulation.SIP.netty.server

import com.ceridwen.circulation.SIP.netty.codec.SIPMessageDecoder
import com.ceridwen.circulation.SIP.netty.codec.SIPMessageEncoder
import com.ceridwen.circulation.SIP.netty.server.channel.SIPChannelHandler
import com.ceridwen.circulation.SIP.netty.server.driver.DriverFactory
import io.netty.buffer.ByteBuf
import io.netty.buffer.Unpooled
import io.netty.channel.ChannelInitializer
import io.netty.channel.ChannelPipeline
import io.netty.channel.socket.SocketChannel
import io.netty.handler.codec.DelimiterBasedFrameDecoder
import io.netty.handler.codec.string.StringDecoder
import io.netty.handler.codec.string.StringEncoder
import io.netty.handler.logging.LogLevel
import io.netty.handler.logging.LoggingHandler
import io.netty.handler.ssl.SslContext

class SIPServerInitializer : ChannelInitializer<SocketChannel> {
    private val DECODER = StringDecoder()
    private val ENCODER = StringEncoder()
    private val SIPDECODER: SIPMessageDecoder
    private val SIPENCODER = SIPMessageEncoder()
    private val SERVER_HANDLER: SIPChannelHandler
    private val sslCtx: SslContext?

    private fun getDelimiters(): Array<ByteBuf> = arrayOf(
        Unpooled.wrappedBuffer(byteArrayOf('\r'.code.toByte(), '\n'.code.toByte())),
        Unpooled.wrappedBuffer(byteArrayOf('\r'.code.toByte())),
        Unpooled.wrappedBuffer(byteArrayOf('\n'.code.toByte())),
    )

    constructor(driverFactory: DriverFactory, strictChecksumChecking: Boolean, sslCtx: SslContext?) {
        this.sslCtx = sslCtx
        SIPDECODER = SIPMessageDecoder(strictChecksumChecking)
        SERVER_HANDLER = SIPChannelHandler(driverFactory)
    }

    constructor(driverFactory: DriverFactory, strictChecksumChecking: Boolean) {
        sslCtx = null
        SIPDECODER = SIPMessageDecoder(strictChecksumChecking)
        SERVER_HANDLER = SIPChannelHandler(driverFactory)
    }

    @Throws(Exception::class)
    override fun initChannel(ch: SocketChannel) {
        val pipeline: ChannelPipeline = ch.pipeline()
        if (sslCtx != null) {
            pipeline.addLast(sslCtx.newHandler(ch.alloc()))
        }
        pipeline.addLast(LoggingHandler(LogLevel.DEBUG))
        pipeline.addLast(DelimiterBasedFrameDecoder(8192, *getDelimiters()))
        pipeline.addLast(DECODER)
        pipeline.addLast(ENCODER)
        pipeline.addLast(SIPDECODER)
        pipeline.addLast(SIPENCODER)
        pipeline.addLast(SERVER_HANDLER)
    }
}
