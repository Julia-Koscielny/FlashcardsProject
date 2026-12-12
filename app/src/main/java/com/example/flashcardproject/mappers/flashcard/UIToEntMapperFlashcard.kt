package com.example.flashcardproject.mappers.flashcard

import com.example.flashcardproject.data.flashcard.FlashcardEnt
import com.example.flashcardproject.presentation.flashcard.FlashcardUi

fun FlashcardUi.toEntity(): FlashcardEnt =
    FlashcardEnt(
         id = id,
         folderId = folderId,
         word2 = word2,
         word1 = word1,
         isUp = true,
         next_date = 0,
         price_value = 0,
         creation_date = 0
    )
