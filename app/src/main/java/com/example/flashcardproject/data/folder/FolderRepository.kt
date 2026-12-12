package com.example.flashcardproject.data.folder

import com.example.flashcardproject.presentation.folder.FolderUi
import kotlinx.coroutines.flow.Flow

interface FolderRepository {
    val folders: Flow<List<FolderUi>>
    suspend fun insertFolder(folderEnt: FolderEnt)
    suspend fun updateFolder(folderEnt: FolderEnt)
    suspend fun deleteFolder(id: Long)

}