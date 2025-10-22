package com.example.a252dsmg122200034t2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a252dsmg122200034t2.ui.theme._252DSMG122200034T2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _252DSMG122200034T2Theme {
                ArtSpaceApp()
            }
        }
    }
}

// Clase de datos para las obras de arte
data class Artwork(
    val title: String,
    val artist: String,
    val year: String,
    val imageResource: Int
)

// Lista de obras de arte
private val artworks = listOf(
    Artwork(
        title = "La Noche Estrellada",
        artist = "Vincent van Gogh",
        year = "1889",
        imageResource = R.drawable.starry_night
    ),
    Artwork(
        title = "La Mona Lisa",
        artist = "Leonardo da Vinci",
        year = "1503",
        imageResource = R.drawable.mona_lisa
    ),
    Artwork(
        title = "El Grito",
        artist = "Edvard Munch",
        year = "1893",
        imageResource = R.drawable.the_scream
    ),
    Artwork(
        title = "Guernica",
        artist = "Pablo Picasso",
        year = "1937",
        imageResource = R.drawable.guernica
    ),
    Artwork(
        title = "La Persistencia de la Memoria",
        artist = "Salvador Dalí",
        year = "1931",
        imageResource = R.drawable.persistence_memory
    )
)

// Enum para diferentes tamaños de pantalla basado en las clases de tamaño de Android
enum class ScreenSize {
    COMPACT,    // < 600dp (teléfonos)
    MEDIUM,     // 600dp - 840dp (tablets pequeñas)
    EXPANDED    // > 840dp (tablets grandes y pantallas de escritorio)
}

// Función para determinar el tamaño de pantalla usando las clases de tamaño de Android
@Composable
fun getScreenSize(): ScreenSize {
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val screenHeightDp = configuration.screenHeightDp
    
    // Usar la dimensión más pequeña para determinar la clase de tamaño
    val smallestScreenWidthDp = minOf(screenWidthDp, screenHeightDp)
    
    return when {
        smallestScreenWidthDp < 600 -> ScreenSize.COMPACT
        smallestScreenWidthDp < 840 -> ScreenSize.MEDIUM
        else -> ScreenSize.EXPANDED
    }
}

// Función para determinar si usar layout horizontal
@Composable
fun shouldUseHorizontalLayout(): Boolean {
    val configuration = LocalConfiguration.current
    val screenSize = getScreenSize()
    
    // Solo usar layout horizontal en tablets y pantallas grandes en landscape
    return screenSize != ScreenSize.COMPACT && 
           configuration.screenWidthDp > configuration.screenHeightDp &&
           configuration.screenWidthDp > 600
}

// Función para obtener dimensiones adaptativas
@Composable
fun getAdaptiveDimensions(screenSize: ScreenSize): AdaptiveDimensions {
    return when (screenSize) {
        ScreenSize.COMPACT -> AdaptiveDimensions(
            padding = 16.dp,
            imageHeight = 300.dp,
            titleFontSize = 20.sp,
            subtitleFontSize = 14.sp,
            buttonFontSize = 14.sp,
            indicatorFontSize = 12.sp,
            spacing = 16.dp
        )
        ScreenSize.MEDIUM -> AdaptiveDimensions(
            padding = 24.dp,
            imageHeight = 400.dp,
            titleFontSize = 24.sp,
            subtitleFontSize = 16.sp,
            buttonFontSize = 16.sp,
            indicatorFontSize = 14.sp,
            spacing = 20.dp
        )
        ScreenSize.EXPANDED -> AdaptiveDimensions(
            padding = 32.dp,
            imageHeight = 500.dp,
            titleFontSize = 28.sp,
            subtitleFontSize = 18.sp,
            buttonFontSize = 18.sp,
            indicatorFontSize = 16.sp,
            spacing = 24.dp
        )
    }
}

// Clase de datos para dimensiones adaptativas
data class AdaptiveDimensions(
    val padding: Dp,
    val imageHeight: Dp,
    val titleFontSize: TextUnit,
    val subtitleFontSize: TextUnit,
    val buttonFontSize: TextUnit,
    val indicatorFontSize: TextUnit,
    val spacing: Dp
)

