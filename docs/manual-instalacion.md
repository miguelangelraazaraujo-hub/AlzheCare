# AlzheCare – Manual de instalación y puesta en marcha

## 1. Introducción

Este documento describe los requisitos y los pasos necesarios para instalar y ejecutar AlzheCare en un entorno local.

La aplicación está compuesta por un frontend desarrollado con React y Vite, un backend desarrollado con Spring Boot y una base de datos MariaDB.

## 2. Requisitos previos

Antes de comenzar, se necesitan las siguientes herramientas:

| Herramienta | Requisito |
|---|---|
| Node.js | Versión compatible con las dependencias del proyecto |
| npm | Incluido con Node.js |
| Java | JDK 21 |
| MariaDB | Versión compatible con el proyecto |
| Git | Opcional, para clonar el repositorio |
| Visual Studio Code | Opcional, como editor de desarrollo |

Se recomienda comprobar las instalaciones desde una terminal:

```bash
node --version
npm --version
java --version
git --version
```

**Captura 1.** Comprobación de las herramientas instaladas.

![Comprobación de requisitos](../screenshots/instalacion/requisitos.png)

## 3. Obtener el código fuente

Clonar el repositorio:

```bash
git clone https://github.com/miguelangelraazaraujo-hub/AlzheCare.git
```

Acceder a la carpeta del proyecto:

```bash
cd AlzheCare
```

Abrir el proyecto con el editor:

```bash
code .
```

**Captura 2.** Estructura del proyecto abierta en Visual Studio Code.

![Estructura del proyecto](../screenshots/instalacion/estructura-proyecto.png)

## 4. Configuración de la base de datos

### 4.1. Iniciar MariaDB

Iniciar el servicio de MariaDB y acceder al cliente de administración de bases de datos utilizado.

### 4.2. Crear la base de datos

Crear la base de datos destinada a AlzheCare utilizando el nombre configurado en el backend.

```sql
CREATE DATABASE nombre_base_datos;
```

El nombre del ejemplo debe sustituirse por el configurado en el proyecto.

### 4.3. Crear las tablas

Ejecutar los scripts SQL de creación y actualización de tablas correspondientes a la versión actual del proyecto.

Comprobar que las tablas, claves primarias, claves foráneas y restricciones se han creado correctamente.

**Captura 3.** Base de datos y tablas de AlzheCare en el gestor de MariaDB.

![Base de datos](../screenshots/instalacion/base-datos.png)

## 5. Configuración del backend

### 5.1. Configurar la conexión

Acceder a la carpeta:

```text
backend/
```

Configurar las propiedades de conexión a MariaDB mediante el mecanismo de configuración utilizado por el proyecto.

Deben establecerse, como mínimo:

- URL JDBC de la base de datos.
- Usuario de conexión.
- Contraseña de conexión.
- Clave secreta para JWT.

Las credenciales y claves privadas deben mantenerse fuera del repositorio.

### 5.2. Configurar la clave JWT

En Windows PowerShell se puede generar una clave aleatoria de 32 bytes codificada en Base64:

```powershell
$bytes = New-Object byte[] 32

$rng = [System.Security.Cryptography.RNGCryptoServiceProvider]::new()
$rng.GetBytes($bytes)
$rng.Dispose()

[Convert]::ToBase64String($bytes)
```

Configurar el resultado como variable de entorno:

```powershell
$env:JWT_SECRET="TU_CLAVE_BASE64_GENERADA"
```

La clave debe cumplir los requisitos establecidos por la implementación de JWT del backend.

### 5.3. Compilar y ejecutar

Desde la carpeta `backend/`, ejecutar:

```powershell
.\mvnw.cmd clean compile
```

Si la compilación finaliza correctamente, iniciar Spring Boot:

```powershell
.\mvnw.cmd clean spring-boot:run
```

Por defecto, el backend estará disponible en:

```text
http://localhost:8080
```

**Captura 4.** Backend iniciado correctamente desde la terminal.

![Backend iniciado](../screenshots/instalacion/backend-iniciado.png)

## 6. Configuración del frontend

### 6.1. Instalar dependencias

Abrir una segunda terminal y acceder a:

```bash
cd frontend
```

Instalar las dependencias:

```bash
npm install
```

### 6.2. Configurar la dirección de la API

Comprobar la configuración utilizada por el frontend para conectarse al backend.

En el entorno local, la dirección del backend debe coincidir con la dirección y el puerto donde se está ejecutando Spring Boot.

Si se utiliza una variable de entorno para esta configuración, debe establecerse conforme a los nombres definidos en el proyecto.

### 6.3. Ejecutar el frontend

Iniciar el servidor de desarrollo:

```bash
npm run dev
```

Vite mostrará una dirección local similar a:

```text
http://localhost:5173/
```

Abrir esa dirección en el navegador.

**Captura 5.** Frontend ejecutándose correctamente.

![Frontend iniciado](../screenshots/instalacion/frontend-iniciado.png)

## 7. Comprobación de funcionamiento

Para comprobar que la instalación es correcta:

1. Verificar que MariaDB está iniciado.
2. Comprobar que el backend se ha iniciado sin errores.
3. Comprobar que el frontend se muestra en el navegador.
4. Acceder a la página de bienvenida.
5. Consultar la sección pública de categorías.
6. Comprobar que se cargan los datos desde el backend.
7. Registrar un usuario de prueba.
8. Iniciar sesión.
9. Acceder al área privada.

**Captura 6.** Página de bienvenida después de completar la instalación.

![Aplicación iniciada](../screenshots/instalacion/aplicacion-iniciada.png)

## 8. Construcción de producción

Para generar la versión optimizada del frontend:

```bash
npm run build
```

Para previsualizar la versión generada:

```bash
npm run preview
```

La dirección local de previsualización se muestra en la terminal.

## 9. Detener la aplicación

Para detener el frontend o el backend, utilizar:

```text
Ctrl + C
```

El servicio de MariaDB puede detenerse mediante el sistema de administración correspondiente.

## 10. Problemas habituales

| Problema | Comprobación |
|---|---|
| El frontend no inicia | Comprobar Node.js, npm y las dependencias instaladas. |
| Error de conexión con MariaDB | Comprobar que el servicio está iniciado y que las credenciales son correctas. |
| Error al iniciar Spring Boot | Revisar la configuración de conexión, las variables de entorno y los registros de la aplicación. |
| Error de validación del esquema | Comprobar que las tablas y columnas de MariaDB coinciden con las entidades JPA. |
| Error de autenticación JWT | Comprobar que la clave JWT está configurada correctamente. |
| El frontend no obtiene datos | Comprobar que el backend está activo y que la dirección de la API es correcta. |

## 11. Directorio de capturas

Las imágenes de este manual se almacenarán en:

```text
screenshots/instalacion/
```

Capturas previstas:

- `requisitos.png`
- `estructura-proyecto.png`
- `base-datos.png`
- `backend-iniciado.png`
- `frontend-iniciado.png`
- `aplicacion-iniciada.png`