package com.example.appquiz

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskItem(
    task: Task,
    onCheckedChange: (Boolean) -> Unit // Callback untuk update ViewModel
) {
    // Requirement #4: Menggunakan Card
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Requirement #3: Checkbox
            Checkbox(
                checked = task.sudahSelesai,
                onCheckedChange = onCheckedChange // Memanggil fungsi dari ViewModel
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f) // Agar teks mengambil sisa ruang
            ) {
                // Requirement #1: Nama Kegiatan
                Text(
                    text = task.namaKegiatan,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Requirement #2: Tanggal Kegiatan
                Text(
                    text = task.tanggalWaktu,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}