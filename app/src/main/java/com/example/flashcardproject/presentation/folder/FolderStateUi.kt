package com.example.flashcardproject.presentation.folder

import com.example.flashcardproject.presentation.flashcard.FlashcardUi

data class FolderStateUi (
    val folders: List<FolderUi> = emptyList(),
    val selectedFolderId: Long? = null,
    val flashcards: List<FlashcardUi> = emptyList()
)