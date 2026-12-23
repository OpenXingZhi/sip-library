package com.ceridwen.circulation.SIP.annotations

import com.ceridwen.circulation.SIP.fields.FieldPolicy

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.CLASS)
annotation class SipMessage(val command: String)

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.PROPERTY, AnnotationTarget.FIELD)
annotation class SipPositionedField(
    val start: Int,
    val end: Int,
    val policy: FieldPolicy,
)

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.PROPERTY, AnnotationTarget.FIELD)
annotation class SipTaggedField(
    val tag: String,
    val length: Int = 0,
    val policy: FieldPolicy,
)

interface CodecRegistration {
    val command: String
    val messageClassName: String
    fun newMessage(): Any
    fun encodeBody(message: Any, autoPop: Boolean, specificationOrder: Boolean): String
    fun decodeBody(message: Any, frame: String, autoPop: Boolean)
}

interface CodecRegistrationProvider {
    fun registrations(): List<CodecRegistration>
}
