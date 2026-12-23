package com.ceridwen.circulation.SIP.annotations

import com.ceridwen.circulation.SIP.fields.FieldPolicy

@Retention(AnnotationRetention.SOURCE)
@Target(AnnotationTarget.CLASS)
internal annotation class SipMessage(val command: String)

@Retention(AnnotationRetention.SOURCE)
@Target(AnnotationTarget.PROPERTY, AnnotationTarget.FIELD)
internal annotation class SipPositionedField(
    val start: Int,
    val end: Int,
    val policy: FieldPolicy,
)

@Retention(AnnotationRetention.SOURCE)
@Target(AnnotationTarget.PROPERTY, AnnotationTarget.FIELD)
internal annotation class SipTaggedField(
    val tag: String,
    val length: Int = 0,
    val policy: FieldPolicy,
)
