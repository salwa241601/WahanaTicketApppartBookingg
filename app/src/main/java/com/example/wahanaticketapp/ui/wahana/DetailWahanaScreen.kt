package com.example.wahanaticketapp.ui.wahana

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailWahanaScreen(
    wahana: Wahana,
    onBack: () -> Unit,
    onPesanTiket: (jumlah: Int, totalHarga: Int) -> Unit
) {
    var jumlahTiket by remember { mutableStateOf(1) }
    val totalHarga = jumlahTiket * wahana.harga

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Tombol kembali
        Button(onClick = onBack) { Text("Kembali") }

        Spacer(modifier = Modifier.height(16.dp))

        // Nama dan harga wahana
        Text(wahana.nama, style = MaterialTheme.typography.headlineMedium)
        Text("Harga tiket: Rp ${wahana.harga}", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(8.dp))

        // Deskripsi wahana
        Text(wahana.deskripsi ?: "Tidak ada deskripsi", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // Pilih jumlah tiket dengan tombol + / –
        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Button(onClick = { if (jumlahTiket > 1) jumlahTiket-- }) {
                Text("-")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text("Jumlah Tiket: $jumlahTiket", style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.width(16.dp))

            Button(onClick = { jumlahTiket++ }) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Total harga
        Text("Total Harga: Rp $totalHarga", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol pesan tiket
        Button(
            onClick = { onPesanTiket(jumlahTiket, totalHarga) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pesan Tiket")
        }
    }
}
