package rb.devspace.avani

import java.io.*
import java.security.*
import java.security.cert.CertificateException
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.KeyManagerFactory
import javax.net.ssl.SSLSocketFactory

object AWSIoTUtils {

    fun getSocketFactory(
        caInputStream: InputStream,
        certInputStream: InputStream,
        keyInputStream: InputStream,
        keyPassword: String
    ): SSLSocketFactory {
        try {
            // Load CA certificate
            val caKeyStore = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
                load(null, null)
                setCertificateEntry("ca-cert", java.security.cert.CertificateFactory.getInstance("X.509")
                    .generateCertificate(caInputStream))
            }

            // Load client certificate & private key
            val clientKeyStore = KeyStore.getInstance("PKCS12").apply {
                load(certInputStream, keyPassword.toCharArray())
            }

            val trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).apply {
                init(caKeyStore)
            }

            val keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()).apply {
                init(clientKeyStore, keyPassword.toCharArray())
            }

            return SSLContext.getInstance("TLSv1.2").apply {
                init(keyManagerFactory.keyManagers, trustManagerFactory.trustManagers, SecureRandom())
            }.socketFactory

        } catch (e: Exception) {
            throw RuntimeException("Error loading AWS IoT certificates", e)
        }
    }
}
