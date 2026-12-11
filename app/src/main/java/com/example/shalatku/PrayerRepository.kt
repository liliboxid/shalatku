package com.example.shalatku.data

import com.example.shalatku.Prayer
import com.example.shalatku.samplePrayers
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.IOException

class PrayerRepository {

    suspend fun getPrayers(): List<Prayer> {
        return withContext(Dispatchers.IO) {
            delay(2000L)
            samplePrayers
        }
    }

    suspend fun getPrayersWithFailure(): List<Prayer> {
        return withContext(Dispatchers.IO) {
            delay(1000L)
            throw IOException("No connection")
        }
    }

    suspend fun getReminder(): String {
        return withContext(Dispatchers.IO) {
            delay(1000L)
            "Reminder: don't forget to recite Al-Fatihah with presence of heart."
        }
    }
}