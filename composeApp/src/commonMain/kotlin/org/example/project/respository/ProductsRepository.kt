package org.example.project.respository

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.example.project.models.ProductsResponse
import org.example.project.network.Apis.PRODUCTS
import org.example.project.utils.CoroutinesDispatcherProvider

class ProductsRepository(
    private val client: HttpClient,
    private val dispatcherProvider: CoroutinesDispatcherProvider
) {
    suspend fun fetchProducts()
    : MutableList<ProductsResponse>{
        return withContext(dispatcherProvider.io){
            try {
                val response  = client.get(PRODUCTS){
                    contentType(ContentType.Application.Json)
                }
                if (response.status.value in 200..299){
                   val responseBody = response.body<String>()
                    Json.decodeFromString<MutableList<ProductsResponse>>(
                        responseBody
                    )
                }else{
                    throw Exception("Server Errorrrr ${response.status.value} ${response.status.description}")
                }
            }catch (e: Exception){
                throw Exception("Some Exception Occur")
            }
        }
    }
}