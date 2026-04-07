package com.instagramplanner.app.ui.onboarding

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.instagramplanner.app.viewmodel.OnboardingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onNavigateToDashboard: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Hesabını Tanıyalım",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = uiState.category,
            onValueChange = { viewModel.updateCategory(it) },
            label = { Text("Kategori/Niş (Ör: Spor, Moda, Yazılım)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = uiState.followerCount,
            onValueChange = { viewModel.updateFollowerCount(it) },
            label = { Text("Takipçi Aralığı (Ör: 1K - 5K)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = uiState.dailyTimeCommitment,
            onValueChange = { viewModel.updateDailyTime(it) },
            label = { Text("Günlük Ayırabileceğin Vakit (Ör: 2 Saat)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = uiState.mainGoal,
            onValueChange = { viewModel.updateMainGoal(it) },
            label = { Text("Temel Hedefin (Ör: Satış, Marka Bilinirliği)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                viewModel.saveProfile(onComplete = onNavigateToDashboard)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = uiState.category.isNotBlank() && uiState.followerCount.isNotBlank()
                    && uiState.dailyTimeCommitment.isNotBlank() && uiState.mainGoal.isNotBlank()
        ) {
            Text("Planımı Oluştur")
        }
    }
}
