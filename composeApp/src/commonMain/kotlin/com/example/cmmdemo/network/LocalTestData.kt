package com.example.cmmdemo.network

import com.example.cmmdemo.data.Address
import com.example.cmmdemo.data.Company
import com.example.cmmdemo.data.Geo
import com.example.cmmdemo.data.User

object LocalTestData {
    val testUsers = listOf(
        User(
            id = 101,
            name = "Local User A",
            username = "localA",
            email = "localA@example.com",
            phone = "111-111-1111",
            website = "localA.dev",
            address = Address("Local St", "Apt 101", "Local City", "L101A", Geo("10.0", "20.0")),
            company = Company("Local Devs", "Building local solutions", "Local Tech")
        ),
        User(
            id = 102,
            name = "Local User B",
            username = "localB",
            email = "localB@example.com",
            phone = "222-222-2222",
            website = "localB.dev",
            address = Address("Test Ave", "Suite 202", "Test Town", "T202B", Geo("30.0", "40.0")),
            company = Company("Test Corp", "Testing everything", "Test Solutions")
        ),
        User(
            id = 103,
            name = "Local User C",
            username = "localC",
            email = "localC@example.com",
            phone = "333-333-3333",
            website = "localC.dev",
            address = Address("Mock Rd", "Unit 303", "Mock City", "M303C", Geo("50.0", "60.0")),
            company = Company("Mock Systems", "Mocking for success", "Mock Innovations")
        )
    )
}