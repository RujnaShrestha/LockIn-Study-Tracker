package com.example.lockin.repo

import com.example.lockin.model.GoalModel

interface GoalRepo {
    fun observeGoal(onData: (GoalModel) -> Unit, onError: (String) -> Unit): () -> Unit
    fun saveGoal(goal: GoalModel, onSuccess: () -> Unit, onError: (String) -> Unit)
}