package com.example.flashcardproject.mappers.flashcard

import com.example.flashcardproject.data.flashcard.FlashcardEnt
import com.example.flashcardproject.presentation.flashcard.FlashcardUi

    fun FlashcardEnt.toUI(): FlashcardUi =
        FlashcardUi(
            id = id,
            word1 = word1,
            word2 = word2,
            folderId = folderId,
            isUp = isUp
        )
