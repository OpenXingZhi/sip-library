package com.ceridwen.circulation.SIP.codec

import com.ceridwen.circulation.SIP.generated.BuiltinSipCodecs
import com.ceridwen.circulation.SIP.messages.Message

object SipRegistries {
    private val byCommand: Map<String, CodecRegistration>
    private val byClass: Map<Class<out Message>, CodecRegistration>

    init {
        val commands = LinkedHashMap<String, CodecRegistration>(BuiltinSipCodecs.registrations.size)
        val classes = HashMap<Class<out Message>, CodecRegistration>(BuiltinSipCodecs.registrations.size)
        for (registration in BuiltinSipCodecs.registrations) {
            val previousCommand = commands.put(registration.command, registration)
            if (previousCommand != null) {
                throw IllegalStateException(
                    "Duplicate SIP command ${registration.command}: ${previousCommand.messageClass.name} and ${registration.messageClass.name}",
                )
            }
            val previousClass = classes.put(registration.messageClass, registration)
            if (previousClass != null) {
                throw IllegalStateException(
                    "Duplicate SIP class ${registration.messageClass.name}: ${previousClass.command} and ${registration.command}",
                )
            }
        }
        byCommand = commands
        byClass = classes
    }

    internal fun codecFor(type: Class<out Message>): CodecRegistration =
        byClass[type] ?: throw AssertionError("No generated SIP codec for ${type.name}")

    internal fun codecForCommand(command: String): CodecRegistration? = byCommand[command]

    fun commandFor(type: Class<out Message>): String? = byClass[type]?.command

    fun commands(): Map<String, String> =
        byCommand.mapValues { it.value.messageClass.name }
}
