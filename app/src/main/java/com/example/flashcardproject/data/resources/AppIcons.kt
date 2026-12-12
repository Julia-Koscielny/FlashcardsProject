package com.example.flashcardproject.data.resources

import androidx.annotation.DrawableRes
import com.example.flashcardproject.R

enum class AppIcons(@DrawableRes val res:Int) {
    FOLDER(R.drawable.folder),
    FLOWER(R.drawable.flower),
    STORE(R.drawable.store),
    SEARCH(R.drawable.search),
    FAVOURITES(R.drawable.favourites)
}