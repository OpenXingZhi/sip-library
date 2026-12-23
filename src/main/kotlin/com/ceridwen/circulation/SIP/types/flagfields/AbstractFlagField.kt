package com.ceridwen.circulation.SIP.types.flagfields

import java.io.IOException
import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import java.io.Serializable

abstract class AbstractFlagField(flags: String) : Serializable {
    companion object {
        @JvmField
        val serialVersionUID: Long = -3439876098750195408L
    }

    private var flags: String = flags
        get() = field

    init {
        checkLength()
    }

    protected abstract fun getLength(): Int

    protected abstract fun getValid(): CharArray

    private fun isValid(ch: Char): Boolean = getValid().any { it == ch }

    private fun checkLength() {
        val result = StringBuilder()
        for (i in 0 until getLength()) {
            if (i < flags.length) {
                val ch = flags[i]
                result.append(if (isValid(ch)) ch else getValid()[0])
            } else {
                result.append(getValid()[0])
            }
        }
        flags = result.toString()
    }

    override fun toString(): String {
        checkLength()
        return flags
    }

    protected fun isSet(field: Int): Boolean {
        checkLength()
        return field < flags.length && getValid().isNotEmpty() && flags[field] == getValid()[getValid().size - 1]
    }

    protected open fun set(field: Int, flag: Boolean) {
        if (flag) set(field) else unset(field)
    }

    private fun set(field: Int) {
        checkLength()
        if (field < flags.length && getValid().isNotEmpty()) {
            flags = flags.substring(0, field) + getValid()[getValid().size - 1] + flags.substring(field + 1)
        }
    }

    private fun unset(field: Int) {
        checkLength()
        if (field < flags.length && getValid().isNotEmpty()) {
            flags = flags.substring(0, field) + getValid()[0] + flags.substring(field + 1)
        }
    }

    fun clear() {
        flags = ""
        checkLength()
    }

    @Throws(ClassNotFoundException::class, IOException::class)
    private fun readObject(ois: ObjectInputStream) {
        ois.defaultReadObject()
    }

    @Throws(IOException::class)
    private fun writeObject(oos: ObjectOutputStream) {
        oos.defaultWriteObject()
    }
}
