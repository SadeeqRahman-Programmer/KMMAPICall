package org.example.project.network

import io.ktor.client.HttpClient

expect fun getHttpClient(): HttpClient

object ApiClient {
    val client : HttpClient by lazy {
        getHttpClient()
    }
}