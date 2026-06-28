package com.example.coconotebook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coconotebook.ui.theme.COCONotebookTheme
import config.RetrofitClient
import kotlinx.coroutines.launch
import request.NoteRequest

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                InsertNoteScreen()
            }
        }
    }
}

@Composable
fun InsertNoteScreen() {
    val snackbarHostState = remember { SnackbarHostState() }

    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var color by remember { mutableStateOf("AMARILLO") }
    var mensaje by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val colores = listOf("AMARILLO", "ROJO", "MORADO", "AZUL")

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Nueva nota",
                style = MaterialTheme.typography.titleLarge
            )
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Titulo") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4
            )

            Text("Color")

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                colores.forEach { item ->
                    FilterChip(
                        selected = color == item,
                        onClick = { color = item },
                        label = { Text(item) }
                    )
                }
            }

            Button(
                onClick = {
                    scope.launch {
                        try {
                            val note = NoteRequest(
                                user = "Adri",
                                titulo = titulo,
                                descripcion = descripcion,
                                color = color
                            )

                            val response = RetrofitClient.noteApi.insertNote(note)

                            println("Respuesta API: $response")

                            if (response.isSuccessful) {
                                snackbarHostState.showSnackbar("Nota guardada exitosamente")
                            } else {
                                snackbarHostState.showSnackbar(response.code().toString())
                            }
                        } catch (ex: Exception) {
                            snackbarHostState.showSnackbar("Error: ${ex.message}")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
            if (mensaje.isNotBlank()) {
                Text(
                    text = mensaje,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = titulo.ifBlank { "Titulo de ejemplo" },
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = descripcion.ifBlank { "Descripción de la nota" }
                    )
                    Text(text = "Color: $color")
                }
            }
        }
    }
}

    @Preview(showBackground = true)
    @Composable
    fun InsertNoteScreenPreview() {
        MaterialTheme {
            InsertNoteScreen()


        }
    }

