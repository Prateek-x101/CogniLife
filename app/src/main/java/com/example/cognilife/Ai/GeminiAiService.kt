package com.example.cognilife.Ai

import com.example.cognilife.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class GeminiAiService @Inject constructor() {

    private val jsonParser = Json { ignoreUnknownKeys=true
    coerceInputValues = true}


    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY,
        systemInstruction = com.google.ai.client.generativeai.type.content {
            text("You are aJSON-only analyzer. Analyze the journal enrtry and return " +
            "EXACTLY this JSON format:" +
            "{ \"mood\": \"string\", \"moodScore\": int, \"habitsDetected\": [\"string\"], \"actionItem\": \"string\" }")
        }
    )

    suspend fun analyzeEntry(text: String): AiInsight? {
        return try {
            val response = generativeModel.generateContent(text)
            val rawResponse = response.text ?: return null

            val cleanJson = rawResponse.trim()
                .removePrefix("'''")
                .removeSuffix("'''")
                .trim()

            jsonParser.decodeFromString<AiInsight>(cleanJson)
        } catch (e: Exception) {
            println("PARSING ERROR: ${e.message}")
            null
        }
    }



}