package com.example.cmmdemo.database

import app.cash.sqldelight.db.SqlDriver
import com.example.cmmdemo.data.Address
import com.example.cmmdemo.data.Company
import com.example.cmmdemo.data.Geo
import com.example.cmmdemo.data.User
import kotlinx.datetime.Clock

class DatabaseHelper(private val driver: SqlDriver) {
    private val database = UserDatabase(driver)
    private val userQueries = database.userQueries

    fun getAllUsers(): List<User> {
        return userQueries.selectAllUsers().executeAsList().map { it.toUser() }
    }

    fun getUserById(id: Int): User? {
        return userQueries.selectUserById(id.toLong()).executeAsOneOrNull()?.toUser()
    }

    fun insertUser(user: User) {
        userQueries.insertUser(
            id = user.id.toLong(),
            name = user.name,
            username = user.username,
            email = user.email,
            phone = user.phone,
            website = user.website,
            address_street = user.address.street,
            address_suite = user.address.suite,
            address_city = user.address.city,
            address_zipcode = user.address.zipcode,
            address_geo_lat = user.address.geo.lat,
            address_geo_lng = user.address.geo.lng,
            company_name = user.company.name,
            company_catchPhrase = user.company.catchPhrase,
            company_bs = user.company.bs,
            last_updated = Clock.System.now().toEpochMilliseconds()
        )
    }

    fun insertUsers(users: List<User>) {
        users.forEach { user ->
            insertUser(user)
        }
    }

    fun deleteAllUsers() {
        userQueries.deleteAllUsers()
    }

    fun close() {
        driver.close()
    }
}

fun UserEntity.toUser(): User {
    return User(
        id = this.id.toInt(),
        name = this.name,
        username = this.username,
        email = this.email,
        phone = this.phone,
        website = this.website,
        address = Address(
            street = this.address_street,
            suite = this.address_suite,
            city = this.address_city,
            zipcode = this.address_zipcode,
            geo = Geo(
                lat = this.address_geo_lat,
                lng = this.address_geo_lng
            )
        ),
        company = Company(
            name = this.company_name,
            catchPhrase = this.company_catchPhrase,
            bs = this.company_bs
        )
    )
}