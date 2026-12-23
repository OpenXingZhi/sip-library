package com.ceridwen.circulation.SIP.netty.server.channel

import com.ceridwen.circulation.SIP.exceptions.MessageNotUnderstood
import com.ceridwen.circulation.SIP.logging.SipLogging
import com.ceridwen.circulation.SIP.messages.ACSResend
import com.ceridwen.circulation.SIP.messages.Message
import com.ceridwen.circulation.SIP.messages.SCResend
import com.ceridwen.circulation.SIP.netty.server.driver.DriverFactory
import io.netty.channel.ChannelFuture
import io.netty.channel.ChannelHandler.Sharable
import io.netty.channel.ChannelHandlerContext
import io.netty.channel.SimpleChannelInboundHandler
import java.lang.reflect.InvocationTargetException

/** Handles a server-side channel. */
@Sharable
class SIPChannelHandler(private val driverFactory: DriverFactory) : SimpleChannelInboundHandler<Message>() {
    var response: Message? = null

    @Throws(Exception::class)
    override fun channelActive(ctx: ChannelHandlerContext) {
    }

    @Throws(
        IllegalArgumentException::class,
        IllegalAccessException::class,
        InvocationTargetException::class,
        MessageNotUnderstood::class,
        InstantiationException::class,
    )
    private fun process(request: Message): Message {
        val driver = driverFactory.getDriver()
        val handlerMethods = driver.javaClass.methods
        for (handlerMethod in handlerMethods) {
            val types = handlerMethod.parameterTypes
            if (types.size == 1) {
                if (request.javaClass == types[0]) {
                    return handlerMethod.invoke(driver, request) as Message
                }
            }
        }
        throw MessageNotUnderstood()
    }

    @Throws(Exception::class)
    override fun channelRead0(ctx: ChannelHandlerContext, request: Message) {
        if (request !is ACSResend) {
            response = process(request)
        } else if (response == null) {
            response = SCResend()
        }
        response!!.sequenceCharacter = request.sequenceCharacter
        val future: ChannelFuture = ctx.write(response)
    }

    override fun channelReadComplete(ctx: ChannelHandlerContext) {
        ctx.flush()
    }

    override fun exceptionCaught(ctx: ChannelHandlerContext, cause: Throwable) {
        if (cause is java.io.IOException) {
            SipLogging.debug(TAG, cause.message.orEmpty())
        } else {
            SipLogging.error(TAG, "Transient communications error", cause)
            try {
                ctx.write(SCResend().encode(null))
                ctx.flush()
            } catch (e1: Exception) {
                SipLogging.error(TAG, "Transient communications error", e1)
                ctx.close()
            }
        }
    }

    companion object {
        private const val TAG = "SIPChannelHandler"
    }
}
