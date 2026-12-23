package com.mybudget.app.data

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.fail
import org.junit.Test

class BackupCryptoTest {
    @Test
    fun encryptsAndRestoresBackupBytesWithPassphrase() {
        val content = """{"formatVersion":1,"private":"local"}""".toByteArray()
        val passphrase = "correct horse battery".toCharArray()

        val encrypted = BackupCrypto.encrypt(content, passphrase)

        assertNotEquals(content.toList(), encrypted.toList())
        assertArrayEquals(content, BackupCrypto.decrypt(encrypted, passphrase))
    }

    @Test
    fun rejectsWrongPassphraseAndDamagedFiles() {
        val encrypted = BackupCrypto.encrypt("private data".toByteArray(), "long-enough-secret".toCharArray())
        try {
            BackupCrypto.decrypt(encrypted, "another-long-secret".toCharArray())
            fail("A wrong backup passphrase must not decrypt the file.")
        } catch (_: IllegalArgumentException) {
            // Expected authentication failure.
        }
        try {
            BackupCrypto.decrypt(byteArrayOf(1, 2, 3), "long-enough-secret".toCharArray())
            fail("An invalid backup header must be rejected.")
        } catch (_: IllegalArgumentException) {
            // Expected malformed-file failure.
        }
    }
}
