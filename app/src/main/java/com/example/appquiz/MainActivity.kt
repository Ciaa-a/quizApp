package com.example.appquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.appquiz.ui.theme.AppquizTheme

class MainActivity : ComponentActivity() {

    // Inisialisasi ViewModel
    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppquizTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TaskListScreen(viewModel = taskViewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsState()

    var newActivityName by remember { mutableStateOf("") }
    var newActivityTime by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Kegiatan Budi") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            // Form untuk menambah data baru
            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = newActivityName,
                    onValueChange = { newActivityName = it },
                    label = { Text("Nama Kegiatan Baru") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = newActivityTime,
                    onValueChange = { newActivityTime = it },
                    label = { Text("Waktu (dd:mm:yyyy – HH:mm)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Tombol Tambah Tugas (warna pink soft)
                Button(
                    onClick = {
                        if (newActivityName.isNotBlank() && newActivityTime.isNotBlank()) {
                            viewModel.addTask(newActivityName, newActivityTime)
                            newActivityName = ""
                            newActivityTime = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF8BBD0), // 🌸 Pink soft
                        contentColor = Color.White
                    )
                ) {
                    Text("Tambah Tugas")
                }
            }

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            // Daftar tugas (LazyColumn)
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(tasks) { task ->
                    TaskItem(
                        task = task,
                        onCheckedChange = { isChecked ->
                            viewModel.updateTaskStatus(task, isChecked)
                        }
                    )
                }
            }
        }
    }
}
