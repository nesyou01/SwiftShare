package com.nesyou.swiftshare.data.connection.utils

import dev.whyoleg.cryptography.CryptographyProvider
import dev.whyoleg.cryptography.algorithms.AES
import dev.whyoleg.cryptography.operations.IvAuthenticatedCipher
import kotlinx.io.bytestring.decodeToByteString
import kotlinx.io.bytestring.decodeToString
import kotlinx.io.bytestring.encodeToByteString
import kotlin.io.encoding.Base64

object Crypto {
    private val provider = CryptographyProvider.Default

    // TODO
    private const val PRIVATE_KEY = "12345678901234567890123456789012"

    private suspend fun getCipher(): IvAuthenticatedCipher {
        val aesGcm = provider.get(AES.GCM)
        val key = aesGcm.keyDecoder().decodeFromByteString(AES.Key.Format.RAW, PRIVATE_KEY.encodeToByteString())
        return key.cipher()
    }

    suspend fun encrypt(
        plainText: String,
    ): String = Base64.encode(getCipher().encrypt(plaintext = plainText.encodeToByteArray()))


    suspend fun decrypt(
        encrypted: ByteArray,
    ): String = Base64.decodeToByteString(getCipher().decrypt(ciphertext = encrypted)).decodeToString()

}