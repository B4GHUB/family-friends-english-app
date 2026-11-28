package com.example

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.BookLevel
import com.example.model.UnitTopic
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.UnitListScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.FamilyFriendsViewModel
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

private const val TAG = "AppCheckInit"

fun configureAppCheck(context: Context, intent: Intent?) {
    try {
        if (FirebaseApp.getApps(context).isEmpty()) {
            FirebaseApp.initializeApp(context)
        }
        if (FirebaseApp.getApps(context).isNotEmpty()) {
            val app = FirebaseApp.getInstance()
            val firebaseAppCheck = FirebaseAppCheck.getInstance(app)
            firebaseAppCheck.installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "App Check DebugAppCheckProviderFactory installed successfully.")
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check (Non-fatal)", e)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        try {
            configureAppCheck(this, intent)
        } catch (e: Exception) {
            Log.e(TAG, "AppCheck config error", e)
        }

        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FamilyFriendsAppRoot()
                }
            }
        }
    }
}

sealed interface AppScreen {
    data object Home : AppScreen
    data object UnitList : AppScreen
    data object Quiz : AppScreen
    data object Flashcards : AppScreen
    data object AiTutor : AppScreen
}

@Composable
fun FamilyFriendsAppRoot(viewModel: FamilyFriendsViewModel = viewModel()) {
    var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.Home) }

    val levels by viewModel.levels.collectAsState()
    val selectedLevel by viewModel.selectedLevel.collectAsState()
    val selectedUnit by viewModel.selectedUnit.collectAsState()
    val currentQuestionIndex by viewModel.currentQuestionIndex.collectAsState()
    val score by viewModel.score.collectAsState()
    val stars by viewModel.stars.collectAsState()
    val selectedAnswerIndex by viewModel.selectedAnswerIndex.collectAsState()
    val isAnswerSubmitted by viewModel.isAnswerSubmitted.collectAsState()
    val quizCompleted by viewModel.quizCompleted.collectAsState()
    val aiState by viewModel.aiState.collectAsState()

    when (currentScreen) {
        is AppScreen.Home -> {
            HomeScreen(
                levels = levels,
                selectedLevel = selectedLevel,
                stars = stars,
                onLevelSelected = { viewModel.selectLevel(it) },
                onUnitClick = { currentScreen = AppScreen.UnitList },
                onFlashcardsClick = { currentScreen = AppScreen.Flashcards },
                onAiTutorClick = { currentScreen = AppScreen.AiTutor }
            )
        }
        is AppScreen.UnitList -> {
            BackHandler { currentScreen = AppScreen.Home }
            UnitListScreen(
                bookLevel = selectedLevel,
                onBackClick = { currentScreen = AppScreen.Home },
                onUnitSelected = { unit ->
                    viewModel.selectUnit(unit)
                    currentScreen = AppScreen.Quiz
                },
                onFlashcardsClick = { currentScreen = AppScreen.Flashcards }
            )
        }
        is AppScreen.Quiz -> {
            BackHandler { currentScreen = AppScreen.UnitList }
            selectedUnit?.let { unit ->
                QuizScreen(
                    unitTopic = unit,
                    currentQuestionIndex = currentQuestionIndex,
                    score = score,
                    stars = stars,
                    selectedAnswerIndex = selectedAnswerIndex,
                    isAnswerSubmitted = isAnswerSubmitted,
                    quizCompleted = quizCompleted,
                    onBackClick = { currentScreen = AppScreen.UnitList },
                    onOptionSelected = { idx -> viewModel.submitAnswer(idx) },
                    onNextQuestion = { viewModel.nextQuestion() },
                    onRestartQuiz = { viewModel.resetQuiz() },
                    onAiGenerateQuiz = {
                        viewModel.generateAiQuizForUnit(unit.title)
                        currentScreen = AppScreen.AiTutor
                    }
                )
            }
        }
        is AppScreen.Flashcards -> {
            BackHandler { currentScreen = AppScreen.Home }
            FlashcardsScreen(
                bookLevel = selectedLevel,
                onBackClick = { currentScreen = AppScreen.Home }
            )
        }
        is AppScreen.AiTutor -> {
            BackHandler { currentScreen = AppScreen.Home }
            AiTutorScreen(
                aiState = aiState,
                onBackClick = { currentScreen = AppScreen.Home },
                onAskAi = { prompt -> viewModel.askAiTutor(prompt) },
                onGenerateQuizClick = {
                    selectedUnit?.let {
                        viewModel.generateAiQuizForUnit(it.title)
                    } ?: run {
                        viewModel.generateAiQuizForUnit("Family and Friends Everyday English")
                    }
                }
            )
        }
    }
}
