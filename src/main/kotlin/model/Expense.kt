package org.example.model

import kotlin.time.Instant
import kotlin.time.Clock

data class Expense(
    val id: String,
    val group_id: String,
    val paid_by_id: String,
    val amount: Double,
    val participant_user_id: List<String>,
    val createdAt: Instant = Clock.System.now(),
    )