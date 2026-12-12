package com.example.flashcardproject.mappers.folder

import com.example.flashcardproject.data.folder.FolderEnt
import com.example.flashcardproject.presentation.folder.FolderUi

fun FolderUi.toEntity(): FolderEnt =
    FolderEnt(
        id = id,
        name = name
    )