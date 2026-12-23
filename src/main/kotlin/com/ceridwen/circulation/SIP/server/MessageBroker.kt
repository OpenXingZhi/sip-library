package com.ceridwen.circulation.SIP.server

import com.ceridwen.circulation.SIP.exceptions.MessageNotUnderstood
import com.ceridwen.circulation.SIP.messages.ACSResend
import com.ceridwen.circulation.SIP.messages.Message
import com.ceridwen.circulation.SIP.messages.SCResend
import java.lang.reflect.InvocationTargetException
import org.apache.commons.logging.LogFactory

@Deprecated("")
class MessageBroker(private val handler: MessageHandler) {
    private var strictChecksumChecking = false
    private var lastResponse: String? = null

    fun setStrictChecksumChecking(flag: Boolean) {
        strictChecksumChecking = flag
    }

    fun getStrictChecksumChecking(): Boolean = strictChecksumChecking

    @Throws(
        IllegalArgumentException::class,
        IllegalAccessException::class,
        InvocationTargetException::class,
        MessageNotUnderstood::class,
    )
    fun process(request: Message): Message {
        val handlerMethods = MessageHandler::class.java.methods
        for (handlerMethod in handlerMethods) {
            val types = handlerMethod.parameterTypes
            if (types.size == 1) {
                if (request.javaClass == types[0]) {
                    return handlerMethod.invoke(handler, request) as Message
                }
            }
        }
        throw MessageNotUnderstood()
    }

    fun process(request: String?): String? {
        try {
            logger.debug("Processing message: $request")
            val pop = System.getProperty(Message.PROP_AUTOPOPULATE, Message.PROP_AUTOPOPULATE_BIDIRECTIONAL)
            val autoPop = pop.equals(Message.PROP_AUTOPOPULATE_DECODE, ignoreCase = true) ||
                pop.equals(Message.PROP_AUTOPOPULATE_DEFAULT, ignoreCase = true)
            val requestMessage = Message.decode(request, null, strictChecksumChecking, autoPop)
            if (requestMessage is ACSResend) {
                logger.info("Resending response")
            } else {
                val responseMessage = process(requestMessage)
                lastResponse = responseMessage.encode(requestMessage.sequenceCharacter)
            }
            logger.debug("Sending response: $lastResponse")
            return lastResponse
        } catch (e: Exception) {
            logger.warn("Error trying to process message: $request", e)
            try {
                return SCResend().encode(null)
            } catch (e1: Exception) {
                logger.error("Error creating SCResend message", e1)
                return "96AZFEF6"
            }
        }
    }

    companion object {
        private val logger = LogFactory.getLog(MessageBroker::class.java)
    }
}
