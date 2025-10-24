package com.example.appquiz // <-- Pastikan ini ada

import com.google.firebase.firestore.DocumentId

data class Task( // <-- Pastikan namanya "Task"
    @DocumentId
    val id: String = "",
    val namaKegiatan: String = "",
    val tanggalWaktu: String = "",
    val sudahSelesai: Boolean = false
)