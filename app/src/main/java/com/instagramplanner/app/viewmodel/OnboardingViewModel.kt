package com.instagramplanner.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.instagramplanner.app.data.UserPreferences
import com.instagramplanner.app.data.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class OnboardingViewModel(private val userPreferences: UserPreferences) : ViewModel() {

    private val _uiState = MutableStateFlow(UserProfile())
    val uiState: StateFlow<UserProfile> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userPreferences.userProfileFlow.collect { profile ->
                _uiState.value = profile
            }
        }
    }

    fun updateCategory(category: String) {
        _uiState.value = _uiState.value.copy(category = category)
    }

    fun updateFollowerCount(count: String) {
        _uiState.value = _uiState.value.copy(followerCount = count)
    }

    fun updateDailyTime(time: String) {
        _uiState.value = _uiState.value.copy(dailyTimeCommitment = time)
    }

    fun updateMainGoal(goal: String) {
        _uiState.value = _uiState.value.copy(mainGoal = goal)
    }

    fun saveProfile(onComplete: () -> Unit) {
        viewModelScope.launch {
            userPreferences.saveUserProfile(_uiState.value)
            onComplete()
        }
    }
}