@Composable
fun ArtSpaceApp() {
    var currentArtworkIndex by remember { mutableIntStateOf(0) }
    val screenSize = getScreenSize()
    val dimensions = getAdaptiveDimensions(screenSize)
    val useHorizontalLayout = shouldUseHorizontalLayout()
    
    // Función para navegar a la siguiente obra
    val onNextClick = {
        currentArtworkIndex = if (currentArtworkIndex < artworks.size - 1) {
            currentArtworkIndex + 1
        } else {
            0
        }
    }
    
    // Función para navegar a la obra anterior
    val onPreviousClick = {
        currentArtworkIndex = if (currentArtworkIndex > 0) {
            currentArtworkIndex - 1
        } else {
            artworks.size - 1
        }
    }
    
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        // Usar las restricciones para cálculos adaptativos
        val availableHeight = maxHeight
        val availableWidth = maxWidth
        val isVeryWideScreen = availableWidth > availableHeight * 1.5f
        
        if (useHorizontalLayout) {
            // Layout horizontal para tablets en landscape
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(dimensions.padding),
                horizontalArrangement = Arrangement.spacedBy(dimensions.spacing)
            ) {
                // Columna izquierda: Imagen de la obra
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    ArtworkImageSection(
                        artwork = artworks[currentArtworkIndex],
                        dimensions = dimensions,
                        maxHeight = if (isVeryWideScreen) availableHeight * 0.8f else availableHeight * 0.7f
                    )
                }
                
                // Columna derecha: Información y navegación
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(dimensions.spacing)
                ) {
                    Spacer(modifier = Modifier.height(dimensions.spacing))
                    
                    ArtworkInfoSection(
                        artwork = artworks[currentArtworkIndex],
                        dimensions = dimensions
                    )
                    
                    Spacer(modifier = Modifier.weight(1f))
                    
                    NavigationSection(
                        currentIndex = currentArtworkIndex,
                        totalArtworks = artworks.size,
                        onPreviousClick = onPreviousClick,
                        onNextClick = onNextClick,
                        dimensions = dimensions
                    )
                    
                    Spacer(modifier = Modifier.height(dimensions.spacing))
                }
            }
        } else {
            // Layout vertical para teléfonos y tablets en portrait
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(dimensions.padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Contenido centrado en la parte superior
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ArtworkImageSection(
                        artwork = artworks[currentArtworkIndex],
                        dimensions = dimensions,
                        maxHeight = if (availableHeight > 800.dp) {
                            availableHeight * 0.6f // Pantallas altas: 60%
                        } else {
                            availableHeight * 0.5f // Pantallas más pequeñas: 50%
                        }
                    )
                    
                    Spacer(modifier = Modifier.height(dimensions.spacing))
                    
                    ArtworkInfoSection(
                        artwork = artworks[currentArtworkIndex],
                        dimensions = dimensions
                    )
                }
                
                // Botones de navegación en la parte baja
                NavigationSection(
                    currentIndex = currentArtworkIndex,
                    totalArtworks = artworks.size,
                    onPreviousClick = onPreviousClick,
                    onNextClick = onNextClick,
                    dimensions = dimensions
                )
            }
        }
    }
}

@Composable
fun ArtworkImageSection(
    artwork: Artwork, 
    dimensions: AdaptiveDimensions,
    maxHeight: Dp
) {
    // Calcular altura adaptativa basada en el espacio disponible
    val imageHeight = minOf(
        dimensions.imageHeight,
        maxHeight * 0.6f // Máximo 60% de la altura de pantalla
    )
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(imageHeight)
            .shadow(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Image(
            painter = painterResource(id = artwork.imageResource),
            contentDescription = artwork.title,
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensions.padding),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun ArtworkInfoSection(
    artwork: Artwork, 
    dimensions: AdaptiveDimensions
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(dimensions.padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = artwork.title,
                fontSize = dimensions.titleFontSize,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(dimensions.spacing / 2))
            
            Text(
                text = "${artwork.artist} (${artwork.year})",
                fontSize = dimensions.subtitleFontSize,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun NavigationSection(
    currentIndex: Int,
    totalArtworks: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    dimensions: AdaptiveDimensions
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(dimensions.spacing)
    ) {
        // Indicador de posición
        Text(
            text = "${currentIndex + 1} de $totalArtworks",
            fontSize = dimensions.indicatorFontSize,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = onPreviousClick,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    stringResource(R.string.previous),
                    fontSize = dimensions.buttonFontSize
                )
            }
            
            Spacer(modifier = Modifier.width(dimensions.spacing))
            
            Button(
                onClick = onNextClick,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    stringResource(R.string.next),
                    fontSize = dimensions.buttonFontSize
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceAppPreview() {
    _252DSMG122200034T2Theme {
        ArtSpaceApp()
    }
}