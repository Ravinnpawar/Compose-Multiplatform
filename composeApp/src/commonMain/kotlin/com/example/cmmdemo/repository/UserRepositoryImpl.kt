package com.example.cmmdemo.repository

import com.example.cmmdemo.data.User
import com.example.cmmdemo.database.DatabaseHelper
import com.example.cmmdemo.database.createDatabaseDriver
import com.example.cmmdemo.network.ApiService
import com.example.cmmdemo.network.createHttpClient

class UserRepositoryImpl(
    private val apiService: ApiService = ApiService(createHttpClient()),
    private val databaseHelper: DatabaseHelper = DatabaseHelper(createDatabaseDriver())
) : UserRepository {
    
    override suspend fun getUsers(): List<User> {
        return try {
            val localUsers = databaseHelper.getAllUsers()
            if (localUsers.isNotEmpty()) {
                localUsers
            } else {
                refreshUsers()
            }
        } catch (e: Exception) {
            val localUsers = databaseHelper.getAllUsers()
            if (localUsers.isNotEmpty()) {
                localUsers
            } else {
                throw e
            }
        }
    }
    
    override suspend fun getUserById(id: Int): User? {
        return try {
            databaseHelper.getUserById(id) ?: run {
                refreshUsers()
                databaseHelper.getUserById(id)
            }
        } catch (e: Exception) {
            databaseHelper.getUserById(id)
        }
    }
    
    override suspend fun refreshUsers(): List<User> {
        return try {
            val users = apiService.getUsers()
            databaseHelper.deleteAllUsers()
            databaseHelper.insertUsers(users)
            users
        } catch (e: Exception) {
            val localUsers = databaseHelper.getAllUsers()
            if (localUsers.isNotEmpty()) {
                localUsers
            } else {
                throw e
            }
        }
    }
    
    fun cleanup() {
        apiService.close()
        databaseHelper.close()
    }
}