package com.example.lockin.repo

import com.example.lockin.model.AdminUserModel
import com.example.lockin.model.SessionHistoryModel

interface AdminRepo {
    fun observeUsers(onData: (List<AdminUserModel>) -> Unit, onError: (String) -> Unit): () -> Unit
    fun observeAllSessions(
        onData: (Map<String, List<SessionHistoryModel>>) -> Unit,
        onError: (String) -> Unit
    ): () -> Unit
}