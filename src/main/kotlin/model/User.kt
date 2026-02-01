package org.example.model
//package model

//The class will be directely convereted to json ,as we are using data class and no there is no
//cricualr reference as we are using group id and not gorup object
//,so basically using foregin key for groups


data class User(
    val id: String,
    val name: String,
    var balance: Double,
    val group_id: MutableList<String> = mutableListOf() // initialze with empty list:

)
