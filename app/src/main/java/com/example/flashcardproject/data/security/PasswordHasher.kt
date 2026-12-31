package com.example.flashcardproject.data.security

import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

object PasswordHasher {
    private const val SALT_SIZE = 16
    private const val HASH_SIZE = 256
    private const val ITERATIONS = 600_000

    fun generateSalt(): String{
        val salt = ByteArray(SALT_SIZE)
        SecureRandom().nextBytes(salt)

        return salt.joinToString("") {
            "%02x".format(it)
        }
    }

    fun hashPassword(password: String, salt: String): String {
        val saltBytes = salt.chunked(2)
            .map { it.toInt(16).toByte() }
            .toByteArray()

        val spec = PBEKeySpec(
            password.toCharArray(),
            saltBytes,
            ITERATIONS,
            HASH_SIZE
        )

        val factory = SecretKeyFactory.getInstance(
            "PBKDF2WithHmacSHA256"
        )

        val hash = factory.generateSecret(spec).encoded

        spec.clearPassword()

        return hash.joinToString("") {
            "%02x".format(it)
        }
    }

    fun verifyPassword(
        password: String,
        salt: String,
        expectedHash: String
    ): Boolean{
        val actualHash = hashPassword(password, salt)
        return actualHash == expectedHash
    }
}