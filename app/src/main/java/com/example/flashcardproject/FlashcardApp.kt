package com.example.flashcardproject

import android.app.Application
import androidx.room.Room
import com.example.flashcardproject.data.AppDatabase

/*
class FlashcardApp: Application() {
    val database by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "app_database"
        ).fallbackToDestructiveMigration()
            .build()

    }
}*/

class FlashcardApp: Application(){

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "app_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
}