package com.example.lockinkashyabi.repo

import com.example.lockinkashyabi.model.ChallengeModel
import kotlinx.coroutines.flow.Flow

interface ChallengeRepo {
    fun today(): Long
    fun observeChallenges(): Flow<List<ChallengeModel>>
    suspend fun createChallenge(title: String, subtitle: String, totalDays: Int): Result<Unit>
    suspend fun logToday(challenge: ChallengeModel): Result<Unit>
    suspend fun failMissed(challenges: List<ChallengeModel>): Result<Unit>
    suspend fun deleteChallenge(id: String): Result<Unit>
}
