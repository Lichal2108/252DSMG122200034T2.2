# Art Space - Aplicación de Galería de Arte

## Descripción
Art Space es una aplicación móvil desarrollada en Android con Jetpack Compose que permite a los usuarios explorar una colección de obras de arte famosas. La aplicación presenta una interfaz intuitiva y moderna para navegar entre diferentes obras de arte.

## Características

### 🎨 Funcionalidades Principales
- **Galería de Arte**: Exhibe una colección de 5 obras de arte famosas
- **Navegación Intuitiva**: Botones "Anterior" y "Siguiente" para navegar entre obras
- **Información Detallada**: Muestra título, artista y año de cada obra
- **Diseño Adaptativo**: Optimizado para teléfonos y tablets

### 📱 Obras de Arte Incluidas
1. **La Noche Estrellada** - Vincent van Gogh (1889)
2. **La Mona Lisa** - Leonardo da Vinci (1503)
3. **El Grito** - Edvard Munch (1893)
4. **Guernica** - Pablo Picasso (1937)
5. **La Persistencia de la Memoria** - Salvador Dalí (1931)

### 🔧 Características Técnicas
- **Jetpack Compose**: UI moderna y declarativa
- **Material Design 3**: Diseño consistente con las pautas de Material Design
- **Diseño Completamente Adaptativo**: Implementa las mejores prácticas de Android para soporte de diferentes tamaños de pantalla
- **Clases de Tamaño de Android**: Sistema basado en las clases oficiales (Compact, Medium, Expanded)
- **BoxWithConstraints**: Utiliza restricciones de medición para layouts adaptativos
- **Layout Dinámico**: Cambio automático entre horizontal y vertical según el dispositivo
- **Breakpoints Responsivos**: Sistema de 3 niveles siguiendo las pautas de Android
- **Optimización de Orientación**: Mejor experiencia en landscape y portrait
- **Estado Reactivo**: Gestión de estado con `remember` y `mutableStateOf`
- **Accesibilidad**: Descripciones de contenido para lectores de pantalla

## Arquitectura

### Estructura del Proyecto
```
app/
├── src/main/java/com/example/a252dsmg122200034t2/
│   ├── MainActivity.kt          # Actividad principal
│   └── ui/theme/               # Temas y estilos
├── src/main/res/
│   ├── drawable/               # Recursos gráficos (obras de arte)
│   └── values/                 # Strings y colores
```

### Componentes Principales
- **ArtSpaceApp**: Componente principal que maneja el estado global
- **ArtworkImageSection**: Muestra la imagen de la obra de arte
- **ArtworkInfoSection**: Presenta la información de la obra
- **NavigationSection**: Controles de navegación entre obras

## Diseño Adaptativo

### Sistema de Breakpoints
- **Compact** (< 600dp): Teléfonos y dispositivos pequeños
- **Medium** (600dp - 840dp): Tablets pequeñas y pantallas medianas
- **Expanded** (> 840dp): Tablets grandes y pantallas de escritorio

### Adaptación Automática
- **Densidad de Pantalla**: Ajuste automático para ldpi, mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi
- **Orientación**: Cambio dinámico entre layouts vertical y horizontal
- **Proporción de Aspecto**: Optimización basada en la relación ancho/alto de la pantalla
- **Tamaños de Fuente**: Escalado automático según el tamaño de pantalla y densidad

### Layouts por Dispositivo

#### Teléfonos (Compact)
- Layout vertical optimizado para una mano
- Contenido centrado en la parte superior con scroll
- Imagen y información centrados verticalmente
- Botones de navegación fijos en la parte inferior
- Mejor aprovechamiento del espacio vertical

#### Tablets Medianas (Medium)
- Layout vertical para portrait
- Layout horizontal para landscape (si la proporción es > 1.3:1)
- Elementos de tamaño medio
- Mejor aprovechamiento del espacio

#### Tablets Grandes (Expanded)
- Layout horizontal preferido para landscape
- Elementos grandes y espaciados
- Imagen en columna izquierda, información en derecha
- Optimización para pantallas de escritorio

## Instalación y Uso

### Requisitos
- Android Studio Arctic Fox o superior
- Android SDK 24+
- Kotlin 1.8+

### Pasos de Instalación
1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Sincroniza las dependencias de Gradle
4. Ejecuta la aplicación en un dispositivo o emulador

### Uso
1. La aplicación se abre mostrando la primera obra de arte
2. Usa los botones "Anterior" y "Siguiente" para navegar
3. El indicador muestra la posición actual (ej: "1 de 5")
4. La navegación es circular (después de la última obra vuelve a la primera)

## Tecnologías Utilizadas

- **Jetpack Compose**: Framework de UI moderno
- **Material Design 3**: Sistema de diseño de Google
- **Kotlin**: Lenguaje de programación
- **Android SDK**: Plataforma de desarrollo móvil

## Desarrollado siguiendo
Este proyecto fue desarrollado siguiendo las instrucciones del [Codelab de Art Space](https://developer.android.com/codelabs/basic-android-kotlin-compose-art-space) de Android Developers y las mejores prácticas de [Compatibilidad con diferentes tamaños de pantalla](https://developer.android.com/develop/ui/compose/layouts/adaptive/support-different-display-sizes?hl=es-419), implementando todas las características requeridas y agregando mejoras adicionales para la experiencia del usuario.

### Mejoras Implementadas
- **Sistema de Clases de Tamaño**: Implementación de las clases oficiales de Android (Compact, Medium, Expanded)
- **BoxWithConstraints**: Uso de restricciones de medición para layouts completamente adaptativos
- **Layouts Canónicos**: Implementación de layouts que se adaptan automáticamente al espacio disponible
- **Detección Inteligente de Orientación**: Cambio automático entre layouts vertical y horizontal
- **Dimensiones Adaptativas**: Sistema de dimensiones que se ajusta según el tamaño de pantalla

## Contribuciones
Este es un proyecto educativo desarrollado como parte del aprendizaje de Android con Jetpack Compose. Las contribuciones son bienvenidas para mejorar la funcionalidad y el diseño.

## Licencia
Este proyecto es de código abierto y está disponible bajo la licencia MIT.
