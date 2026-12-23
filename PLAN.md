# Plan de desarrollo — tivi track

## 1. Contexto y reglas de trabajo

- **Proyecto**: tivi track, **paquete `com.tivitrack.ds`**, módulo único `:app`.
- **Fecha de referencia**: 2026-12-23.
- **Documento rector**: `GENERAL.md`. Convenciones actuales: `AGENTS.md`.
- **Estado actual**: Fase 0 (configuración inicial) completada, validada y con reporte en `reports/fase-00-configuracion-inicial.md`; APK `1.0.0-dev1` (versionCode `10001`) instalado en el Motorola Edge 70 Fusion (`ZY22N82K6W`).
- **`local.properties`**: contiene `sdk.dir`, las claves API y `GITHUB_REPO_URL`. Está ignorado por Git; las claves nunca se imprimen, no se copian a reportes ni se versionan.

### Metodología por fases

- Cada fase se ejecuta en su propia conversación dentro de este proyecto.
- **Todas las pantallas se desarrollan en una única fase** para no fragmentar el contexto de la IA. El orden de pantallas dentro de esa fase está fijado por el usuario: **inicio → búsqueda → detalles → biblioteca → ajustes → bienvenida**.
- En **esta conversación** (orquestador) se generan los prompts para las conversaciones de fase, se revisa el resultado y, solo cuando el usuario lo indique, se realizan commit/push a GitHub.
- Cada prompt de fase debe indicar a la IA que **genere un reporte** al finalizar y lo guarde en la ruta exacta definida para esa fase.

## 2. Entregables de la Fase 0 (completados)

1. **Paquete renombrado a `com.tivitrack.ds`** en `app/build.gradle.kts`, directorios de código y pruebas, declaraciones `package`/imports, tests, `GENERAL.md` y `AGENTS.md`; sin referencias restantes al paquete anterior; build anterior desinstalada del dispositivo y nueva build verificada.
2. **Reporte de Fase 0**: `reports/fase-00-configuracion-inicial.md`.
3. **Este plan**: `PLAN.md` en la raíz del repositorio.

## 3. Convenciones de carpetas y archivos

- `PLAN.md`: este plan, fuente de verdad del proceso por fases.
- `reports/`: un reporte por fase:
  - `reports/fase-00-configuracion-inicial.md` (completado)
  - `reports/fase-01-desarrollo-pantallas.md` (incluirá una sección por cada pantalla)
  - `reports/fase-02-cierre-release.md`
- `specs/pantallas/`: los `.md` que el usuario comparta para cada pantalla se guardan aquí sin perder su contenido:
  - `specs/pantallas/home.md`, `search.md`, `details.md`, `library.md`, `settings.md`, `welcome.md` (el nombre exacto se ajustará al recibir cada archivo).
- Los reportes, `specs/`, `PLAN.md` y `AGENTS.md` se versionan; `local.properties` no.

## 4. Hoja de ruta por fases

### Fase 0 — Configuración inicial (completada)
- **Estado**: lista.
- **Reporte**: `reports/fase-00-configuracion-inicial.md`.
- **Entregables**: configuración Gradle, estructura base, tema oscuro/Inter, splash, backup, tests de humo, `AGENTS.md`, paquete `com.tivitrack.ds`.

