package com.example.flashcardproject.mappers.folder

import com.example.flashcardproject.data.folder.FolderEnt
import com.example.flashcardproject.presentation.folder.FolderUi

fun FolderEnt.toUI(): FolderUi =
    FolderUi(
        id = id,
        name = name,
    )
