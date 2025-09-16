package com.vijayi.vidyakulxml.models

data class Users(

    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val address: Address,
    val website: String,
)

data class Address(

    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    val geo: Geo
)

data class Geo (

    val lat: String,
    val lng: String,
)