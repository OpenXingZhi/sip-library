package com.ceridwen.circulation.SIP.codec

import com.ceridwen.circulation.SIP.annotations.CodecRegistration
import com.ceridwen.circulation.SIP.annotations.CodecRegistrationProvider
import java.util.ServiceLoader

object SipRegistries {
    private val byCommand = LinkedHashMap<String, CodecRegistration>()
    private val byClass = HashMap<Class<*>, CodecRegistration>()
    private val contributedCommands = HashSet<String>()

    init {
        val loader = ServiceLoader.load(
            CodecRegistrationProvider::class.java,
            SipRegistries::class.java.classLoader,
        )
        val providers = loader.toList()
        val (builtin, external) = providers.partition { provider ->
            provider.registrations().all { it.messageClassName.startsWith(BUILTIN_PACKAGE) }
        }
        builtin.forEach { install(it, externalOverride = false) }
        external.forEach { install(it, externalOverride = true) }
    }

    fun codecFor(type: Class<*>): CodecRegistration =
        byClass[type] ?: throw AssertionError("No generated SIP codec for ${type.name}")

    fun codecForCommand(command: String): CodecRegistration? = byCommand[command]

    fun commandFor(type: Class<*>): String? = byClass[type]?.command

    fun commands(): Map<String, String> =
        byCommand.mapValues { it.value.messageClassName }

    fun registerContribution(registration: CodecRegistration) {
        val previous = byCommand[registration.command]
        if (previous != null && previous.messageClassName != registration.messageClassName &&
            contributedCommands.contains(registration.command)
        ) {
            throw IllegalStateException(
                "Duplicate SIP command ${registration.command}: ${previous.messageClassName} and ${registration.messageClassName}",
            )
        }
        if (previous != null && previous.messageClassName != registration.messageClassName &&
            !previous.messageClassName.startsWith(BUILTIN_PACKAGE)
        ) {
            throw IllegalStateException(
                "Duplicate SIP command ${registration.command}: ${previous.messageClassName} and ${registration.messageClassName}",
            )
        }
        byCommand[registration.command] = registration
        byClass[registration.newMessage().javaClass] = registration
        contributedCommands.add(registration.command)
    }

    private fun install(provider: CodecRegistrationProvider, externalOverride: Boolean) {
        for (registration in provider.registrations()) {
            val previous = byCommand[registration.command]
            if (previous != null && previous.messageClassName != registration.messageClassName) {
                if (!externalOverride) {
                    throw IllegalStateException(
                        "Duplicate SIP command ${registration.command}: ${previous.messageClassName} and ${registration.messageClassName}",
                    )
                }
                if (contributedCommands.contains(registration.command)) {
                    throw IllegalStateException(
                        "Duplicate SIP command contribution ${registration.command}: ${previous.messageClassName} and ${registration.messageClassName}",
                    )
                }
            }
            byCommand[registration.command] = registration
            byClass[registration.newMessage().javaClass] = registration
            if (externalOverride) {
                contributedCommands.add(registration.command)
            }
        }
    }

    private const val BUILTIN_PACKAGE = "com.ceridwen.circulation.SIP.messages."
}
