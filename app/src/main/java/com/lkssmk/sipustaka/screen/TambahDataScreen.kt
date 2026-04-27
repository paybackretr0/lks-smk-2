package com.lkssmk.sipustaka.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lkssmk.sipustaka.viewmodel.KategoriViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun TambahDataScreen(
    viewModel: KategoriViewModel = viewModel()
) {
    var idKategori by remember { mutableStateOf("") }
    var namaKategori by remember { mutableStateOf("") }
    var showSuccess by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(text = "Tambah Data Kategori", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        // Futuristic filled text fields
        TextField(
            value = idKategori,
            onValueChange = { idKategori = it },
            label = { Text("ID Kategori") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.textFieldColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = namaKategori,
            onValueChange = { namaKategori = it },
            label = { Text("Nama Kategori") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.textFieldColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // feedback / success message
        AnimatedVisibility(visible = showSuccess, enter = fadeIn()) {
            Text(
                text = "Berhasil menyimpan kategori",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Push button to bottom
        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                if (idKategori.isNotBlank() && namaKategori.isNotBlank()) {
                    viewModel.tambahKategori(idKategori = idKategori, namaKategori = namaKategori)
                    // show temporary success hint
                    showSuccess = true
                    scope.launch {
                        delay(1500)
                        showSuccess = false
                    }
                    idKategori = ""
                    namaKategori = ""
                } else {
                    // simple inline validation: could be extended
                    showSuccess = false
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Simpan")
        }
    }
}