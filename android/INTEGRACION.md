# Incorporar AlzheCare Android al repositorio

1. Descomprime este paquete.
2. Copia la carpeta `android/` en la raíz del repositorio AlzheCare, al mismo nivel que `backend/`, `frontend/` y `docs/`.
3. No reemplaces ni muevas ninguna de las carpetas existentes.
4. Abre `android/` desde Android Studio.
5. Espera a que se descarguen las dependencias y se sincronice Gradle.
6. Arranca MariaDB y el backend Spring Boot como haces habitualmente.
7. Ejecuta la aplicación en un emulador Android.

En el emulador, `10.0.2.2` apunta al ordenador anfitrión. Si utilizas un móvil físico, modifica `API_BASE_URL` en `android/app/build.gradle.kts` para utilizar la IP local del ordenador.

La app se ha implementado contra los endpoints existentes. Si más adelante se amplía el backend, los nuevos contratos se incorporarán en `app/src/main/java/com/alzhecare/data/ApiClient.kt` y sus modelos en `model/Models.kt`; las pantallas se mantienen separadas mediante `AlzheCareViewModel`.


## Compatibilidad con Java 25

El proyecto utiliza Gradle 9.1.0 y Android Gradle Plugin 9.0.1 para permitir ejecutar Gradle con Gradle JVM 25. La aplicación sigue generando bytecode Java/Kotlin compatible con JVM 17, independiente de la JVM que ejecuta Gradle. AGP 9 incorpora Kotlin, por lo que no se aplica `org.jetbrains.kotlin.android`.
