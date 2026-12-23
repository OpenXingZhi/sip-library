package com.ceridwen.circulation.SIP.codec

import com.ceridwen.circulation.SIP.messages.Message

internal interface CodecRegistration {
    val command: String
    val messageClass: Class<out Message>
    fun newMessage(): Message
    fun encodeBody(message: Message, autoPop: Boolean, specificationOrder: Boolean): String
    fun decodeBody(message: Message, frame: String, autoPop: Boolean)
}
