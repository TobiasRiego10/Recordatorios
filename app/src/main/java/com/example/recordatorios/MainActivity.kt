package com.example.recordatorios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recordatorios.ui.theme.RecordatoriosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RecordatoriosTheme {
                PantallaRecordatorios()
            }
        }
    }
}

@Composable
fun PantallaRecordatorios() {

    var estadoSeleccionado by remember {
        mutableStateOf<Estado?>(null)
    }

    var prioridadSeleccionada by remember {
        mutableStateOf<Prioridad?>(null)
    }

    val porEstado = estadoSeleccionado?.let {
        DatosSimulados.filtrarPorEstado(it)
    } ?: DatosSimulados.recordatorios

    val porPrioridad = prioridadSeleccionada?.let {
        DatosSimulados.filtrarPorPrioridad(it)
    } ?: DatosSimulados.recordatorios

    val recordatorios = porEstado.filter {
        it in porPrioridad
    }

    Scaffold { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1565C0)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Mis recordatorios",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Total: ${DatosSimulados.recordatorios.size}",
                            color = Color.White
                        )

                        Text(
                            text = "Pendientes: ${
                                DatosSimulados.filtrarPorEstado(
                                    Estado.Pendiente
                                ).size
                            }",
                            color = Color.White
                        )

                        Text(
                            text = "Categorias: ${DatosSimulados.categorias.size}",
                            color = Color.White
                        )
                    }
                }
            }

            item {
                Text(
                    "Filtrar por estado",
                    fontWeight = FontWeight.Bold
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = estadoSeleccionado == null,
                        onClick = { estadoSeleccionado = null },
                        label = { Text("Todos") }
                    )

                    FilterChip(
                        selected = estadoSeleccionado == Estado.Pendiente,
                        onClick = {
                            estadoSeleccionado = Estado.Pendiente
                        },
                        label = { Text("Pendientes") }
                    )

                    FilterChip(
                        selected = estadoSeleccionado == Estado.Completado,
                        onClick = {
                            estadoSeleccionado = Estado.Completado
                        },
                        label = { Text("Completados") }
                    )
                }
            }

            item {
                Text(
                    "Filtrar por prioridad",
                    fontWeight = FontWeight.Bold
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = prioridadSeleccionada == null,
                        onClick = { prioridadSeleccionada = null },
                        label = { Text("Todas") }
                    )

                    FilterChip(
                        selected = prioridadSeleccionada == Prioridad.Alta,
                        onClick = {
                            prioridadSeleccionada = Prioridad.Alta
                        },
                        label = { Text("Alta") }
                    )

                    FilterChip(
                        selected = prioridadSeleccionada == Prioridad.Media,
                        onClick = {
                            prioridadSeleccionada = Prioridad.Media
                        },
                        label = { Text("Media") }
                    )

                    FilterChip(
                        selected = prioridadSeleccionada == Prioridad.Baja,
                        onClick = {
                            prioridadSeleccionada = Prioridad.Baja
                        },
                        label = { Text("Baja") }
                    )
                }
            }

            item {
                Text(
                    text = "Tus tareas (${recordatorios.size})",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            if (recordatorios.isEmpty()) {
                item {
                    Text("No hay recordatorios para este filtro.")
                }
            }

            items(recordatorios) { recordatorio ->
                TarjetaRecordatorio(recordatorio)
            }
        }
    }
}

@Composable
fun TarjetaRecordatorio(recordatorio: Recordatorio) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = recordatorio.titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Categoria: ${recordatorio.categoria.nombre}",
                color = DatosSimulados.colores[recordatorio.categoria]
                    ?: Color.Gray
            )

            Text(
                text = "Prioridad: ${recordatorio.prioridad.nombre}"
            )

            Text(
                text = "Estado: ${recordatorio.estado.nombre}",
                color = if (recordatorio.estado == Estado.Completado)
                    Color(0xFF2E7D32)
                else
                    MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecordatoriosPreview() {
    RecordatoriosTheme {
        PantallaRecordatorios()
    }
}