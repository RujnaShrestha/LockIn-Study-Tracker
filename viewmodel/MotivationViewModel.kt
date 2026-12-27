package com.example.lockin_safalta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import com.example.lockin_safalta.model.MotivationModel
import com.example.lockin_safalta.repo.MotivationRepo
import com.example.lockin_safalta.repo.MotivationRepoImpl

class MotivationViewModel : ViewModel() {

    private val repo: MotivationRepo = MotivationRepoImpl()

    var motivations = mutableStateOf<List<MotivationModel>>(emptyList())
        private set

    var isLoading = mutableStateOf(false)
        private set

    var message = mutableStateOf("")
        private set

    init {
        loadMotivations()
    }

    fun loadMotivations() {
        isLoading.value = true

        repo.getAllMotivations { list ->
            motivations.value = list
            isLoading.value = false
        }
    }

    fun addMotivation(motivation: MotivationModel) {
        repo.addMotivation(motivation) { success, msg ->
            message.value = msg

            if (success) {
                loadMotivations()
            }
        }
    }

    fun updateMotivation(motivation: MotivationModel) {
        repo.updateMotivation(motivation) { success, msg ->
            message.value = msg

            if (success) {
                loadMotivations()
            }
        }
    }

    fun deleteMotivation(id: String) {
        repo.deleteMotivation(id) { success, msg ->
            message.value = msg

            if (success) {
                loadMotivations()
            }
        }
    }
}