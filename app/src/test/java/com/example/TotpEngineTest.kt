package com.example

import com.example.crypto.PasswordStrength
import com.example.crypto.SecurityGenerators
import com.example.crypto.TotpEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TotpEngineTest {
    @Test
    fun rfc6238_sha1_testVector_matches() {
        // ASCII "12345678901234567890" encoded in Base32
        val base32Secret = "GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ"
        val result = TotpEngine.generateTotp(base32Secret, nowMillis = 59_000L)
        assertNotNull(result)
        assertEquals("287082", result!!.code)
        assertEquals("287 082", result.formattedCode)
        assertEquals(1, result.remainingSeconds)
    }

    @Test
    fun base32_validation_rejectsInvalidAndShortKeys() {
        assertFalse(TotpEngine.isValidBase32("12345678")) // 1 and 8 are not in Base32
        assertFalse(TotpEngine.isValidBase32("JBSWY")) // too short
        assertTrue(TotpEngine.isValidBase32("jbsw y3dp ehpk 3pxp"))
    }

    @Test
    fun passwordGenerator_respectsLengthAndCharacterSets() {
        val pwd = SecurityGenerators.generatePassword(
            length = 20,
            useUpper = true,
            useLower = true,
            useDigits = true,
            useSymbols = true,
        )
        assertEquals(20, pwd.length)
        assertTrue(pwd.any { it.isUpperCase() })
        assertTrue(pwd.any { it.isLowerCase() })
        assertTrue(pwd.any { it.isDigit() })
        assertTrue(pwd.any { !it.isLetterOrDigit() })
        assertEquals(PasswordStrength.VERY_STRONG, SecurityGenerators.evaluateStrength(pwd))
    }

    @Test
    fun sha256_computesStandardDigest() {
        val digest = SecurityGenerators.sha256Hex("hello")
        assertEquals(
            "2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824",
            digest,
        )
    }
}
