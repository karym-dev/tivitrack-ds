# INFORMACIÓN GENERAL
## OBJETIVO
Desarrollar una aplicación que permita al usuario realizar un seguimiento integral de las películas y series que ha visto, además de las que tiene planeado ver más adelante.

## JUSTIFICACIÓN
En el mercado existen servicios establecidos y conocidos como Trakt y Simkl, que permiten realizar un seguimiento del contenido visto y el que se encuentra pendiente para ver. Sin embargo, estos cuentan con dos grandes problemas:
1. Se requiere una suscripción a un plan de pago para acceder a ciertas características, limitando las acciones que pueden realizar los usuarios con problemas económicos o dificultades para acceder a los medios de pago debido a problemas como restricciones geográficas.
2. Se depende de un servidor externo administrado por terceros, lo que conlleva un riesgo bajo pero existente de que las personas encargadas tomen la decisión de dejar de proporcionar el servicio, situación que puede terminar provocando que los usuarios pierdan años de información o bien tengan que migrar a otra plataforma y comenzar desde cero.

## HERRAMIENTAS TECNOLÓGICAS
Para el desarrollo de la aplicación, se estará utilizando el **lenguaje de programación Kotlin** (**v2.5.0**, la más reciente disponible al momento de la elaboración del presente documento) con el conjunto de herramientas **Jetpack Compose** y el sistema de diseño **Material 3 Expressive**. Para el almacenamiento local de datos, se estará utilizando el motor de bases de datos **SQLite**. Además, para evitar posibles problemas de compatibilidad, se estará utilizando **Gradle v9.8.1**, debido a su compatibilidad comprobada y documentada con la versión elegida de Kotlin.

## ALCANCE
Las primeras versiones de **tivi track**, iniciando con la 1.0.0, abarcarán únicamente **seis pantallas**: **inicio**, **búsqueda**, **detalles**, **biblioteca**, **ajustes** y **bienvenida**. La estructura y el contenido de cada una se estará indicando de manera oportuna. Además, la aplicación estará disponible **únicamente para dispositivos con el sistema operativo Android** (Android 10 / API 29 en adelante).

## INFORMACIÓN SOBRE LA APLICACIÓN
- **Nombre**: tivi track
- **Paquete**: com.tivitrack.ds

## INDICACIONES GENERALES
1. La aplicación se desarrollará utilizando un **enfoque modular por paquetes** dentro de un único módulo Gradle (`:app`), donde cada pantalla tendrá su propia carpeta y, dentro de cada una, se almacenará el archivo correspondiente a cada uno de los módulos.
2. Se deben crear **pruebas unitarias para cada uno de los módulos de cada pantalla**, según lo considere necesario la inteligencia artificial encargada del desarrollo del proyecto. Estas pruebas deben **permitir la identificación de posibles problemas de lógica, estado y flujo de datos durante la ejecución** (complementando a la compilación, que detecta errores sintácticos y de tipos, y a las pruebas instrumentadas, que validan interfaz y comportamiento en dispositivo real), para que, en caso de detectarse algún problema, este se solucione antes de continuar con el proceso de desarrollo. Se deben ejecutar las pruebas unitarias de cada módulo durante el desarrollo y la batería completa de pruebas al finalizar el desarrollo de una pantalla.
3. Además de las pruebas unitarias, se deben realizar **pruebas instrumentadas** por medio de **adb**, utilizando alguno de los siguientes **dos dispositivos físicos**: Motorola Edge 70 Fusion o Samsung Galaxy A54, ambos con las opciones de desarrollador y la depuración por USB activadas.
4. La inteligencia artificial se debe encargar de la generación del contenido y la redacción de los archivos con la extensión "**.md**" que correspondan (como "**AGENTS.md**"), durante el proceso de desarrollo de cada una de las pantallas y componentes de la aplicación.
5. El código final de cada módulo y pantalla **debe estar limpio**, sin variables, funciones y otras líneas de código sin utilizar. La inteligencia artificial se debe encargar de realizar esta comprobación antes de finalizar.
6. Se debe **evitar el uso de pantallas de carga**. En su lugar, se deben utilizar **esqueletos con una animación suave de carga**.
7. Se debe presentar **consistencia entre cada una de las pantallas y sus componentes**.
8. Las acciones relacionadas con GitHub se estarán realizando **únicamente** en el momento que establezca el usuario.
9. La **accesibilidad** debe ser uno de los pilares de la aplicación. Por ende, se recomienda evitar el uso de un tamaño pequeño de letra y las letras con poco contraste.
10. Durante el desarrollo, se debe utilizar el siguiente formato de numeración para las APK generadas de desarrollo: "**1.0.0-dev{n}**". '**n**' incrementará en 1 únicamente cuando el desarrollo de una pantalla ha finalizado en su totalidad, todas las pruebas unitarias han sido superadas con un resultado positivo y el usuario lo indique. Posteriormente, cuando el usuario lo indique, se debe proceder a compilar e instalar por medio de adb, el APK correspondiente a la versión release, donde se utilizará un formato regular de numeración (como 1.0.0).
11. La aplicación desarrollada debe utilizar por defecto un **tema oscuro**, además de la fuente **Inter** para todo el contenido. La inteligencia artificial se encarga de la descarga e integración de los archivos de la fuente.
12. Para obtener la información sobre las películas y series, se estará utilizando una combinación del API de **TMDb** e **TheTVDb**, siendo **TMDb la fuente principal y TheTVDb la de respaldo**. Las claves correspondientes a ambos servicios se incluirán en el archivo **local.properties** cuando la inteligencia artificial lo solicite. En la pantalla de **ajustes** se deberá incluir el aviso de atribución obligatorio de TMDb (*"This product uses the TMDb API but is not endorsed or certified by TMDb."*) y confirmar los términos de licencia de ambos servicios (uso no comercial / PIN de suscriptor en TheTVDb) antes de cualquier distribución pública.
13. Para detallar el contenido de cada uno de los módulos, el usuario estará proporcionando un archivo ".md", o bien las indicaciones del contenido esperado de manera textual.
14. La compatibilidad mínima de la aplicación es **Android 10 (API 29)**.
15. La versión de **Gradle** a utilizar es la **9.8.1**, por su compatibilidad comprobada y documentada con la versión de Kotlin elegida. La actualización a versiones más recientes se analizará en el futuro.
16. Para evitar pérdida de datos por daño, cambio de dispositivo o desinstalación (en línea con la justificación del proyecto), se deberá contemplar en la pantalla de **ajustes** una opción de **exportación e importación local** de la base de datos (JSON o CSV mediante *Storage Access Framework*), además de configurar adecuadamente las reglas de **Auto Backup** de Android.

