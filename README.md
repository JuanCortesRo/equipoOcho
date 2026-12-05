# DogApp — Agenda de citas para mascotas

Miniproyecto 1 · *Desarrollo de Aplicaciones para Dispositivos Móviles*, Universidad del Valle (sede Cali).
**Equipo:** EquipoOcho.

App Android que permite entrar con huella digital, ver las citas, crearlas, consultarlas, editarlas y eliminarlas. Las citas se guardan en SQLite con Room. Las razas y las fotos de perros se consumen de la API REST [dog.ceo](https://dog.ceo/dog-api/).

| | |
|---|---|
| Tablero Jira | https://dog-app-equipo-8.atlassian.net/jira/software/projects/KAN/boards/2 |
| Sprint 1 | 12-nov-2026 → **26-nov-2026** |
| Sprint 2 | ##-nov-2026 → **##-###-2026** |

## Equipo y responsabilidades

| Integrante | Trabajo en el sprint | Rama sugerida |
|---|---|---|
| Juan José Cortés Rodríguez | HT-01 Base UI y navegación · HT-02 Room · HT-03 Retrofit · **HU 2.0 Home** · revisión de PRs e integración | `feature/KAN-<n>-base-ui`, `feature/KAN-<n>-room`, `feature/KAN-<n>-retrofit`, `feature/KAN-<n>-home` |
| Alejandro Fernández Herrera | **HU 1.0 Login** (biometría, Lottie, fuente, ícono) | `feature/KAN-<n>-login-biometria` |
| Jerson David Otero Cruz | **HU 3.0 Nueva Cita** | `feature/KAN-<n>-nueva-cita` |
| Juan Pablo Robayo Maestre | **HU 4.0 Detalle** · **HU 5.0 Editar Cita** | `feature/KAN-<n>-detalle-cita`, `feature/KAN-<n>-editar-cita` |

`<n>` es el número que Jira le asigna a la historia.

## Stack

| Requisito (HU / rúbrica) | Tecnología |
|---|---|
| Lenguaje y UI | Kotlin + XML (Material Components) con **DataBinding** |
| Arquitectura | **MVVM + Repository** (paquetes `model`, `data`, `webservice`, `repository`, `viewmodel`, `view`, `utils`) |
| Pantallas | **Single-Activity + Fragments + Navigation Component** (Safe Args) |
| Base de datos local | **SQLite con Room** |
| API REST | **Retrofit** + Gson → `dog.ceo` |
| Login | `androidx.biometric` (BiometricPrompt) + animación **Lottie** |
| Imágenes desde URL | Glide |

## Arquitectura

<p align="center">
  <img src=".github/assets/dogapp_arquitectura.svg" alt="Arquitectura MVVM de DogApp" width="700">
</p>

**Reglas**
- El Fragment (`view/fragment`) solo habla con su ViewModel.
- El ViewModel (`viewmodel/`) solo habla con los repositorios.
- Ningún Fragment usa directamente el DAO ni Retrofit.

```
app/src/main/java/com/equipoocho/dogapp/
├─ DogApp.kt          # Application: crea la base de datos y los repositorios una sola vez
├─ data/              # Room: AppDatabase, AppointmentDao
├─ model/             # Appointment (entidad Room), BreedListModelResponse, BreedImageModelResponse
├─ repository/        # AppointmentRepository (Room), BreedRepository (API dog.ceo)
├─ utils/             # Constants, BindingAdapters, WindowInsetsAdapters, PrimaryButton, BiometricHelper
├─ view/              # MainActivity (aloja el NavHostFragment)
│  ├─ adapter/        # AppointmentAdapter
│  ├─ fragment/       # Login, Home, NewAppointment, AppointmentDetail, EditAppointment
│  └─ viewholder/     # AppointmentViewHolder
├─ viewmodel/         # HomeViewModel, NewAppointmentViewModel, AppointmentDetailViewModel, EditAppointmentViewModel
└─ webservice/        # ApiService, ApiUtils, RetrofitClient
```

Cada pantalla tiene su propio ViewModel (`AndroidViewModel`), que el Fragment obtiene con `by viewModels()`. Los ViewModel toman los repositorios de `DogApp`; los de Detalle y Editar leen el argumento `appointmentId` desde su `SavedStateHandle`.

### Componentes reutilizables
- `model/Appointment.kt`: campos de la cita. El `id` autogenerado es el "turno" (#n).
- `utils/Constants.kt`: nombre de la base de datos, URL base y endpoints de dog.ceo.
- `res/navigation/nav_graph.xml`: destinos, IDs de acciones y argumento `appointmentId`.
- `res/values/strings.xml`, `colors.xml`, `arrays.xml`: textos de la app, paleta (rosado `#F05861`) y lista de síntomas.
- `res/layout/layout_curved_toolbar.xml`: toolbar curva de los formularios y el detalle.
- `utils/PrimaryButton.kt` + `res/values/styles.xml`: botón principal y estilo de los campos de texto.
- `utils/BindingAdapters.kt`: `app:imageUrl` (carga con Glide, `app:circleCrop` opcional).
- `utils/WindowInsetsAdapters.kt`: `app:navigationBarMargin` para que los botones flotantes no queden sobre la barra de navegación.

### Endpoints de dog.ceo
| Uso | Endpoint |
|---|---|
| Autocompletar la raza (Nueva Cita y Editar) | `GET breeds/list/all` |
| Foto de la mascota según su raza | `GET breed/{raza}/images/random` |

### Navegación (Safe Args)
Todas las pantallas navegan con las clases que genera Safe Args a partir de `nav_graph.xml`. No se usan IDs sueltos:

```kotlin
findNavController().navigate(HomeFragmentDirections.actionHomeToDetail(appointment.id))
// en el destino:
private val args: AppointmentDetailFragmentArgs by navArgs()   // args.appointmentId
```

| Desde | Acción | Hacia | Después, el botón atrás… |
|---|---|---|---|
| Login | `LoginFragmentDirections.actionLoginToHome()` | Home | …sale de la app (el Login sale del historial) |
| Home | `HomeFragmentDirections.actionHomeToNewAppointment()` | Nueva Cita | …vuelve al Home |
| Home | `HomeFragmentDirections.actionHomeToDetail(appointmentId)` | Detalle | …vuelve al Home |
| Nueva Cita | `NewAppointmentFragmentDirections.actionNewAppointmentToHome()` (tras guardar) | Home | …sale de la app (el formulario sale del historial) |
| Nueva Cita | flecha atrás → `findNavController().navigateUp()` | Home | — |
| Detalle | `AppointmentDetailFragmentDirections.actionDetailToEdit(appointmentId)` | Editar | …vuelve al Detalle |
| Detalle | `AppointmentDetailFragmentDirections.actionDetailToHome()` (tras eliminar) | Home | …sale de la app (la cita eliminada sale del historial) |
| Detalle | flecha atrás → `findNavController().navigateUp()` | Home | — |
| Editar | `EditAppointmentFragmentDirections.actionEditToHome()` (tras editar) | Home | …sale de la app |
| Editar | flecha atrás → `findNavController().navigateUp()` | Detalle | — |

## Cómo correr el proyecto
1. Clonar: `git clone https://github.com/JuanCortesRo/equipoOcho.git`. Luego `git checkout develop`.
2. En Android Studio: **File → Open**, elegir la carpeta del proyecto y esperar el *Gradle Sync*. Android Studio crea `local.properties` con la ruta de tu SDK.
3. Requisitos: SDK de Android con **API 37** y JDK 21 o superior (el JBR de Android Studio sirve).
4. Ejecutar en un emulador o dispositivo con **API 26 o superior**. Para probar la huella en el emulador:
   - Registra una huella en *Settings → Security*.
   - Usa *Extended controls → Fingerprint → Touch sensor*.

Para compilar por consola: `./gradlew assembleDebug`.

## Forma de trabajo
Las convenciones están en [CONTRIBUTING.md](CONTRIBUTING.md).
