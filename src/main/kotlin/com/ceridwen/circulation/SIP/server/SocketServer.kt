package com.ceridwen.circulation.SIP.server

@Deprecated("")
class SocketServer {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val thread = SocketDaemon("localhost", 12345, MessageHandlerDummyImpl())
            thread.start()
        }
    }
}
