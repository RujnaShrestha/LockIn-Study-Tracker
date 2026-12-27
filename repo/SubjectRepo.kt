package com.example.lockin.repo

import com.example.lockin.model.SubjectModel

interface SubjectRepo {

    fun observeSubjects(onData: (List<SubjectModel>) -> Unit, onError: (String) -> Unit): () -> Unit

    fun addSubject(subject: SubjectModel, onError: (String) -> Unit)
    fun renameSubject(id: String, newName: String, onError: (String) -> Unit)
    fun deleteSubject(id: String, onError: (String) -> Unit)
    fun saveOrder(orderedIds: List<String>, onError: (String) -> Unit)
}