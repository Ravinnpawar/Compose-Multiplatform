package com.example.cmmdemo.network

import com.example.cmmdemo.data.User
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.url
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@OptIn(ExperimentalJsExport::class)
@JsExport
class ApiService(private val httpClient: HttpClient) {

    companion object {
        private const val BASE_URL = "https://jsonplaceholder.typicode.com"
    }

    suspend fun getUsers(): List<User> {
        return httpClient.get {
            url("$BASE_URL/users")
        }.body()
    }

    suspend fun getUserById(id: Int): User {
        return httpClient.get {
            url("$BASE_URL/users/$id")
        }.body()
    }

    fun close() {
        httpClient.close()
    }
}
