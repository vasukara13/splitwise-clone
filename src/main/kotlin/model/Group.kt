package org.example.model



data class Group(
    val id: String,
    val name: String,
    val users_id: MutableList<String> = mutableListOf(),
    val expense_id:  MutableList<String> = mutableListOf()

)