package com.example.cmmdemo.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText

class SimpleNetworkTest(private val httpClient: HttpClient) {
    
    suspend fun testJsonPlaceholder(): String {
        return try {
            println("DEBUG: Testing connection to jsonplaceholder.typicode.com...")
            val response = httpClient.get("https://jsonplaceholder.typicode.com/users")
            val body = response.bodyAsText()
            println("DEBUG: Connection successful! Response length: ${body.length}")
            "SUCCESS: Connected to jsonplaceholder.typicode.com (${body.length} characters)"
        } catch (e: Exception) {
            println("DEBUG: Connection failed: ${e.message}")
            "FAILED: ${e.message}"
        }
    }
}
