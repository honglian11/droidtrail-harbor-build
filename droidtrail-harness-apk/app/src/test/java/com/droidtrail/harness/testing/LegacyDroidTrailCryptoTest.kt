package com.droidtrail.harness.testing

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

class LegacyDroidTrailCryptoTest {
    @Test
    fun decryptsOnlyWithAnExplicitSeed() {
        val seed = "legacy-test-fixture"
        val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding").apply {
            init(Cipher.ENCRYPT_MODE, SecretKeySpec(LegacyDroidTrailCrypto.deriveKey(seed), "AES"))
        }
        val ciphertext = cipher.doFinal("hello".toByteArray()).joinToString("") { "%02X".format(it) }
        assertThrows(IllegalArgumentException::class.java) { LegacyDroidTrailCrypto.decrypt(ciphertext) }
        assertEquals("hello", LegacyDroidTrailCrypto.decrypt(ciphertext, seed))
    }
}
