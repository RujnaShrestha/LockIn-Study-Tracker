package com.example.lockin.repo

import com.example.lockin.model.SessionHistoryModel

interface SessionHistoryRepo {
    fun observeSessions(onData: (List<SessionHistoryModel>) -> Unit, onError: (String) -> Unit): () -> Unit
    fun addSession(session: SessionHistoryModel, onError: (String) -> Unit)
}