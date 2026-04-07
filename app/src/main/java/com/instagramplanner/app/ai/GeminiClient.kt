package com.instagramplanner.app.ai

import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class GeminiClient {
    // Note: Replace with your actual Gemini API Key when running the app.
    private val apiKey = "YOUR_GEMINI_API_KEY_HERE"

    private val retrofit: Retrofit by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()

        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val apiService: GeminiApiService by lazy {
        retrofit.create(GeminiApiService::class.java)
    }

    suspend fun getInstagramPlan(prompt: String): AIPlanResponse? {
        return withContext(Dispatchers.IO) {
            try {
                val request = GeminiRequest(
                    contents = listOf(
                        Content(
                            parts = listOf(Part(text = prompt))
                        )
                    )
                )

                val response = apiService.generateContent(apiKey, request)
                val rawJsonText = response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: return@withContext null

                // Remove potential markdown code blocks (e.g. ```json ... ```)
                val cleanJson = rawJsonText.replace("```json", "").replace("```", "").trim()

                Gson().fromJson(cleanJson, AIPlanResponse::class.java)
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }
}
