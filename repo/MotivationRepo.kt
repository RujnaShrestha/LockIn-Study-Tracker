package com.example.lockin_safalta.repo

import com.example.lockin_safalta.model.MotivationModel

interface MotivationRepo {

    fun addMotivation(
        motivation: MotivationModel,
        callback: (Boolean, String) -> Unit
    )

    fun getAllMotivations(
        callback: (List<MotivationModel>) -> Unit
    )

    fun updateMotivation(
        motivation: MotivationModel,
        callback: (Boolean, String) -> Unit
    )

    fun deleteMotivation(
        id: String,
        callback: (Boolean, String) -> Unit
    )
}