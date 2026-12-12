package com.example.flashcardproject.presentation.composables.Folder

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.flashcardproject.presentation.composables.Flashcard.SingularFlashcardScreen
import com.example.flashcardproject.presentation.flashcard.FlashcardUi
import com.example.flashcardproject.presentation.flashcard.FlashcardViewModel

@Composable
fun FolderScreen(
    flashcards: List<FlashcardUi>,
    onFlip: () -> Unit,
    viewModel: FlashcardViewModel,
    modifier: Modifier
) {
    if (flashcards.isEmpty()) {
        Text("No flashcards")
    } else {
        LazyColumn {
            items(
                items = flashcards,
                key = { it.id }
            ) { flashcard ->
                SingularFlashcardScreen(viewModel, flashcard, modifier )
            }
        }
    }
}