package com.example.flashcardproject

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.example.flashcardproject.ui.theme.FlashcardProjectTheme
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.flashcardproject.data.AppDatabase
import com.example.flashcardproject.data.flashcard.OfflineFlashcardsRepository
import com.example.flashcardproject.data.folder.OfflineFolderRepository
import com.example.flashcardproject.data.garden.GardenObjectRepository
import com.example.flashcardproject.data.garden.OfflineGardenObjectRepository
import com.example.flashcardproject.data.storeObject.OfflineStoreObjectRepository
import com.example.flashcardproject.data.user.OfflineUserRepository
import com.example.flashcardproject.navigation.FlashcardsAppNavGraph
import com.example.flashcardproject.presentation.composables.NavBarContent
import com.example.flashcardproject.presentation.user.UserViewModel
import com.example.flashcardproject.presentation.user.UserViewModelFactory


class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

                FlashcardProjectTheme {
                    Scaffold { padding ->
                        Box(modifier = Modifier.padding(padding)) {
                            FlashcardsApp()
                        }
                    }

                }
        }

    }

    @Composable
    fun FlashcardsApp() {
        val context = LocalContext.current
        val app = context.applicationContext as FlashcardApp

        val folderRepository = remember {
            OfflineFolderRepository(app.database.folderDAO())
        }

        val flashcardRepository = remember {
            OfflineFlashcardsRepository(app.database.flashcardDAO())
        }

        val userRepository = remember {
            OfflineUserRepository(app.database.userDAO())
        }

        val storeObjectRepository = remember {
            OfflineStoreObjectRepository(app.database.storeObjectDAO())
        }

        val gardenObjectRepository = remember {
            OfflineGardenObjectRepository(GardenObjectDAO = app.database.gardenObjectDAO(), userId = 1L)
        }

        val navController = rememberNavController()

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            NavBarContent(
                onClick = { index ->
                    when (index) {
                        0 -> navController.navigate("folders")
                        1 -> navController.navigate("user/1")
                        2 -> navController.navigate("Garden")
                        3 -> navController.navigate("Shop")
                    }
                }
            )
            FlashcardsAppNavGraph(
                modifier = Modifier.weight(1f),
                folderRepository = folderRepository,
                flashcardRepository = flashcardRepository,
                userRepository = userRepository,
                storeObjectRepository = storeObjectRepository,
                navController = navController,
                gardenObjectRepository = gardenObjectRepository
            )
        }
    }
}