### Fase 1 — Desarrollo de las seis pantallas (fase única, una sola conversación)
- **Requisito previo**: las seis especificaciones `.md` en `specs/pantallas/` (home, search, details, library, settings, welcome). Si el usuario las comparte de forma progresiva, se guardan y el prompt se generará cuando estén disponibles, salvo indicación expresa de incluir solo algunas.
- **Orden obligatorio dentro de la fase**: **inicio → búsqueda → detalles → biblioteca → ajustes → bienvenida**.
- **Alcance general (todo en la misma conversación)**:
  - Implementar en secuencia cada una de las seis pantallas según su `.md` y `GENERAL.md`, junto con sus módulos (UI Composable, ViewModel con `StateFlow`, repositorios, fuentes de datos, componentes) y tests.
  - Introducir de forma incremental la infraestructura compartida cuando la primera pantalla la necesite:
    - **Inicio**: `AppContainer` real, `OkHttpClient` único (compartido con Coil), Retrofit 3 + `kotlinx.serialization`, cliente TMDb con Bearer v4 desde `BuildConfig`, manejo de errores, DTOs/mappers, primeras rutas type-safe y componentes base; Room solo si la especificación lo requiere.
    - **Búsqueda**: búsqueda TMDb (principal) y TheTVDb (respaldo) si el `.md` lo pide, con `tmdbId`/`tvdbId` sin duplicados; persistencia de recientes/preferencias si corresponde.
    - **Detalles**: detalle TMDb/TheTVDb, acciones vistas/pendientes y Room (entidades, DAOs, migraciones) si no se creó antes.
    - **Biblioteca**: consultas/DAOs de Room, filtros y ordenación, sincronización con detalles.
    - **Ajustes**: atribución TMDb (*"This product uses the TMDb API but is not endorsed or certified by TMDb."*), licencias/avisos de TheTVDb, exportación/importación local vía Storage Access Framework (JSON o CSV), DataStore y verificación de Auto Backup.
    - **Bienvenida**: onboarding según `.md`, preferencia de primer arranque en DataStore y ajuste de la ruta inicial de navegación (bienvenida vs. inicio).
  - Respetar el orden de implementación aunque los módulos compartidos se introduzcan antes; la IA debe encadenar cada pantalla con la siguiente sin abrir fases distintas.
  - **Pruebas**: durante el desarrollo, pruebas unitarias de cada módulo (JUnit 4, `kotlinx-coroutines-test`, Turbine, MockK o fakes, MockWebServer3, Room in-memory, Robolectric). Al finalizar cada pantalla, ejecutar la batería unitaria completa de esa pantalla y la instrumentada aplicable por adb. Al cerrar la sexta pantalla, ejecutar la batería completa de todas las pruebas unitarias e instrumentadas y `lintDebug`.
  - **Reporte**: `reports/fase-01-desarrollo-pantallas.md`, con secciones por pantalla (en el orden indicado). Debe actualizarse al avanzar y consolidarse al final: resumen, alcance por pantalla, archivos creados/modificados, decisiones técnicas, pruebas ejecutadas y resultados, verificación en dispositivo, incidencias/limitaciones y checklist de aceptación. Sin claves.
  - **Restricciones**: no hacer operaciones Git/GitHub; no modificar reportes de fases anteriores; no exponer claves de `local.properties`.
- **Versión**: se trabaja sobre `1.0.0-dev1`. La IA no incrementa `n`; el orquestador aplicará los incrementos que confirme el usuario al revisar cada pantalla/fase.

### Fase 2 — Cierre, integración y release 1.0.0 (posterior, cuando el usuario lo indique)
- **Alcance**:
  - Revisión integral de consistencia visual entre las seis pantallas, reutilización de componentes y código limpio (sin variables/funciones/imports sin usar).
  - Auditoría de accesibilidad: 48 dp, contraste, escalado de texto, descripciones de contenido; revisión de esqueletos.
  - Batería completa de pruebas unitarias y todas las instrumentadas en dispositivo; `lintDebug`.
  - Revisión de reglas R8/ProGuard (`kotlinx.serialization`, Retrofit 3, OkHttp 5, Room) validando con `assembleRelease`.
  - Definir y aplicar estrategia de firma release (pendiente de decisión del usuario) antes de instalar por adb.
  - Cambiar a release `1.0.0` con `versionCode 19999` cuando el usuario lo indique; generar e instalar APK release por adb si lo pide.
  - Actualización final de `AGENTS.md`.
- **Reporte**: `reports/fase-02-cierre-release.md`.

## 5. Plantilla obligatoria del prompt de fase

Cada prompt que se entregue para una conversación de fase incluirá:

