package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumData
import com.example.model.BookLevel
import com.example.model.UnitTopic
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "FamilyFriendsVM"

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Success(val responseText: String) : AiUiState
    data class Error(val message: String) : AiUiState
}

class FamilyFriendsViewModel : ViewModel() {

    private val _levels = MutableStateFlow<List<BookLevel>>(CurriculumData.allLevels)
    val levels: StateFlow<List<BookLevel>> = _levels.asStateFlow()

    private val _selectedLevel = MutableStateFlow<BookLevel>(CurriculumData.level1)
    val selectedLevel: StateFlow<BookLevel> = _selectedLevel.asStateFlow()

    private val _selectedUnit = MutableStateFlow<UnitTopic?>(null)
    val selectedUnit: StateFlow<UnitTopic?> = _selectedUnit.asStateFlow()

    // Quiz game state
    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()

    private val _stars = MutableStateFlow(15) // Starting stars reward
    val stars: StateFlow<Int> = _stars.asStateFlow()

    private val _selectedAnswerIndex = MutableStateFlow<Int?>(null)
    val selectedAnswerIndex: StateFlow<Int?> = _selectedAnswerIndex.asStateFlow()

    private val _isAnswerSubmitted = MutableStateFlow(false)
    val isAnswerSubmitted: StateFlow<Boolean> = _isAnswerSubmitted.asStateFlow()

    private val _quizCompleted = MutableStateFlow(false)
    val quizCompleted: StateFlow<Boolean> = _quizCompleted.asStateFlow()

    // AI Tutor state
    private val _aiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiState: StateFlow<AiUiState> = _aiState.asStateFlow()

    private val aiModel by lazy {
        Firebase.ai.generativeModel("gemini-3.8-flash")
    }

    fun selectLevel(level: BookLevel) {
        _selectedLevel.value = level
        _selectedUnit.value = null
    }

    fun selectUnit(unit: UnitTopic) {
        _selectedUnit.value = unit
        _currentQuestionIndex.value = 0
        _score.value = 0
        _selectedAnswerIndex.value = null
        _isAnswerSubmitted.value = false
        _quizCompleted.value = false
    }

    fun submitAnswer(optionIndex: Int) {
        if (_isAnswerSubmitted.value) return
        _selectedAnswerIndex.value = optionIndex
        _isAnswerSubmitted.value = true

        val unit = _selectedUnit.value ?: return
        val qIndex = _currentQuestionIndex.value
        if (qIndex < unit.questions.size) {
            val question = unit.questions[qIndex]
            if (optionIndex == question.correctIndex) {
                _score.value = _score.value + 1
                _stars.value = _stars.value + 3 // 3 stars per correct click
            }
        }
    }

    fun nextQuestion() {
        val unit = _selectedUnit.value ?: return
        val nextIdx = _currentQuestionIndex.value + 1
        if (nextIdx < unit.questions.size) {
            _currentQuestionIndex.value = nextIdx
            _selectedAnswerIndex.value = null
            _isAnswerSubmitted.value = false
        } else {
            _quizCompleted.value = true
        }
    }

    fun resetQuiz() {
        _currentQuestionIndex.value = 0
        _score.value = 0
        _selectedAnswerIndex.value = null
        _isAnswerSubmitted.value = false
        _quizCompleted.value = false
    }

    fun askAiTutor(prompt: String) {
        viewModelScope.launch {
            _aiState.value = AiUiState.Loading
            try {
                val fullPrompt = "You are a friendly, encouraging English teacher for kids learning from Oxford Family and Friends textbooks. Answer this question or give practice sentences in a warm, kid-friendly way with emojis: $prompt"
                val response = withTimeout(60_000L) {
                    aiModel.generateContent(fullPrompt)
                }
                val text = response.text
                if (!text.isNullOrBlank()) {
                    _aiState.value = AiUiState.Success(text)
                } else {
                    _aiState.value = AiUiState.Error("AI returned an empty response.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI request timed out", e)
                _aiState.value = AiUiState.Error("Request timed out after 60 seconds.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI generation failed", e)
                _aiState.value = AiUiState.Error(e.localizedMessage ?: "Failed to connect to AI Tutor.")
            }
        }
    }

    fun generateAiQuizForUnit(unitTitle: String) {
        viewModelScope.launch {
            _aiState.value = AiUiState.Loading
            try {
                val prompt = "Create 3 fun multiple-choice English vocabulary questions for kids based on Family and Friends textbook topic: '$unitTitle'. Format each question clearly with question text, 4 options (A, B, C, D), and the correct answer."
                val response = withTimeout(60_000L) {
                    aiModel.generateContent(prompt)
                }
                val text = response.text
                if (!text.isNullOrBlank()) {
                    _aiState.value = AiUiState.Success(text)
                } else {
                    _aiState.value = AiUiState.Error("No questions generated.")
                }
            } catch (e: TimeoutCancellationException) {
                _aiState.value = AiUiState.Error("Quiz generation timed out.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _aiState.value = AiUiState.Error(e.localizedMessage ?: "Failed to generate AI quiz.")
            }
        }
    }
}
