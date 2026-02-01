package org.example.storage

import org.example.model.User
import org.example.model.Group
import org.example.model.Expense


data class AppData(
    val user : MutableMap<String, User> = mutableMapOf(),
    val groups: MutableMap<String, Group> = mutableMapOf(),
    val expenses: MutableMap<String, Expense> = mutableMapOf(),

)