## ASPECTOS TÉCNICOS

### Compilación y entorno
- **Lenguaje**: Kotlin **2.5.0** (alineado explícitamente en el catálogo de versiones / plugins)
- **Gradle**: **9.8.1** (mediante Gradle Wrapper; rango soportado por Kotlin 2.5.0: `8.14 – 9.8.1`)
- **Android Gradle Plugin (AGP)**: **9.4.1** (dentro del rango oficialmente documentado por Kotlin 2.5.0: `8.8.2 – 9.4.1`; requiere Gradle `9.6.0+`, Build Tools `36.0.0` y soporta hasta API 37). *Nota: AGP 9.x integra Kotlin de forma nativa (`android.builtInKotlin=true`, con KGP 2.2.10 por defecto); **no** se debe aplicar el plugin heredado `org.jetbrains.kotlin.android`. La actualización a AGP 9.5.x+ se evaluará cuando Kotlin documente soporte oficial.*
- **Plugins de compilación**: `org.jetbrains.kotlin.plugin.compose` (**2.5.0**), `org.jetbrains.kotlin.plugin.serialization` (**2.5.0**) y `com.google.devtools.ksp` (**2.3.16**)
- **JDK**: **21** como objetivo de compilación (el entorno cuenta con Temurin 21.0.13.1; mínimo obligatorio: JDK 17)
- **Android SDK**: `minSdk` **29** (Android 10), `compileSdk` **37.1** (`minorApiLevel = 1`, requerido por Compose BOM `2026.12.00` y Coil `3.7.0`), `targetSdk` **37** (Android 17), Build Tools **36.0.0** (evitar `38.0.0-rc2` por ser RC)
- **Paquete**: `com.tivitrack.ds`
- **Versionado**: `versionName` con formato **1.0.0-dev{n}** durante el desarrollo y **1.0.0** para release. `versionCode`: `10000` para la versión base (1.0.0) y `10000 + n` para las versiones `1.0.0-dev{n}`
- **Claves de API**: `TMDB_API_KEY` (o `TMDB_READ_ACCESS_TOKEN` v4 Bearer, recomendado) y `TVDB_API_KEY` en **local.properties** (excluido mediante `.gitignore`), expuestas con `BuildConfig` habilitando `buildFeatures { buildConfig = true }` (desactivado por defecto en AGP 9). *Nota: los valores en `BuildConfig` pueden extraerse del APK si se distribuye públicamente.*
- **Optimización release (R8 / ProGuard)**: configurar y validar reglas *keep* para `kotlinx.serialization`, Retrofit 3, OkHttp 5 y Room antes de generar la APK `release`

