package com.instagramplanner.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.instagramplanner.app.ai.AIPlanResponse
import com.instagramplanner.app.ai.AIPromptBuilder
import com.instagramplanner.app.ai.GeminiClient
import com.instagramplanner.app.data.UserPreferences
import com.instagramplanner.app.data.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val userPreferences: UserPreferences,
    private val geminiClient: GeminiClient = GeminiClient(),
    private val promptBuilder: AIPromptBuilder = AIPromptBuilder()
) : ViewModel() {

    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        generatePlan()
    }

    fun generatePlan() {
        viewModelScope.launch {
            _uiState.value = DashboardUiState.Loading
            try {
                val userProfile = userPreferences.userProfileFlow.first()
                val prompt = promptBuilder.buildPrompt(userProfile)
                val response = geminiClient.getInstagramPlan(prompt)

                if (response != null) {
                    _uiState.value = DashboardUiState.Success(response)
                } else {
                    _uiState.value = DashboardUiState.Error("Plan oluşturulamadı. Lütfen internet bağlantınızı kontrol edip tekrar deneyin.")
                }
            } catch (e: Exception) {
                _uiState.value = DashboardUiState.Error(e.message ?: "Bilinmeyen bir hata oluştu.")
            }
        }
    }
}

sealed class DashboardUiState {
    object Loading : DashboardUiState()
    data class Success(val plan: AIPlanResponse) : DashboardUiState()
    data class Error(val message: String) : DashboardUiState()
}
