# Reporte — Fase 0: Configuración inicial

## Resumen

Se creó la estructura inicial completa del proyecto **tivi track** en un único módulo Gradle `:app`, con Gradle Wrapper 9.8.1, AGP 9.4.1, Kotlin 2.5.0 integrado, Jetpack Compose (BOM 2026.12.00), Material 3 Expressive, tema oscuro con tipografía Inter, splash screen, reglas de Auto Backup y la batería base de dependencias y pruebas definida en GENERAL.md. El paquete del proyecto quedó en **`com.tivitrack.ds`** tras el ajuste solicitado en la revisión inicial.

Fecha: 2026-12-23.

## Alcance implementado

- **Gradle y build**:
  - Gradle Wrapper 9.8.1 generado a partir de la distribución cacheada en el equipo.
  - Catálogo de versiones `gradle/libs.versions.toml` con todas las dependencias y plugins del stack.
  - Módulo `:app` con el nuevo DSL de AGP 9: `namespace`/`applicationId` `com.tivitrack.ds`, `compileSdk 37.1` (`minorApiLevel = 1`), `minSdk 29`, `targetSdk 37`, Java/Kotlin 21.
  - Kotlin integrado de AGP 9 sin aplicar `org.jetbrains.kotlin.android`; los plugins `kotlin.compose` y `kotlin.serialization` 2.5.0 alinean KGP a 2.5.0.
  - Plugins KSP 2.3.16, Compose y serialization.
  - `buildConfig = true` con los campos `TMDB_READ_ACCESS_TOKEN`, `TMDB_API_KEY` y `TVDB_API_KEY` leídos de `local.properties` (valores con default vacío en Gradle; el usuario completó las claves reales sin versionarlas).
  - Versión de desarrollo inicial: `versionName = "1.0.0-dev1"`, `versionCode = 10001`. Release reservado en `1.0.0` con `versionCode = 19999` cuando se indique.
  - Configuración de release con R8/ProGuard y archivo `proguard-rules.pro` vacío como punto de partida (reglas pendientes de definir antes del release).
- **Código base**:
  - `TiviTrackApplication` y `MainActivity` provisional con `installSplashScreen()`, edge-to-edge, `SystemBarStyle.dark` (iconos de barra de estado claros) y pantalla de marcador centrada.
  - Tema Material 3 oscuro personalizado (`Color.kt`, `Theme.kt`) con todos los estilos de `Typography` (`Type.kt`) usando la familia Inter (Regular, Medium, SemiBold, Bold desde Inter 4.1).
  - Directorios de paquetes creados para la arquitectura prevista: `ui/home`, `ui/search`, `ui/details`, `ui/library`, `ui/settings`, `ui/welcome`, `ui/components`, `domain/model`, `data/local`, `data/remote`, `data/repository`, `di`, `navigation`.
- **Recursos Android**:
  - `AndroidManifest.xml` con permiso `INTERNET`, `TiviTrackApplication`, `MainActivity` launcher y tema de arranque.
  - Splash screen (`core-splashscreen` 1.2.0) con tema `Theme.TiviTrack.Starting` y post-splash `Theme.TiviTrack`.
  - Icono adaptativo con vector propio en `mipmap-anydpi-v26/ic_launcher.xml` y `ic_launcher_round.xml`.
  - `strings.xml`, `colors.xml`, `themes.xml`.
  - Reglas de Auto Backup: `xml/backup_rules.xml` y `xml/data_extraction_rules.xml` incluyendo dominios `database`, `sharedpref` y `file`.
- **Pruebas base**:
  - `BuildConfigTest` (verifica `BuildConfig.APPLICATION_ID == "com.tivitrack.ds"`).
  - `ApplicationTest` con Robolectric API 37 verificando que la aplicación es `TiviTrackApplication`.
- **Documentación y repositorio**:
  - `AGENTS.md` con stack, estructura, convenciones, comandos y estado actual.
  - `PLAN.md` con la hoja de ruta por fases, plantilla de prompts, plantilla de reportes y protocolo de verificación/versionado/Git.
  - `.gitignore` con exclusiones de build, IDE y `local.properties`.
  - `GENERAL.md` actualizado con el paquete `com.tivitrack.ds`.
- **Renombrado de paquete (ajuste de revisión)**:
  - Renombrado del paquete anterior a `com.tivitrack.ds` en `app/build.gradle.kts`, directorios `app/src/main/java`, `app/src/test/java` y `app/src/androidTest/java`, declaraciones `package`, imports, tests, `GENERAL.md` y `AGENTS.md`.
  - Sin referencias restantes al paquete anterior en fuentes, build, manifest, tests ni documentación del proyecto.
  - La build anterior instalada en el dispositivo fue desinstalada y la nueva (`com.tivitrack.ds`) instalada y verificada.

