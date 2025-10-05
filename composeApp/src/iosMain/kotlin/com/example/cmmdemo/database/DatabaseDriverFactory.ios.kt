package com.example.cmmdemo.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.example.cmmdemo.database.UserDatabase

actual fun createDatabaseDriver(): SqlDriver {
    return NativeSqliteDriver(UserDatabase.Schema, "users.db")
}