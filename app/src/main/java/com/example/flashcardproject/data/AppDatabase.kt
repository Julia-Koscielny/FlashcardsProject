package com.example.flashcardproject.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.flashcardproject.data.folder.FolderEnt
import com.example.flashcardproject.data.flashcard.FlashcardEnt
import com.example.flashcardproject.data.flashcard.FlashcardDAO
import com.example.flashcardproject.data.folder.FolderDAO
import com.example.flashcardproject.data.garden.GardenObjectDAO
import com.example.flashcardproject.data.garden.GardenObjectEnt
import com.example.flashcardproject.data.storeObject.StoreObjectDAO
import com.example.flashcardproject.data.storeObject.StoreObjectEnt
import com.example.flashcardproject.data.user.UserDAO
import com.example.flashcardproject.data.user.UserEnt


@Database(entities = [FlashcardEnt::class, FolderEnt::class, UserEnt::class, StoreObjectEnt::class, GardenObjectEnt::class], version = 5)
abstract class AppDatabase: RoomDatabase() {

    abstract fun flashcardDAO(): FlashcardDAO
    abstract fun folderDAO(): FolderDAO

    abstract fun userDAO(): UserDAO

    abstract fun storeObjectDAO(): StoreObjectDAO

    abstract fun gardenObjectDAO(): GardenObjectDAO

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase{
            return INSTANCE ?: synchronized(this){
                Room.databaseBuilder(
                    context,
                    AppDatabase::class.java,
                    "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}