## Archivos creados y modificados

- Raíz:
  - `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties`, `gradle/libs.versions.toml`, `.gitignore`, `AGENTS.md`, `PLAN.md`, `reports/fase-00-configuracion-inicial.md`.
  - Generados por el wrapper: `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar`, `gradle/wrapper/gradle-wrapper.properties`.
  - `local.properties` (local, ignorado por Git; no se versiona; contiene `sdk.dir`, claves API y `GITHUB_REPO_URL`).
  - `GENERAL.md` (actualización de paquete).
- Módulo `:app`:
  - `app/build.gradle.kts`, `app/proguard-rules.pro`.
  - `app/src/main/AndroidManifest.xml`.
  - `app/src/main/java/com/tivitrack/ds/MainActivity.kt`, `TiviTrackApplication.kt`.
  - `app/src/main/java/com/tivitrack/ds/ui/theme/Color.kt`, `Theme.kt`, `Type.kt`.
  - `app/src/main/res/values/strings.xml`, `colors.xml`, `themes.xml`.
  - `app/src/main/res/drawable/ic_launcher_foreground.xml`.
  - `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`, `ic_launcher_round.xml`.
  - `app/src/main/res/xml/backup_rules.xml`, `data_extraction_rules.xml`.
  - `app/src/main/res/font/inter_regular.ttf`, `inter_medium.ttf`, `inter_semibold.ttf`, `inter_bold.ttf`.
  - `app/src/test/java/com/tivitrack/ds/BuildConfigTest.kt`, `ApplicationTest.kt`.
  - Directorios de paquetes vacíos para pantallas, componentes, dominio, datos, DI y navegación.

## Versiones resueltas y verificadas

- Kotlin (KGP y stdlib): **2.5.0**
- Android Gradle Plugin: **9.4.1**
- Gradle: **9.8.1**
- KSP: **2.3.16**
- Compose BOM: **2026.12.00** (Compose UI resuelta **1.13.1**)
- Material3: **1.5.0**
- Navigation Compose: **2.10.2**
- Room: **2.8.5**
- DataStore Preferences: **1.3.0**
- Retrofit: **3.0.0**
- OkHttp: **5.5.1**
- kotlinx-serialization-json: **1.13.0**
- Coil: **3.7.0**
- Activity Compose: **1.13.1**, Lifecycle: **2.11.1**, Core KTX: **1.20.0**, Splash Screen: **1.2.0**
- Robolectric: **4.18.1** (API 37 validada en pruebas)

## Decisiones técnicas

- Se usó el **DSL nuevo de AGP 9** (`compileSdk { version = release(37) { minorApiLevel = 1 } }`, `minSdk { ... }`, `targetSdk { ... }`) y el Kotlin integrado de AGP.
- Se declararon los plugins `org.jetbrains.kotlin.plugin.compose` y `org.jetbrains.kotlin.plugin.serialization` 2.5.0, lo que alinea KGP a 2.5.0 dentro de AGP 9.4.1; se verificó en `buildEnvironment` y en las dependencias resueltas.
- El `versionCode` de desarrollo es `10000 + n`; el release `1.0.0` reservará `19999` para instalarse por encima de cualquier build dev. Se mantiene el versionado dev actual en `1.0.0-dev1` (`10001`).
- Las claves API se leen desde `local.properties` mediante un provider de contenido de archivo y se exponen en `BuildConfig`; nunca se registran en el repositorio ni en reportes.
- Se fijó `SystemBarStyle.dark(Color.TRANSPARENT)` en `enableEdgeToEdge` para garantizar iconos claros sobre el fondo oscuro tras detectar bajo contraste en la primera captura.
- Los iconos adaptativos se mantienen en `mipmap-anydpi-v26`: al moverlos a `mipmap-anydpi`, AAPT2 no resolvió el recurso `mipmap/ic_launcher` y falló el enlazado, por lo que se conserva el directorio versionado (se acepta el aviso `ObsoleteSdkInt` de lint).
- Los archivos de `PROPERTY` en `local.properties` no se versionan; `GITHUB_REPO_URL` queda disponible únicamente en el entorno local para las operaciones Git que autorice el usuario.

## Pruebas ejecutadas y resultados

