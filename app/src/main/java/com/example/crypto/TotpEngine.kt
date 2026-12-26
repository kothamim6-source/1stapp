package com.example.crypto

import android.net.Uri
import java.nio.ByteBuffer
import java.security.SecureRandom
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import kotlin.math.pow

data class TotpResult(
    val code: String,
    val formattedCode: String,
    val remainingSeconds: Int,
    val progress: Float,
)

data class ParsedOtpAuth(
    val secret: String,
    val label: String?,
    val issuer: String?,
)

object TotpEngine {
    private const val BASE32_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567"
    private const val PERIOD_SECONDS = 30L
    private const val DIGITS = 6
    private val secureRandom = SecureRandom()

    fun parseInput(raw: String): ParsedOtpAuth {
        val trimmed = raw.trim()
        if (trimmed.startsWith("otpauth://", ignoreCase = true)) {
            return runCatching {
                val uri = Uri.parse(trimmed)
                val secret = uri.getQueryParameter("secret").orEmpty().trim()
                val issuerParam = uri.getQueryParameter("issuer")?.trim()
                val pathLabel = uri.path?.trimStart('/')?.substringAfter(":", uri.path?.trimStart('/') ?: "")
                val issuerFromPath = uri.path?.trimStart('/')?.substringBefore(":", "")?.takeIf { it.isNotBlank() }
                ParsedOtpAuth(
                    secret = sanitizeBase32(secret),
                    label = pathLabel?.takeIf { it.isNotBlank() },
                    issuer = issuerParam ?: issuerFromPath,
                )
            }.getOrElse {
                ParsedOtpAuth(secret = sanitizeBase32(trimmed), label = null, issuer = null)
            }
        }
        return ParsedOtpAuth(secret = sanitizeBase32(trimmed), label = null, issuer = null)
    }

    fun sanitizeBase32(input: String): String {
        return input.uppercase()
            .replace(" ", "")
            .replace("-", "")
            .replace("\n", "")
            .replace("\r", "")
            .trimEnd('=')
    }

    fun isValidBase32(input: String): Boolean {
        val clean = sanitizeBase32(input)
        if (clean.length < 8) return false
        return clean.all { it in BASE32_ALPHABET }
    }

    fun decodeBase32(input: String): ByteArray? {
        val clean = sanitizeBase32(input)
        if (clean.isEmpty() || !clean.all { it in BASE32_ALPHABET }) return null

        val out = ArrayList<Byte>((clean.length * 5) / 8)
        var buffer = 0
        var bitsLeft = 0

        for (ch in clean) {
            val value = BASE32_ALPHABET.indexOf(ch)
            if (value < 0) return null
            buffer = (buffer shl 5) or value
            bitsLeft += 5
            if (bitsLeft >= 8) {
                out.add(((buffer shr (bitsLeft - 8)) and 0xFF).toByte())
                bitsLeft -= 8
            }
        }
        return out.toByteArray()
    }

    fun generateTotp(secretBase32: String, nowMillis: Long = System.currentTimeMillis()): TotpResult? {
        val keyBytes = decodeBase32(secretBase32) ?: return null
        if (keyBytes.isEmpty()) return null

        val epochSeconds = nowMillis / 1000L
        val timeStep = epochSeconds / PERIOD_SECONDS
        val elapsedInPeriod = (epochSeconds % PERIOD_SECONDS).toInt()
        val remaining = (PERIOD_SECONDS - elapsedInPeriod).toInt()
        val progress = remaining.toFloat() / PERIOD_SECONDS.toFloat()

        val msg = ByteBuffer.allocate(8).putLong(timeStep).array()
        val mac = Mac.getInstance("HmacSHA1")
        mac.init(SecretKeySpec(keyBytes, "HmacSHA1"))
        val hash = mac.doFinal(msg)

        val offset = hash.last().toInt() and 0x0F
        val binary =
            ((hash[offset].toInt() and 0x7F) shl 24) or
                ((hash[offset + 1].toInt() and 0xFF) shl 16) or
                ((hash[offset + 2].toInt() and 0xFF) shl 8) or
                (hash[offset + 3].toInt() and 0xFF)

        val modulus = 10.0.pow(DIGITS).toInt()
        val otp = (binary % modulus).toString().padStart(DIGITS, '0')
        val formatted = "${otp.substring(0, 3)} ${otp.substring(3, 6)}"
        return TotpResult(
            code = otp,
            formattedCode = formatted,
            remainingSeconds = remaining,
            progress = progress,
        )
    }

    fun generateRandomBase32Secret(charLength: Int = 16): String {
        return buildString(charLength) {
            repeat(charLength) {
                append(BASE32_ALPHABET[secureRandom.nextInt(BASE32_ALPHABET.length)])
            }
        }
    }
}
