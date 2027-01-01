package com.example.flashcardproject.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.flashcardproject.data.flashcard.FlashcardRepository
import com.example.flashcardproject.data.folder.FolderRepository
import com.example.flashcardproject.presentation.composables.Flashcard.CreateFlashcardScreen
import com.example.flashcardproject.presentation.composables.Folder.CreateFolderScreen
import com.example.flashcardproject.presentation.composables.Folder.DeleteFolderScreen
import com.example.flashcardproject.presentation.composables.Folder.FolderInsideScreen
import com.example.flashcardproject.presentation.composables.Folder.FoldersInterfaceScreen
import com.example.flashcardproject.presentation.flashcard.FlashcardViewModel
import com.example.flashcardproject.presentation.flashcard.FlashcardViewModelFactory
import com.example.flashcardproject.presentation.folder.FolderViewModel
import com.example.flashcardproject.presentation.folder.FolderViewModelFactory
import androidx.navigation.compose.NavHost
import com.example.flashcardproject.data.garden.GardenObjectRepository
import com.example.flashcardproject.data.storeObject.StoreObjectRepository
import com.example.flashcardproject.data.user.UserRepository
import com.example.flashcardproject.presentation.composables.Flashcard.FlashcardPlayScreen
import com.example.flashcardproject.presentation.composables.NavBarContent
import com.example.flashcardproject.presentation.composables.Shop.ShopComposable
import com.example.flashcardproject.presentation.composables.User.UserInfoScreen
import com.example.flashcardproject.presentation.storeObject.StoreObjectViewModel
import com.example.flashcardproject.presentation.storeObject.StoreObjectViewModelFactory
import com.example.flashcardproject.presentation.user.UserViewModel
import com.example.flashcardproject.presentation.user.UserViewModelFactory
import com.example.flashcardproject.presentation.composables.Garden.Garden
import com.example.flashcardproject.presentation.composables.User.LogInScreen
import com.example.flashcardproject.presentation.registration.RegistrationScreen


@Composable
fun FlashcardsAppNavGraph(
    modifier: Modifier = Modifier,
    folderRepository: FolderRepository,
    flashcardRepository: FlashcardRepository,
    userRepository: UserRepository,
    navController: NavHostController,
    storeObjectRepository: StoreObjectRepository,
    gardenObjectRepository: GardenObjectRepository
) {
    val currentUserId = 1L

    //Folder ViewModel
    val folderViewModelFactory = remember {
        FolderViewModelFactory(folderRepository, flashcardRepository)
    }

    val folderViewModel: FolderViewModel = viewModel(
        factory = folderViewModelFactory
    )

    //Flashcard ViewModel
    val flashcardViewModelFactory = remember {
        FlashcardViewModelFactory(flashcardRepository, folderRepository, userRepository)
    }

    val flashcardViewModel: FlashcardViewModel = viewModel(
        factory = flashcardViewModelFactory
    )

    //User ViewModel
    val userViewModelFactory = remember {
        UserViewModelFactory(
            userRepository,
            gardenObjectRepository
        )
    }

    val userViewModel: UserViewModel = viewModel(
        factory = userViewModelFactory
    )


    //Store Object ViewModel
    val storeObjectViewModelFactory = remember {
        StoreObjectViewModelFactory(storeObjectRepository)
    }

    val shopViewModel: StoreObjectViewModel = viewModel(
        factory = storeObjectViewModelFactory
    )


    NavHost(
        navController = navController,
        startDestination = "register",
        modifier = modifier
    ) {

        composable("register") {
            RegistrationScreen(
                userViewModel = userViewModel,

                onRegistrationSuccess = { userId ->
                    navController.navigate("user/$userId") {
                        popUpTo("register") {
                            inclusive = true
                        }
                    }
                },

                onLoginClick = {
                    navController.navigate("login")
                }
            )
        }

        composable("logIn"){
            LogInScreen(
                viewModel = userViewModel,
                onLoginSuccess = {
                    userId ->
                    navController.navigate("user/$userId"){
                        popUpTo("logIn"){
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable("folders") {
            FoldersInterfaceScreen(
                viewModel = folderViewModel,
                onAddFolderClick = {
                    navController.navigate("createFolder")
                },
                onDeleteFolderClick = { folderId ->
                    navController.navigate("deleteFolder/$folderId")
                },

                onEnterFolderClick = { folderId ->
                    navController.navigate("enterFolder/$folderId")
                }
            )
        }

        composable("createFolder") {
            CreateFolderScreen(
                viewModel = folderViewModel,
                onFolderCreated = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            "flashcardCreate/{folderId}",
            arguments = listOf(
                navArgument("folderId"){
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val folderId =
                backStackEntry.arguments?.getLong("folderId")
                    ?:error("Folder missing")

            CreateFlashcardScreen(
                viewModel = flashcardViewModel,
                onCreateClick = {navController.popBackStack()},
                folderId = folderId

            )
        }

        composable("enterFolder/{folderId}",
            arguments = listOf(
                navArgument("folderId"){
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val folderId =
                backStackEntry.arguments?.getLong("folderId")
                    ?: error("folderId missing")

            FolderInsideScreen(
                folderId = folderId,
                viewModel = folderViewModel,
                onPlayClick = {navController.navigate("flashcardPlay/$folderId")},
                onFlashcardClick = {},
                onCreateClick = {navController.navigate("flashcardCreate/$folderId")}
            )
        }

        composable(

            "deleteFolder/{folderId}",
            arguments = listOf(
                navArgument("folderId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val folderId =
                backStackEntry.arguments?.getLong("folderId") ?: error("folderId missing")

            DeleteFolderScreen(
                viewModel = folderViewModel,
                folderId = folderId,
                onDeleted = {
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            "flashcardPlay/{folderId}",
            arguments = listOf(navArgument("folderId") { type = NavType.LongType })
        ) { backStackEntry ->

            val folderId = backStackEntry.arguments?.getLong("folderId") ?: error("FolderId missing")

            val flashcards by flashcardViewModel.getFolderFlashcards(folderId).collectAsState(initial = emptyList())

            FlashcardPlayScreen(
                flashcards = flashcards,
                viewModel = flashcardViewModel,
                onFinished = {flashcardViewModel.onFolderCompleted(currentUserId)
                    navController.navigate("enterFolder/$folderId")},
                onCancel = {navController.navigate("enterFolder/$folderId")}
            )
        }

        composable("user/{userId}",
            arguments = listOf(
                navArgument("userId"){type= NavType.LongType}
            )
        ){ backStackEntry ->
            val userId = backStackEntry.arguments?.getLong("userId") ?: 0L
            UserInfoScreen(userViewModel, userId )
        }

        composable("Shop"){
            val state by shopViewModel.storeObjectUiState.collectAsState()
            val userId = 1L

            val context = LocalContext.current

            LaunchedEffect(Unit) {
                userViewModel.message.collect { msg ->
                    Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                }
            }

            ShopComposable(
                storeObjects = state.storeObjects,
                userViewModel = userViewModel,
                userId = userId,
                onItemClick = {navController.navigate("Garden")}
            )
        }

        composable("Garden"){
            Garden(userViewModel = userViewModel)
        }

        composable("navBar"){
            NavBarContent(
                onClick = {index ->
                    when(index){
                        0 -> navController.navigate("folders")
                        1 -> navController.navigate("user/$currentUserId")
                        2 -> navController.navigate("")
                        3 -> navController.navigate("Shop")
                    }
                }
            )
        }
    }
}

