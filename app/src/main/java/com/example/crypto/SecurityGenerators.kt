package com.example.crypto

import java.security.MessageDigest
import java.security.SecureRandom
import java.util.UUID
import kotlin.math.log2

enum class PasswordStrength(val label: String, val scoreFraction: Float) {
    WEAK("Weak", 0.25f),
    FAIR("Fair", 0.50f),
    STRONG("Strong", 0.78f),
    VERY_STRONG("Very Strong", 1.0f),
}

object SecurityGenerators {
    private const val UPPER = "ABCDEFGHJKLMNPQRSTUVWXYZ"
    private const val LOWER = "abcdefghijkmnopqrstuvwxyz"
    private const val DIGITS = "23456789"
    private const val SYMBOLS = "!@#\$%^&*()-_=+[]{}"
    private val random = SecureRandom()

    fun generatePassword(
        length: Int = 16,
        useUpper: Boolean = true,
        useLower: Boolean = true,
        useDigits: Boolean = true,
        useSymbols: Boolean = true,
    ): String {
        val pools = buildList {
            if (useUpper) add(UPPER)
            if (useLower) add(LOWER)
            if (useDigits) add(DIGITS)
            if (useSymbols) add(SYMBOLS)
        }.ifEmpty { listOf(LOWER, DIGITS) }

        val combined = pools.joinToString("")
        val chars = ArrayList<Char>(length)
        pools.forEach { pool ->
            if (chars.size < length) {
                chars.add(pool[random.nextInt(pool.length)])
            }
        }
        while (chars.size < length) {
            chars.add(combined[random.nextInt(combined.length)])
        }
        for (i in chars.lastIndex downTo 1) {
            val j = random.nextInt(i + 1)
            val tmp = chars[i]
            chars[i] = chars[j]
            chars[j] = tmp
        }
        return chars.joinToString("")
    }

    fun evaluateStrength(password: String): PasswordStrength {
        if (password.isEmpty()) return PasswordStrength.WEAK
        var poolSize = 0
        if (password.any { it.isUpperCase() }) poolSize += 26
        if (password.any { it.isLowerCase() }) poolSize += 26
        if (password.any { it.isDigit() }) poolSize += 10
        if (password.any { !it.isLetterOrDigit() }) poolSize += 20
        val entropy = if (poolSize > 0) password.length * log2(poolSize.toDouble()) else 0.0
        return when {
            entropy < 42.0 -> PasswordStrength.WEAK
            entropy < 64.0 -> PasswordStrength.FAIR
            entropy < 86.0 -> PasswordStrength.STRONG
            else -> PasswordStrength.VERY_STRONG
        }
    }

    fun generateUuid(): String = UUID.randomUUID().toString()

    fun generateHexToken(byteCount: Int = 24): String {
        val bytes = ByteArray(byteCount)
        random.nextBytes(bytes)
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun sha256Hex(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }
}
