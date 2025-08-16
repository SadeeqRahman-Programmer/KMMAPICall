package org.example.project.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin
import io.ktor.client.plugins.logging.Logging
import io.ktor.util.logging.LogLevel
import platform.Foundation.NSURLSessionConfiguration

actual fun getHttpClient(): HttpClient {
    return HttpClient(Darwin){
        engine {
            configureRequest {
                val sessionConfig = NSURLSessionConfiguration.defaultSessionConfiguration()
                    .copy() as NSURLSessionConfiguration
                sessionConfig.allowsCellularAccess = true
                sessionConfig.allowsConstrainedNetworkAccess = true
            }
        }

        install(Logging){
            level = io.ktor.client.plugins.logging.LogLevel.ALL
        }
    }
}