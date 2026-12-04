# AlzheCare Android

Aplicación Android nativa en Kotlin que consume la API REST existente de AlzheCare. Se trata de una version reducida de la app web para la entrega final del proyecto. Capturas del funcionamiento en [Capturas android](../screenshots/android/)

## Tecnologías

- Kotlin y AndroidX
- Gradle 9.6.0 y Android Gradle Plugin 9.0.1, compatibles con Gradle JVM 25
- MVVM con `AlzheCareViewModel` como intermediario entre las pantallas y la capa de datos
- XML Views para acceso, biblioteca y perfil
- Jetpack Compose en `MainActivity`
- OkHttp y Gson para la API REST
- EncryptedSharedPreferences para conservar el JWT

## Abrir en Android Studio

1. Abre Android Studio y selecciona **Open**.
2. Selecciona la carpeta `android` (la carpeta que contiene `settings.gradle.kts`).
3. Espera a que Gradle sincronice las dependencias.
4. Ejecuta un emulador Android y arranca el backend Spring Boot en el puerto `8080`.
5. Ejecuta la aplicación.

La URL de desarrollo está definida en `app/build.gradle.kts` como `http://10.0.2.2:8080/`, que permite al emulador Android acceder al `localhost` del ordenador. Para un dispositivo físico, cambia `API_BASE_URL` por la IP local del ordenador, manteniendo el backend accesible desde la red.


## Ajustes de esta versión

- Corregido el filtrado por categorías: `ArticlesActivity` conserva una referencia directa al campo de búsqueda y evita resolverlo desde el `CheckBox`.
- Las peticiones de artículos anteriores se cancelan al cambiar la búsqueda o las categorías para impedir que resultados antiguos reemplacen a los actuales.
- Se ha reforzado el peso tipográfico de los textos, campos y botones de los layouts XML mediante Montserrat en negrita.

## Funcionalidades incluidas

- Inicio público realizado con Jetpack Compose.
- Inicio de sesión y registro con selección de rol.
- Consulta de categorías.
- Consulta, búsqueda y filtrado de artículos.
- Visualización del contenido del artículo.
- Consulta y actualización del perfil.
- Cambio de contraseña.
- Verificación de contraseña y eliminación de cuenta.
- Cierre de sesión y limpieza de token ante respuestas HTTP 401.

## Integración con el backend

La comunicación se centraliza en `data/ApiClient.kt`. Los DTO de `model/Models.kt` reflejan los nombres JSON del backend actual. Si se incorporan endpoints nuevos, se añadirán aquí y en los modelos/repositorios correspondientes, sin acoplar las pantallas a las rutas HTTP.

No se implementan operaciones de escritura de artículos o categorías porque el backend actual solo expone consulta para esos recursos. Tampoco se utiliza `mensaje_contacto`, ya que no tiene funcionalidad implementada en el servidor.

## Notas de configuración

- El manifiesto permite HTTP sin cifrar para desarrollo local. Antes de publicar la app debe utilizarse HTTPS y retirarse `usesCleartextTraffic`.
- El token se guarda mediante `EncryptedSharedPreferences`.
- `minSdk` 26, `compileSdk` 35 y Java 17 como destino de compilación Android.
- La interfaz utiliza la paleta, los logotipos y la tipografía Montserrat del frontend. La fuente WOFF2 original se ha convertido a TTF para Android.

## Estructura

```text
android/
├── app/
│   └── src/main/
│       ├── java/com/alzhecare/
│       │   ├── data/
│       │   ├── model/
│       │   └── ui/
│       └── res/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

El script `gradlew` incluido descarga Gradle 9.6.0 la primera vez que se ejecuta (requiere conexión a Internet). Esta versión permite ejecutar Gradle con Java 25. Android Gradle Plugin 9.0.1 incorpora soporte Kotlin, por lo que ya no se aplica `org.jetbrains.kotlin.android`; se mantiene el complemento del compilador de Compose. En Windows se puede utilizar `gradlew.bat`. No se ha incluido un `gradle-wrapper.jar` binario; los scripts realizan el arranque de Gradle directamente.
