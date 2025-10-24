package com.example.appquiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.ktx.toObjects
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    // Dapatkan instance Firestore
    private val db = Firebase.firestore

    // StateFlow untuk menampung daftar tugas secara real-time
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks = _tasks.asStateFlow()

    init {
        // Panggil fungsi ini saat ViewModel pertama kali dibuat
        fetchTasks()
    }

    // Fungsi untuk mengambil data dari Firestore secara real-time
    private fun fetchTasks() {
        // "tasks" adalah nama collection Anda di Firestore
        db.collection("tasks")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    // Handle error
                    return@addSnapshotListener
                }

                if (snapshots != null) {
                    // Konversi dokumen snapshot ke List<Task>
                    _tasks.value = snapshots.toObjects()
                }
            }
    }

    // Fungsi untuk mengupdate status checkbox (Requirement #3)
    fun updateTaskStatus(task: Task, isDone: Boolean) {
        viewModelScope.launch {
            db.collection("tasks")
                .document(task.id)
                .update("sudahSelesai", isDone)
            // Anda bisa tambahkan .addOnSuccessListener dan .addOnFailureListener di sini
        }
    }

    // (Opsional) Fungsi untuk menambah tugas baru
    fun addTask(nama: String, waktu: String) {
        val newTask = Task(
            namaKegiatan = nama,
            tanggalWaktu = waktu,
            sudahSelesai = false
        )
        viewModelScope.launch {
            db.collection("tasks").add(newTask)
        }
    }
}