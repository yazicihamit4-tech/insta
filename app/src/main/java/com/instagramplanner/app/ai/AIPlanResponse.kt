package com.instagramplanner.app.ai

import com.google.gson.annotations.SerializedName

data class AIPlanResponse(
    @SerializedName("hourly_tasks")
    val hourlyTasks: List<String> = emptyList(),
    @SerializedName("daily_tasks")
    val dailyTasks: List<String> = emptyList(),
    @SerializedName("weekly_plan")
    val weeklyPlan: List<String> = emptyList(),
    @SerializedName("monthly_goals")
    val monthlyGoals: List<String> = emptyList(),
    @SerializedName("creative_idea")
    val creativeIdea: String = ""
)
