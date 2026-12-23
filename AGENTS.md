# AGENTS.md

## Proyecto
- **Aplicación**: tivi track — seguimiento de películas y series vistas y pendientes.
- **Paquete**: `com.tivitrack.ds`
- **Documento rector**: [GENERAL.md](./GENERAL.md). Ante cualquier duda de alcance, versiones o reglas, prevalece GENERAL.md.
- **Compatibilidad**: Android 10 / API 29 en adelante (`minSdk 29`, `targetSdk 37`, `compileSdk 37.1`).

## Stack
- Kotlin 2.5.0 con Kotlin integrado de AGP 9.4.1 (no aplicar `org.jetbrains.kotlin.android`).
- Gradle 9.8.1 mediante Wrapper; JDK 21 (Temurin).
- Jetpack Compose (BOM 2026.12.00), Material 3 Expressive (`material3` 1.5.0), Navigation Compose 2.10.2 con rutas type-safe.
- Room 2.8.5 con KSP 2.3.16, DataStore Preferences 1.3.0.
- Retrofit 3.0.0, OkHttp 5.5.1 (BOM), kotlinx-serialization-json 1.13.0.
- Coil 3.7.0.
- Tematización oscura por defecto y fuente Inter en toda la tipografía.

## Estructura
Módulo Gradle único `:app`, organizado por paquetes bajo `app/src/main/java/com/tivitrack/sq/`:

- `ui/home`, `ui/search`, `ui/details`, `ui/library`, `ui/settings`, `ui/welcome`: una carpeta por pantalla.
- `ui/theme`, `ui/components`.
- `domain/model`.
- `data/local`, `data/remote`, `data/repository`.
- `di` (`AppContainer`), `navigation`.

Arquitectura MVVM con flujo unidireccional: UI → ViewModel (`StateFlow`) → repositorio → fuentes de datos. Inyección de dependencias manual con `AppContainer`.

## Convenciones
- Código limpio: sin variables, funciones ni imports sin utilizar.
- Accesibilidad como pilar: áreas táctiles mínimas de 48 dp, contraste alto, soporte de escalado de texto.
- Evitar pantallas de carga; usar esqueletos animados del mismo estilo en todas las pantallas.
- Mantener consistencia visual entre pantallas y componentes.
- Las pruebas unitarias de cada módulo se ejecutan durante el desarrollo; la batería completa al cerrar cada pantalla. Las pruebas instrumentadas se ejecutan por adb en los dispositivos disponibles (Motorola Edge 70 Fusion como principal).
- Versionado de desarrollo: `1.0.0-dev{n}` con `versionCode = 10000 + n`. El release `1.0.0` reservará un `versionCode` superior a cualquier dev (19999) para poder instalarse sobre una build de desarrollo.
- Las claves `TMDB_READ_ACCESS_TOKEN`, `TMDB_API_KEY` y `TVDB_API_KEY` se leen de `local.properties` (ignorado por Git) y se exponen en `BuildConfig`. No subir claves al repositorio.
- Operaciones de GitHub solo cuando lo indique el usuario.

## Comandos
```powershell
.\gradlew.bat :app:assembleDebug        # APK de desarrollo
.\gradlew.bat :app:testDebugUnitTest    # pruebas unitarias JVM/Robolectric
.\gradlew.bat :app:lintDebug            # análisis estático
.\gradlew.bat :app:connectedDebugAndroidTest  # pruebas instrumentadas por adb
```

## Estado actual
- Fase 0 (configuración inicial) completada: estructura, catálogo de versiones, tema base oscuro con Inter, splash, Auto Backup, Gradle Wrapper y pruebas de humo. Reporte en `reports/fase-00-configuracion-inicial.md`.
- `MainActivity` provisional con splash, edge-to-edge y texto de marcador.
- Claves de API y `GITHUB_REPO_URL` configuradas en `local.properties` (no versionado).
- Pendiente: recibir las especificaciones `.md` de las seis pantallas para la Fase 1, en el orden inicio, búsqueda, detalles, biblioteca, ajustes y bienvenida.
