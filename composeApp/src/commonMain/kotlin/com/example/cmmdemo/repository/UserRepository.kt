package com.example.cmmdemo.repository

import com.example.cmmdemo.data.User

/**
 * Repository interface for user data operations.
 * Abstracts data sources (network, local database, cache) from the presentation layer.
 */
interface UserRepository {

    suspend fun getUsers(): List<User>
    
    /**
     * Fetches a specific user by ID.
     * @param id User ID
     * @return User object or null if not found
     */
    suspend fun getUserById(id: Int): User?
    
    suspend fun refreshUsers(): List<User>
}
