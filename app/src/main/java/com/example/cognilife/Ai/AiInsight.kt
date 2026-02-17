package com.example.cognilife.Ai

import kotlinx.serialization.Serializable

@Serializable
data class AiInsight(
    val mood: String,
    val moodScore: Int,
    val habitsDetected: List<String>,
    val actionItems: String
)