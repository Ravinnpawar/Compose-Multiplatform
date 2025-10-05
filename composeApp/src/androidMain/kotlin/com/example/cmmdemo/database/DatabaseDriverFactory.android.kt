package com.example.cmmdemo.database

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.cmmdemo.database.UserDatabase

actual fun createDatabaseDriver(): SqlDriver {
    val context = getContext()
    return AndroidSqliteDriver(UserDatabase.Schema, context, "users.db")
}

private fun getContext(): Context {
    return com.example.cmmdemo.MainActivity.context
}
