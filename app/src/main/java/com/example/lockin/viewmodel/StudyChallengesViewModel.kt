package com.example.lockinkashyabi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lockinkashyabi.model.ChallengeModel
import com.example.lockinkashyabi.model.ChallengeStatus
import com.example.lockinkashyabi.repo.ChallengeRepo
import com.example.lockinkashyabi.repo.ChallengeRepoImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StudyChallengesUiState(
    val loading: Boolean = true,
    val active: List<ChallengeModel> = emptyList(),
    val finished: List<ChallengeModel> = emptyList(),
    val todayEpochDay: Long = 0L,
    val errorMessage: String? = null,
    val showCreate: Boolean = false,
    val newTitle: String = "",
    val newSubtitle: String = "",
    val newDays: String = "7",
    val titleError: String? = null,
    val daysError: String? = null,
    val saving: Boolean = false
)

class StudyChallengesViewModel(
    val repo: ChallengeRepo = ChallengeRepoImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(StudyChallengesUiState(todayEpochDay = repo.today()))
    val uiState: StateFlow<StudyChallengesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repo.observeChallenges()
                .catch { e ->
                    _uiState.update { it.copy(loading = false, errorMessage = e.localizedMessage) }
                }
                .collect { list ->
                    repo.failMissed(list)
                    _uiState.update {
                        it.copy(
                            loading = false,
                            todayEpochDay = repo.today(),
                            active = list.filter { c -> c.statusEnum == ChallengeStatus.ACTIVE && !c.hasMissedDay(repo.today()) },
                            finished = list.filter { c -> c.statusEnum != ChallengeStatus.ACTIVE || c.hasMissedDay(repo.today()) }
                        )
                    }
                }
        }
    }

    fun openCreate() = _uiState.update {
        it.copy(showCreate = true, newTitle = "", newSubtitle = "", newDays = "7", titleError = null, daysError = null)
    }

    fun closeCreate() = _uiState.update { it.copy(showCreate = false) }
    fun onTitleChange(v: String) = _uiState.update { it.copy(newTitle = v, titleError = null) }
    fun onSubtitleChange(v: String) = _uiState.update { it.copy(newSubtitle = v) }
    fun onDaysChange(v: String) = _uiState.update { it.copy(newDays = v.filter(Char::isDigit).take(3), daysError = null) }

    fun createChallenge() {
        val s = _uiState.value
        val days = s.newDays.toIntOrNull()
        val titleError = if (s.newTitle.isBlank()) "Give your challenge a name" else null
        val daysError = if (days == null || days !in 1..365) "Enter 1 to 365 days" else null
        if (titleError != null || daysError != null) {
            _uiState.update { it.copy(titleError = titleError, daysError = daysError) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(saving = true) }
            repo.createChallenge(s.newTitle, s.newSubtitle, days!!)
                .onSuccess { _uiState.update { it.copy(saving = false, showCreate = false) } }
                .onFailure { e -> _uiState.update { it.copy(saving = false, errorMessage = e.message) } }
        }
    }

    fun logToday(challenge: ChallengeModel) {
        viewModelScope.launch {
            repo.logToday(challenge).onFailure { e ->
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun delete(challenge: ChallengeModel) {
        viewModelScope.launch {
            repo.deleteChallenge(challenge.id).onFailure { e ->
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun dismissError() = _uiState.update { it.copy(errorMessage = null) }
}
