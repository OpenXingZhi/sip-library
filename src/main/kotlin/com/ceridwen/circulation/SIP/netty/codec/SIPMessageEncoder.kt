package com.ceridwen.circulation.SIP.netty.codec

import com.ceridwen.circulation.SIP.messages.Message
import io.netty.channel.ChannelHandler.Sharable
import io.netty.channel.ChannelHandlerContext
import io.netty.handler.codec.MessageToMessageEncoder

@Sharable
class SIPMessageEncoder : MessageToMessageEncoder<Message>() {
    @Throws(Exception::class)
    override fun encode(ctx: ChannelHandlerContext, msg: Message, out: MutableList<Any>) {
        out.add(msg.encode() + System.getProperty(PROP_REQUEST_SUFFIX, "\r"))
    }

    companion object {
        const val PROP_REQUEST_SUFFIX = "com.ceridwen.circulation.SIP.netty.codec.RequestSuffix"
    }
}
