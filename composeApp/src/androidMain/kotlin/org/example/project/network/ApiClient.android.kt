package org.example.project.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import java.security.SecureRandom
import java.security.cert.X509Certificate
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

actual fun getHttpClient(): HttpClient {
    val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager{
        override fun checkClientTrusted(
            p0: Array<out X509Certificate?>?,
            p1: String?
        ) {

        }

        override fun checkServerTrusted(
            p0: Array<out X509Certificate?>?,
            p1: String?
        ) {

        }

        override fun getAcceptedIssuers(): Array<out X509Certificate?>? =arrayOf()
    })

    val sslContext = SSLContext.getInstance("TLS").apply {
        init(null, trustAllCerts, SecureRandom())
    }

    val okHttpClient = OkHttpClient.Builder()
        .sslSocketFactory(sslContext.socketFactory,
            trustAllCerts[0] as X509TrustManager)
        .hostnameVerifier { _,_ -> true }
        .build()

    return HttpClient(OkHttp){
        engine {
            preconfigured = okHttpClient
        }
        install(ContentNegotiation){
            json(Json {
                ignoreUnknownKeys = true
            })
        }
        install(HttpTimeout){
            requestTimeoutMillis = 60000
            connectTimeoutMillis = 60000
        }

        install(Logging){
            level = LogLevel.ALL
        }
    }
}