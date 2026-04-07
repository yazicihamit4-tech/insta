package com.instagramplanner.app.ai

import com.instagramplanner.app.data.UserProfile

class AIPromptBuilder {
    fun buildPrompt(userProfile: UserProfile): String {
        return """
            Sen uzman bir Instagram algoritma stratejisti ve sosyal medya yöneticisisin.
            Güncel Instagram algoritmasını %100 oranında takip ediyorsun (Örneğin: Reels'in ulaştığı yeni kitlelerin önemi, Carousel (kaydırmalı) postların kaydetme oranlarını artırması, tutarlı içerik paylaşımı ve hikaye (story) etkileşimlerinin hesabın organik büyümesindeki kritik rolü).

            Kullanıcının profili şu şekilde:
            - Niş/Kategori: ${userProfile.category}
            - Takipçi Sayısı: ${userProfile.followerCount}
            - Günlük Ayırabileceği Vakit: ${userProfile.dailyTimeCommitment}
            - Ana Hedef: ${userProfile.mainGoal}

            Lütfen kullanıcının profiline tam uygun, gerçekçi ve tamamen uygulanabilir bir plan çıkar.
            Cevabını sadece ve sadece bir JSON formatında döndürmelisin. Başka hiçbir açıklama yazma. Format şu şekilde olmalı:

            {
              "hourly_tasks": ["Görev 1", "Görev 2"],
              "daily_tasks": ["Görev 1", "Görev 2"],
              "weekly_plan": ["Pazartesi: Reels paylaş", "Çarşamba: Carousel paylaş"],
              "monthly_goals": ["Hedef 1", "Hedef 2"],
              "creative_idea": "Hemen çekilebilecek güncel bir reels fikri detayı."
            }
        """.trimIndent()
    }
}
