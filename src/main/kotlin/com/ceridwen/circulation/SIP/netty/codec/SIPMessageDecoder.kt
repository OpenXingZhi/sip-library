package com.ceridwen.circulation.SIP.netty.codec

import com.ceridwen.circulation.SIP.messages.Message
import io.netty.channel.ChannelHandler.Sharable
import io.netty.channel.ChannelHandlerContext
import io.netty.handler.codec.MessageToMessageDecoder

@Sharable
class SIPMessageDecoder : MessageToMessageDecoder<String> {
    private var strictChecksumChecking = false

    constructor()

    constructor(strictChecksumChecking: Boolean) {
        this.strictChecksumChecking = strictChecksumChecking
    }

    @Throws(Exception::class)
    override fun decode(ctx: ChannelHandlerContext, msg: String, out: MutableList<Any>) {
        out.add(Message.decode(msg, null, strictChecksumChecking))
    }
}
