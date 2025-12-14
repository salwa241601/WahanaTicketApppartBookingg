package com.example.wahanaticketapp.ui.wahana

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WahanaListScreen(
    onBack: () -> Unit,
    onClickItem: (Wahana) -> Unit
) {
    val wahanaList = listOf(
        Wahana(1, "Roller Coaster", 50000, "Wahana seru dengan kecepatan tinggi."),
        Wahana(2, "Bianglala", 30000, "Nikmati pemandangan dari ketinggian."),
        Wahana(3, "Rumah Hantu", 40000, "Sensasi menegangkan untuk semua umur.")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Button(onClick = onBack, modifier = Modifier.padding(16.dp)) {
            Text("Kembali")
        }

        LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            items(wahanaList) { wahana ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clickable { onClickItem(wahana) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(wahana.nama, style = MaterialTheme.typography.titleMedium)
                        Text("Harga: Rp ${wahana.harga}")
                    }
                }
            }
        }
    }
}
