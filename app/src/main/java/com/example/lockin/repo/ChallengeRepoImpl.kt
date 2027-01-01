package com.example.lockinkashyabi.repo

import com.example.lockinkashyabi.model.ChallengeModel
import com.example.lockinkashyabi.model.ChallengeStatus
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.time.LocalDate

class ChallengeRepoImpl(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) : ChallengeRepo {

    private fun collection(): CollectionReference {
        val uid = auth.currentUser?.uid ?: throw IllegalStateException("Please sign in first.")
        return db.collection("users").document(uid).collection("challenges")
    }

    override fun today(): Long = LocalDate.now().toEpochDay()

    override fun observeChallenges(): Flow<List<ChallengeModel>> = callbackFlow {
        if (auth.currentUser == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }
        val registration = collection()
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val items = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(ChallengeModel::class.java)?.copy(id = doc.id)
                }.orEmpty()
                trySend(items)
            }
        awaitClose { registration.remove() }
    }

    override suspend fun createChallenge(title: String, subtitle: String, totalDays: Int): Result<Unit> =
        safely {
            val ref = collection().document()
            val challenge = ChallengeModel(
                id = ref.id,
                title = title.trim(),
                subtitle = subtitle.trim(),
                totalDays = totalDays,
                startEpochDay = today(),
                createdAt = System.currentTimeMillis()
            )
            ref.set(challenge).await()
        }

    override suspend fun logToday(challenge: ChallengeModel): Result<Unit> = safely {
        val todayVal = today()
        if (challenge.statusEnum != ChallengeStatus.ACTIVE) return@safely
        if (challenge.isLoggedOn(todayVal)) return@safely

        val newCount = challenge.daysCompleted + 1
        val newStatus =
            if (newCount >= challenge.totalDays) ChallengeStatus.COMPLETED else ChallengeStatus.ACTIVE
        collection().document(challenge.id).update(
            mapOf(
                "daysCompleted" to newCount,
                "lastLoggedEpochDay" to todayVal,
                "status" to newStatus.name
            )
        ).await()
    }

    override suspend fun failMissed(challenges: List<ChallengeModel>): Result<Unit> = safely {
        val todayVal = today()
        val missed = challenges.filter { it.hasMissedDay(todayVal) }
        if (missed.isEmpty()) return@safely
        val batch = db.batch()
        missed.forEach {
            batch.update(collection().document(it.id), "status", ChallengeStatus.FAILED.name)
        }
        batch.commit().await()
    }

    override suspend fun deleteChallenge(id: String): Result<Unit> = safely {
        collection().document(id).delete().await()
    }

    private suspend fun safely(block: suspend () -> Unit): Result<Unit> = try {
        block()
        Result.success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(Exception(e.localizedMessage ?: "Something went wrong. Please try again."))
    }
}