1. **Contexto**: leer `GENERAL.md`, `AGENTS.md`, `PLAN.md`, las especificaciones de `specs/pantallas/`, los reportes de fases anteriores y el código actual.
2. **Objetivo y alcance exacto**: qué pantalla(s)/módulos se implementan y qué queda fuera.
3. **Requisitos funcionales y de UI**: para la Fase 1, un bloque por cada pantalla con el resumen detallado y fiel de su `.md`, referenciando el archivo completo; el orden obligatorio inicio → búsqueda → detalles → biblioteca → ajustes → bienvenida.
4. **Requisitos técnicos y arquitectónicos**: MVVM con `StateFlow`, flujo unidireccional, `AppContainer` manual, paquetes existentes, Room/Retrofit/DataStore/Coil según corresponda, tema oscuro e Inter, Material 3 Expressive, skeletons shimmer, accesibilidad (48 dp, contraste, escalado).
5. **Pruebas**: unitarias para cada módulo con las herramientas del stack; instrumentadas Compose UI Test ejecutadas por adb en el dispositivo disponible. Comandos: `:app:assembleDebug`, `:app:testDebugUnitTest`, `:app:lintDebug`, `:app:connectedDebugAndroidTest` (cuando aplique).
6. **Calidad**: comprobación final de código limpio y consistencia visual; actualizar `AGENTS.md` si cambia la estructura/estado relevante.
7. **Restricciones**: no hacer operaciones Git/GitHub (commit, push, ramas), no modificar reportes de fases previas, no incrementar el número de versión (el orquestador lo hará tras revisión y confirmación), no inventar alcance fuera de los `.md`, no exponer claves de `local.properties`.
8. **Reporte obligatorio**: al finalizar, crear la carpeta y el archivo `reports/fase-XX-<slug>.md` indicado en la fase. En la Fase 1 debe existir una sección por pantalla y actualizarse durante el avance para conservar contexto; incluir: resumen, alcance implementado, archivos creados/modificados, decisiones técnicas, pruebas ejecutadas y resultados, verificación en dispositivo, incidencias/limitaciones y checklist de aceptación. Sin claves ni valores de `local.properties`.

## 6. Plantilla de reporte de fase

```markdown
# Reporte — Fase XX: <nombre>

## Resumen
## Alcance implementado
## Archivos creados y modificados
## Decisiones técnicas
## Pruebas ejecutadas y resultados
## Verificación en dispositivo (adb)
## Incidencias, limitaciones y pendientes
## Checklist de aceptación
```

En la Fase 1, cada sección de alcance/pruebas se repetirá por pantalla en el orden indicado.

## 7. Flujo de verificación, versión y Git

1. El usuario indica que una fase o pantalla terminó e informa dónde está su reporte.
2. El orquestador (esta conversación) revisa el reporte, inspecciona el diff, ejecuta build/tests/lint/(instrumentadas si aplica), revisa acceso a dispositivo, consistencia visual, accesibilidad y código limpio.
3. Si hay problemas, entrega un prompt correctivo para la conversación de esa fase y no hace commit.
4. Si todo es correcto y el usuario indica proceder:
   - Para pantallas finalizadas: incrementar `n` de versión `1.0.0-dev{n}` (`versionCode = 10000 + n`) según la confirmación del usuario, y revalidar el build.
   - `git init` si aún no existe repositorio local; configurar remoto con `GITHUB_REPO_URL` de `local.properties`; asegurar que `local.properties` y artefactos de build siguen ignorados; commit y push solo bajo indicación explícita del usuario.
   - Mensajes de commit sugeridos: `chore(fase-00): configuración inicial`, `feat(fase-01): desarrollo de pantallas`, `chore(fase-02): cierre y release 1.0.0`.
5. El release `1.0.0` se publica con `versionCode 19999` cuando el usuario lo indique al cierre.

## 8. Comprobaciones tras la Fase 0

- [x] Sin referencias al paquete anterior en código, build, manifest, tests y docs del proyecto.
- [x] Build y pruebas ejecutadas tras el renombrado; app `com.tivitrack.ds` instalada y arrancada en el dispositivo.
- [x] `reports/fase-00-configuracion-inicial.md` creado y sin claves.
- [x] `PLAN.md` con las fases 0–2, orden fijado de pantallas, rutas de reportes, plantilla de prompt y protocolo de revisión/Git.
- [ ] Recibir las especificaciones `.md` de las pantallas para generar el prompt de la Fase 1.
