package com.example.cmmdemo.navigation

import androidx.compose.runtime.*
import com.example.cmmdemo.data.User
import com.example.cmmdemo.screens.UserDetailsScreen
import com.example.cmmdemo.screens.UserListScreen

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.UserList) }
    var selectedUser by remember { mutableStateOf<User?>(null) }
    
    when (currentScreen) {
        is Screen.UserList -> {
            UserListScreen(
                onUserClick = { user ->
                    selectedUser = user
                    currentScreen = Screen.UserDetails(user.id)
                }
            )
        }
        
        is Screen.UserDetails -> {
            UserDetailsScreen(
                userId = (currentScreen as Screen.UserDetails).userId,
                onBackClick = {
                    currentScreen = Screen.UserList
                }
            )
        }
    }
}

sealed class Screen {
    object UserList : Screen()
    data class UserDetails(val userId: Int) : Screen()
}