### Interfaz de usuario
- **Jetpack Compose** con **Compose BOM 2026.12.00** y **Material 3 Expressive** (`material3` 1.5.0, estabilizado en este BOM)
- **Navigation Compose** 2.10.2 con rutas type-safe (`kotlinx.serialization`)
- **Iconografía**: **Material Symbols** importados únicamente según se necesiten como vector drawables (`.xml`) en `app/src/main/res/drawable/` (evitar `material-icons-extended`, deprecado/congelado en `1.7.8`)
- **Coil** 3.7.0 (`coil-compose` + `coil-network-okhttp`) para la carga de imágenes, compartiendo el `OkHttpClient`, con caché en disco y usando tamaños de imagen acordes de TMDb (`w185`, `w500`, etc.)
- **Activity Compose** 1.13.1, **Lifecycle** 2.11.1 (`lifecycle-runtime-compose`, `lifecycle-viewmodel-compose`), **Core KTX** 1.20.0 (estos AndroidX requieren `minSdk 23+`, cubierto por `minSdk 29`)
- **Splash Screen** (`core-splashscreen` 1.2.0): solo cubre el arranque en frío del proceso, sin sustituir los esqueletos de carga de datos
- **Tema oscuro** por defecto; fuente **Inter** para todo el contenido (archivos `.ttf` estáticos o variable en `app/src/main/res/font/`, con nombres en minúsculas `[a-z0-9_]`)
- **Edge-to-edge y diseño responsivo (Android 17 / API 37)**: `edge-to-edge` obligatorio y layouts adaptativos (API 37 elimina *opt-outs* de orientación/redimensionado en pantallas grandes ≥ 600 dp). Diseño orientado a accesibilidad: descripciones de contenido, áreas táctiles mínimas de 48dp (preferir `heightIn(min = 48.dp)` en lugar de alturas fijas en componentes con texto), contraste alto y soporte de escalado de texto
- **Esqueletos animados** (efecto shimmer) en lugar de pantallas de carga, respetando criterios de accesibilidad
- **Tooling de Compose**: `androidx.compose.ui:ui-tooling-preview` (`implementation`), `androidx.compose.ui:ui-tooling` y `androidx.compose.ui:ui-test-manifest` (`debugImplementation`)

### Datos y red
- **SQLite** mediante **Room** 2.8.5 (`room-runtime`, `room-ktx` y `ksp(room-compiler)`) con procesamiento de anotaciones mediante **KSP** 2.3.16
- **Respaldo local**: exportación/importación local (JSON o CSV vía *Storage Access Framework*) y configuración explícita de Auto Backup (`allowBackup` / `dataExtractionRules`)
- **DataStore Preferences** 1.3.0 para preferencias de la aplicación
- **Concurrencia**: `kotlinx-coroutines-android` declarado explícitamente
- **Retrofit** 3.0.0 + `com.squareup.retrofit2:converter-kotlinx-serialization:3.0.0` + **OkHttp** 5.5.1 (mediante `okhttp-bom:5.5.1`) + **`kotlinx-serialization-json`** 1.13.0 para el consumo de APIs, más `okhttp3:logging-interceptor` únicamente en `debugImplementation`
- **TMDb** como fuente principal (API key v3 o *Read Access Token* v4 Bearer; atribución obligatoria en **ajustes**) y **TheTVDb v4** como respaldo (autenticación `POST /login` → JWT Bearer vigente 30 días y renovación con `/refresh_token`, considerando PIN de suscriptor / licencia según el uso)
- **Mapeo de identificadores**: almacenar `tmdbId` y `tvdbId` por separado en Room y mapear mediante `external_ids`/búsqueda para evitar duplicados al alternar entre fuente principal y respaldo
- Fechas y horas con `java.time` (disponible desde API 26, sin necesidad de *desugaring*)

### Arquitectura
- **MVVM** con flujo unidireccional de datos: UI (Composable) → ViewModel (`StateFlow`) → Repositorio → fuentes de datos (Room, API, DataStore)
- **Inyección de dependencias manual** mediante `AppContainer` (sin framework de DI)
- Estructura de paquetes dentro de un único módulo Gradle `:app`: `ui/` con una carpeta por pantalla (`home`, `search`, `details`, `library`, `settings`, `welcome`), más `ui/theme`, `ui/components`, `domain/model`, `data/local`, `data/remote`, `data/repository`, `di` y `navigation`

### Pruebas
- **Unitarias (JVM)**: JUnit 4.13.2, `kotlinx-coroutines-test` 1.11.0, Turbine 1.2.1, MockK 1.14.13 (preferir *fakes* cuando resulte más simple y mantenible), **`com.squareup.okhttp3:mockwebserver3-junit4:5.5.1`** (paquete `mockwebserver3.*`), `room-testing` 2.8.5 (base de datos en memoria), `androidx.test:core` y Robolectric 4.18.1 (compatible hasta API 37). Separar pruebas unitarias puras JVM (rápidas) de pruebas con Robolectric
- **Instrumentadas (adb)**: Compose UI Test (BOM), `androidx.test.ext:junit` 1.3.0, `espresso-core` 3.7.0, `androidx.test:runner` 1.7.0 y `androidx.test:rules` 1.7.0
- **Dispositivos de pruebas**: Motorola Edge 70 Fusion (Android 17 / API 37), conectado actualmente mediante adb, y Samsung Galaxy A54 (útil para validar compatibilidad en una versión anterior de Android si aplica)

### Entorno verificado
- Java: Temurin **21.0.13.1** (OpenJDK 21 LTS)
- Android SDK en `C:\Users\karym\AppData\Local\Android\Sdk` (plataformas `android-37.0` y `android-37.1`, build-tools `36.0.0` y `38.0.0-rc2`, `platform-tools`; sin `cmdline-tools`)
- Gradle no está instalado globalmente; se utiliza el **Gradle Wrapper**