1. Generación del wrapper con Gradle 9.8.1 cacheado (`gradle.bat wrapper --gradle-version 9.8.1 --distribution-type bin`): **BUILD SUCCESSFUL**.
2. `.\gradlew.bat :app:assembleDebug --console=plain`: **BUILD SUCCESSFUL** (primera compilación completa con descarga de dependencias).
3. `.\gradlew.bat :app:testDebugUnitTest :app:assembleDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL**; 2 pruebas unitarias ejecutadas y superadas (BuildConfig y Robolectric API 37); APK de pruebas instrumentadas compilado.
4. `.\gradlew.bat :app:lintDebug --console=plain`: **BUILD SUCCESSFUL**; sin errores. Avisos: versiones más recientes de Gradle (9.9.4) y AGP (9.5.3) disponibles, y `ObsoleteSdkInt` en `mipmap-anydpi-v26` (intencional por AAPT).
5. Tras el renombrado del paquete: `.\gradlew.bat :app:clean :app:assembleDebug :app:testDebugUnitTest :app:lintDebug :app:assembleDebugAndroidTest --console=plain`: **BUILD SUCCESSFUL**; sin referencias al paquete anterior.
6. Comprobaciones con `aapt2 dump badging`: `package: name='com.tivitrack.ds' versionCode='10001' versionName='1.0.0-dev1'`, `minSdkVersion:'29'`, `targetSdkVersion:'37'`, `compileSdkVersion='37'`.
7. `BuildConfig` generado confirma `APPLICATION_ID = "com.tivitrack.ds"`, `VERSION_CODE = 10001`, `VERSION_NAME = "1.0.0-dev1"`.
8. Nota: Gradle muestra el aviso de que algunas características usadas por AGP 9.4.1 quedan deprecadas para Gradle 10; es esperado con las versiones fijadas en GENERAL.md.

## Verificación en dispositivo (adb)

- Dispositivo: Motorola Edge 70 Fusion, identificado por adb como `ZY22N82K6W`.
- Primera build (paquete anterior): instalada con `adb install -r`, arrancada en frío (`Status: ok`, ~1176 ms), actividad en primer plano y sin errores fatales en logcat. Captura verificada: fondo oscuro, tipografía Inter y tema aplicado. Se ajustó el contraste de la barra de estado y se volvió a verificar la captura con iconos claros.
- Tras el renombrado: `adb uninstall` del paquete anterior → Success; `adb install -r app/build/outputs/apk/debug/app-debug.apk` → Success; `adb shell am start -W -n com.tivitrack.ds/.MainActivity` → `Status: ok`, `Activity: com.tivitrack.ds/.MainActivity`, ~1013 ms; `topResumedActivity` confirma la actividad; sin errores fatales en los últimos registros de logcat.

## Incidencias, limitaciones y pendientes

- La build inicial mostraba iconos de barra de estado oscuros sobre fondo oscuro; se corrigió con `SystemBarStyle.dark(Color.TRANSPARENT)` y se revalidó en dispositivo.
- Mover `mipmap-anydpi-v26` a `mipmap-anydpi` provocó error de enlace de recursos en AAPT2; se revirtió la carpeta a su ubicación versionada.
- `lintDebug` emite avisos por versiones más recientes disponibles de Gradle/AGP (no se actualizan porque GENERAL.md fija 9.8.1/9.4.1) y por `ObsoleteSdkInt` en el directorio de iconos adaptativos.
- El archivo `proguard-rules.pro` está vacío; las reglas keep de serialization/Retrofit/OkHttp/Room se definirán y validarán antes de generar release.
- Falta definir la estrategia de firma release antes de compilar/instalar el APK release 1.0.0.
- No se ha inicializado Git ni realizado ningún commit/push; se hará únicamente cuando el usuario lo indique, usando `GITHUB_REPO_URL` de `local.properties`.
- Próximo paso: recibir las especificaciones `.md` de las pantallas (orden de Fase 1: inicio, búsqueda, detalles, biblioteca, ajustes, bienvenida).

## Checklist de aceptación

- [x] Gradle Wrapper 9.8.1 funcional y build reproducible.
- [x] Catálogo de versiones y dependencias de GENERAL.md configurados y resueltos.
- [x] Proyecto compila en debug (`assembleDebug`).
- [x] Pruebas unitarias base superadas (`testDebugUnitTest`, incluida Robolectric API 37).
- [x] APK de pruebas instrumentadas compila (`assembleDebugAndroidTest`).
- [x] `lintDebug` finaliza sin errores (solo avisos documentados).
- [x] Paquete `com.tivitrack.ds` aplicado en build, código, tests y documentación; sin referencias al paquete anterior.
- [x] APK instalado y arrancado en el dispositivo por adb con el paquete nuevo.
- [x] Tema oscuro, fuente Inter, splash, edge-to-edge y Auto Backup configurados.
- [x] `AGENTS.md`, `PLAN.md` y reporte de Fase 0 disponibles.
- [ ] Commit y push a GitHub (pendiente de indicación del usuario).
- [ ] Especificaciones `.md` de las pantallas (pendiente de entrega del usuario).
