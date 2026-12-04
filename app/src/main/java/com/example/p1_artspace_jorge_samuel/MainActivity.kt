/*
 * Participantes: Jorge Garre y Samuel Parra
 * Proyecto: P1_ArtSpace_Jorge_Samuel
 */

package com.example.p1_artspace_jorge_samuel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

data class Foto(
    val imagen: Int,
    val titulo: String,
    val anio: Int
)

private val ColoresClaro = lightColorScheme(
    primary = Color(0xFF0F4C81),
    onPrimary = Color.White,
    secondary = Color(0xFF00838F),
    background = Color(0xFFF7F8FA),
    surface = Color.White,
    onSurface = Color(0xFF14171A),
    outline = Color(0xFF1E5AA8)
)

private val ColoresOscuro = darkColorScheme(
    primary = Color(0xFF64B5F6),
    onPrimary = Color(0xFF0A1929),
    secondary = Color(0xFF4DD0E1),
    background = Color(0xFF101418),
    surface = Color(0xFF1A2027),
    onSurface = Color(0xFFECEFF1),
    outline = Color(0xFF90CAF9)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val colores = if (isSystemInDarkTheme()) ColoresOscuro else ColoresClaro
            MaterialTheme(colorScheme = colores) {
                GaleriaFotosApp()
            }
        }
    }
}

@Composable
fun GaleriaFotosApp() {
    val fotos = remember {
        listOf(
            Foto(R.drawable.kioto, "Recuerdos de Kioto", 2021),
            Foto(R.drawable.maldivas, "Aguas Cristalinas", 2022),
            Foto(R.drawable.dolomitas, "Italia", 2023),
            Foto(R.drawable.grancanon, "Amanecer en el Gran Cañón", 2020),
            Foto(R.drawable.santorini, "Santorini", 2024),
            Foto(R.drawable.aurora, "Auroras Boreales", 2025)
        )
    }

    var indice by rememberSaveable { mutableIntStateOf(0) }
    val fotoActual = fotos[indice]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 700.dp)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Barra de título
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
            ) {
                Text(
                    text = "GALERÍA JORGE Y SAMUEL",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp, horizontal = 8.dp)
                )
                HorizontalDivider(
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            // 2. Foto (se adapta al espacio disponible en móvil y tablet)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
            ) {
                Image(
                    painter = painterResource(fotoActual.imagen),
                    contentDescription = fotoActual.titulo,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                )
            }

            // 3. Título (año) y contador
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${fotoActual.titulo} (${fotoActual.anio})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Imagen ${indice + 1}/${fotos.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // 4. Botones de navegación
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    BotonNavegacion("Primera", Modifier.weight(1f)) {
                        indice = 0
                    }
                    BotonNavegacion("Anterior", Modifier.weight(1f)) {
                        indice = if (indice == 0) fotos.lastIndex else indice - 1
                    }
                    BotonNavegacion("Siguiente", Modifier.weight(1f)) {
                        indice = if (indice == fotos.lastIndex) 0 else indice + 1
                    }
                    BotonNavegacion("Última", Modifier.weight(1f)) {
                        indice = fotos.lastIndex
                    }
                }
            }
        }
    }
}

@Composable
fun BotonNavegacion(
    texto: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        contentPadding = PaddingValues(horizontal = 2.dp, vertical = 10.dp)
    ) {
        Text(
            text = texto,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1
        )
    }
}