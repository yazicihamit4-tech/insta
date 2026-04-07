package com.instagramplanner.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class UserPreferences(private val context: Context) {
    companion object {
        val CATEGORY = stringPreferencesKey("category")
        val FOLLOWER_COUNT = stringPreferencesKey("follower_count")
        val DAILY_TIME = stringPreferencesKey("daily_time")
        val MAIN_GOAL = stringPreferencesKey("main_goal")
    }

    suspend fun saveUserProfile(profile: UserProfile) {
        context.dataStore.edit { preferences ->
            preferences[CATEGORY] = profile.category
            preferences[FOLLOWER_COUNT] = profile.followerCount
            preferences[DAILY_TIME] = profile.dailyTimeCommitment
            preferences[MAIN_GOAL] = profile.mainGoal
        }
    }

    val userProfileFlow: Flow<UserProfile> = context.dataStore.data
        .map { preferences ->
            UserProfile(
                category = preferences[CATEGORY] ?: "",
                followerCount = preferences[FOLLOWER_COUNT] ?: "",
                dailyTimeCommitment = preferences[DAILY_TIME] ?: "",
                mainGoal = preferences[MAIN_GOAL] ?: ""
            )
        }
}
