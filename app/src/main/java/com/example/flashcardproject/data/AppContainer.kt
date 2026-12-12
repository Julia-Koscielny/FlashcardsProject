package com.example.flashcardproject.data

import android.content.Context
import com.example.flashcardproject.data.flashcard.FlashcardRepository
import com.example.flashcardproject.data.flashcard.OfflineFlashcardsRepository

interface AppContainer {
    val flashcardRepository : FlashcardRepository

}

class AppDataContainer (private val context: Context): AppContainer {
    override val flashcardRepository: FlashcardRepository by lazy {
        OfflineFlashcardsRepository(
            AppDatabase.getDatabase(context).flashcardDAO()
        )
    }

}