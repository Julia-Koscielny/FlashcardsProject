package com.example.flashcardproject.mappers.flashcard

import com.example.flashcardproject.domain.Flashcard
import com.example.flashcardproject.presentation.flashcard.FlashcardUi

fun FlashcardUi.toFlashcard() : Flashcard {
    return Flashcard(
        id = id,
        word1 = word1,
        word2 = word2,
        isUp = isUp,
        folderId = folderId
    )
}