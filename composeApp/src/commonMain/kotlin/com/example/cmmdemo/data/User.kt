package com.example.cmmdemo.data

import kotlinx.serialization.Serializable
import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@OptIn(ExperimentalJsExport::class)
@JsExport
@Serializable
data class User(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val website: String,
    val address: Address,
    val company: Company
)

@OptIn(ExperimentalJsExport::class)
@JsExport
@Serializable
data class Address(
    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    val geo: Geo
)

@OptIn(ExperimentalJsExport::class)
@JsExport
@Serializable
data class Geo(
    val lat: String,
    val lng: String
)

@OptIn(ExperimentalJsExport::class)
@JsExport
@Serializable
data class Company(
    val name: String,
    val catchPhrase: String,
    val bs: String
)
