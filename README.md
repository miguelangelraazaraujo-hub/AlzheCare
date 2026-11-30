 # AlzheCare – Tercera entrega: Búsqueda, Filtrado y Mejora de la Interfaz

Aplicación orientada a proporcionar información y asistencia a personas con Alzheimer, sus familiares y cuidadores.

Esta tercera entrega amplía AlzheCare mediante la consulta funcional de artículos, la búsqueda textual y el filtrado por categorías. También incorpora mejoras en la experiencia de usuario, la navegación, la accesibilidad y la adaptación de la interfaz a diferentes tamaños de pantalla. Asimismo, se amplían las funcionalidades de gestión de usuarios, incluyendo la modificación de datos personales, el cambio de contraseña, la eliminación definitiva de cuentas y la gestión de sesiones autenticadas.

---

## Table of Contents

1. [Información general](#1-información-general)
2. [Funcionalidades implementadas](#2-funcionalidades-implementadas)
3. [Tecnologías utilizadas](#3-tecnologías-utilizadas)
4. [Instalación y ejecución](#4-instalación-y-ejecución)
5. [Usabilidad y diseño](#5-usabilidad-y-diseño)
6. [Arquitectura y navegación](#6-arquitectura-y-navegación)
7. [Autenticación y gestión de usuarios](#7-autenticación-y-gestión-de-usuarios)
8. [Prototipado](#8-prototipado)
9. [Ejecutando las pruebas](#9-ejecutando-las-pruebas)
10. [Estado del proyecto y próximas entregas](#10-estado-del-proyecto-y-próximas-entregas)
11. [Documentación complementaria](#11-documentación-complementaria)
12. [Desarrollo](#12-desarrollo)

---

## 1. Información general

AlzheCare es una aplicación diseñada para facilitar el acceso a información sobre la enfermedad de Alzheimer y ofrecer un espacio de apoyo a pacientes, familiares y cuidadores.

La aplicación se divide en dos áreas principales:

- **Área pública:** permite consultar información relacionada con el Alzheimer, sus cuidados, tratamientos, asistencia y noticias, sin necesidad de registrarse.
- **Área personal:** ofrece funcionalidades privadas para usuarios registrados, diferenciando entre pacientes y cuidadores mediante un sistema de roles.

### Tercera entrega: Búsqueda, Filtrado y Mejora de la Interfaz

En esta fase se amplía el desarrollo de las entregas anteriores, centrándose en hacer funcional la consulta de contenidos, mejorar la experiencia de navegación y ampliar las funcionalidades de gestión de usuarios.

Los objetivos principales han sido:

- Implementar la consulta funcional de artículos y categorías.
- Incorporar un buscador de artículos.
- Permitir aplicar varios filtros de categoría simultáneamente.
- Mostrar los filtros activos y permitir eliminarlos individualmente.
- Añadir paginación y carga progresiva de resultados.
- Mejorar los estados de carga, error y ausencia de resultados.
- Incorporar un sistema global de notificaciones.
- Mejorar la adaptación de la interfaz a dispositivos móviles y pantallas de mayor tamaño.
- Reforzar la accesibilidad de los componentes interactivos.
- Optimizar la carga de recursos y la tipografía.
- Implementar la consulta y modificación de los datos personales.
- Incorporar la verificación de contraseña y el cambio de contraseña.
- Controlar los intentos fallidos de verificación mediante un bloqueo temporal.
- Implementar la eliminación definitiva de cuentas.
- Mejorar la gestión de sesiones mediante la detección de tokens inválidos o expirados.

**Estado del proyecto:** en desarrollo. La tercera entrega amplía la funcionalidad de consulta de contenidos y gestión de cuentas, manteniendo la arquitectura de autenticación y las áreas pública y privada.

---

## 2. Funcionalidades implementadas

### Área pública

- **Página de bienvenida:** acceso al área informativa, inicio de sesión y registro.
- **Inicio público:** información introductoria, categorías, buscador visual, artículos destacados y noticias.
- **Navegación pública:** menú para acceder a las principales secciones informativas.
- **Consulta de categorías:** visualización de las categorías disponibles.
- **Listado de artículos:** consulta de artículos mediante la conexión con el backend.
- **Buscador:** búsqueda textual de contenidos.
- **Filtros por categorías:** selección y combinación de varias categorías.
- **Gestión de filtros activos:** visualización y eliminación individual de filtros.
- **Limpieza de filtros:** restablecimiento de los criterios de búsqueda.
- **Paginación adaptativa:** distribución de resultados en páginas o bloques de carga.
- **Estados de consulta:** indicadores de carga, errores y ausencia de resultados.

### Autenticación y registro

- Inicio de sesión conectado con el backend.
- Registro de usuarios en dos pasos.
- Selección del rol de paciente o cuidador.
- Autenticación mediante JWT.
- Almacenamiento de contraseñas mediante BCrypt.
- Restauración de sesión al iniciar la aplicación.
- Detección de tokens inválidos o expirados.
- Notificación y redirección cuando la sesión deja de ser válida.
- Cierre de sesión con confirmación.

### Área privada

- **Inicio privado:** página principal para usuarios autenticados.
- **Identificación del usuario:** visualización del nombre y del rol.
- **Navegación privada:** accesos a inicio, categorías y más opciones.
- **Apartado Más:** acceso a gestión de datos personales, ayuda, contacto y cierre de sesión.
- **Gestión de datos personales:** acceso centralizado al perfil y a las opciones de seguridad.
- **Consulta del perfil:** visualización de los datos del usuario autenticado.
- **Actualización del perfil:** modificación del nombre, apellidos y correo electrónico.
- **Cambio de contraseña:** actualización de la contraseña mediante verificación previa.
- **Control de intentos fallidos:** máximo de tres intentos consecutivos y bloqueo temporal de cinco minutos.
- **Eliminación de cuenta:** eliminación definitiva tras verificar la contraseña y confirmar la operación.
- **Protección de rutas:** acceso privado condicionado a una sesión autenticada y un rol autorizado.

Actualmente, pacientes y cuidadores comparten la misma estructura de navegación y la misma página de inicio privada. La diferenciación de contenidos y herramientas específicas para cada perfil se abordará en futuras fases.

### Apariencia y personalización

- Modo claro y oscuro.
- Conservación de la preferencia de tema.
- Logotipo adaptable al tema seleccionado.
- Componentes reutilizables.
- Diseño responsive.
- Sistema global de notificaciones.
- Tipografía Montserrat incorporada localmente en formato WOFF2.
- Carga diferida de componentes para reducir los recursos iniciales.

Algunas secciones cuentan con estructura de navegación, pero todavía muestran contenido provisional.

---

## 3. Tecnologías utilizadas

### Frontend

- [React](https://react.dev/) – Construcción de la interfaz mediante componentes.
- [Vite](https://vite.dev/) – Desarrollo y construcción del frontend.
- [React Router](https://reactrouter.com/) – Gestión de rutas y navegación.
- [JavaScript](https://developer.mozilla.org/es/docs/Web/JavaScript) – Lógica de los componentes y comunicación con el backend.
- [CSS](https://developer.mozilla.org/es/docs/Web/CSS) – Estilos, distribución y temas visuales.
- [Lucide React](https://lucide.dev/) – Iconografía.
- **Context API** – Gestión de estados globales como autenticación, tema y notificaciones.

### Backend

- [Java 21](https://www.oracle.com/java/) – Lenguaje del servidor.
- [Spring Boot](https://spring.io/projects/spring-boot) – Construcción de la API REST.
- [Spring Security](https://spring.io/projects/spring-security) – Seguridad y protección de recursos.
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa) – Acceso y persistencia de datos.
- [Hibernate](https://hibernate.org/) – ORM utilizado para mapear las entidades Java a la base de datos.
- **JWT** – Gestión de autenticación mediante tokens.
- **BCrypt** – Protección de contraseñas.

### Base de datos y herramientas

- [MariaDB](https://mariadb.org/) – Sistema gestor de bases de datos relacional.
- [Node.js](https://nodejs.org/) y [npm](https://www.npmjs.com/) – Entorno y gestor de dependencias del frontend.
- [Maven](https://maven.apache.org/) – Gestión de dependencias y construcción del backend.
- [Git](https://git-scm.com/) – Control de versiones.
- **Visual Studio Code** – Editor utilizado durante el desarrollo.

Las versiones concretas de las dependencias pueden consultarse en `frontend/package.json` y en el archivo `backend/pom.xml`.

---

## 4. Instalación y ejecución

Para ejecutar AlzheCare en un entorno local es necesario iniciar el backend, el frontend y una instancia de MariaDB.

Los requisitos e instrucciones detalladas, acompañados de capturas de pantalla, se encuentran en el documento:

**[Manual de instalación](docs/manual-instalacion.md)**

### Requisitos previos

- Node.js y npm.
- Java 21.
- MariaDB.
- Git, si se desea clonar el repositorio.
- Un editor de código, como Visual Studio Code.

### Resumen de instalación

Clonar el repositorio:

```bash
git clone URL_DEL_REPOSITORIO
cd AlzheCare
```

Configurar la base de datos y las variables de entorno necesarias para el backend. La clave JWT debe generarse y configurarse como variable de entorno, evitando incluir secretos en el repositorio.

Ejecutar el backend desde `backend/`:

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd spring-boot:run
```

Instalar las dependencias del frontend desde `frontend/`:

```bash
npm install
```

Iniciar el frontend en modo desarrollo:

```bash
npm run dev
```

Para generar y previsualizar la versión de producción:

```bash
npm run build
npm run preview
```

Por defecto, el backend se ejecuta en `http://localhost:8080` y Vite muestra la dirección local del frontend en la terminal.

**Importante:** para utilizar el registro, el inicio de sesión, la consulta de artículos y la gestión de cuentas, el backend y MariaDB deben estar funcionando correctamente. El frontend se comunica con el backend mediante la API REST y no accede directamente a la base de datos.

---

## 5. Usabilidad y diseño

AlzheCare está concebida para usuarios con diferentes necesidades y niveles de familiaridad con la tecnología. Se prioriza una interfaz sencilla, intuitiva y accesible.

### Usabilidad actual

La aplicación cuenta con dos entornos diferenciados:

- **Entorno público:** acceso a información general sin necesidad de crear una cuenta.
- **Entorno privado:** acceso a funcionalidades destinadas a usuarios registrados.

Se aplican los siguientes criterios:

- Navegación clara y sencilla.
- Organización visual de los contenidos.
- Acceso intuitivo a las diferentes secciones.
- Distribución de elementos que facilite la lectura.
- Componentes reutilizables.
- Separación entre funcionalidades públicas y privadas.
- Identificación visual del usuario y su rol.
- Búsqueda y filtrado de contenidos.
- Identificación de filtros activos.
- Mensajes informativos para errores y ausencia de resultados.
- Acceso centralizado a las opciones de gestión de cuenta.
- Confirmación de acciones sensibles.
- Información clara sobre errores de autenticación y expiración de sesión.

### Accesibilidad

Dado que AlzheCare está dirigida también a personas con Alzheimer y usuarios de edad avanzada, se consideran los siguientes criterios:

- Textos claros y fáciles de comprender.
- Tamaños de fuente adecuados.
- Contraste suficiente entre texto y fondo.
- Botones y elementos interactivos identificables.
- Navegación sencilla y consistente.
- Evitar la sobrecarga de información.
- Estructura visual coherente.
- Etiquetas y atributos accesibles.
- Información comprensible sobre los estados de la aplicación.
- Indicadores de foco para navegación mediante teclado.
- Confirmación antes de acciones irreversibles.
- Diferenciación visual de las acciones destructivas.

### Aspecto visual

La identidad visual sigue una estética sanitaria, moderna y cercana.

| Elemento | Color | Uso |
|---|---|---|
| Primario | `#4658D9` | Botones principales y navegación activa |
| Secundario | `#8067D9` | Elementos destacados |
| Apoyo | `#009F91` | Acciones positivas |
| Fondo | `#F5F7FC` | Fondo general |
| Texto principal | `#19233B` | Títulos y contenido |
| Éxito | `#16845B` | Confirmaciones |
| Advertencia | `#E6A11A` | Avisos preventivos |
| Error | `#D94343` | Errores y acciones destructivas |

La tipografía seleccionada es **Montserrat**, incorporada como recurso local WOFF2. También se ofrece un modo oscuro con fondos azul oscuro, superficies diferenciadas y textos claros.

---

## 6. Arquitectura y navegación

La aplicación se organiza en dos proyectos independientes que se comunican mediante una API REST.

### Estructura general

```text
AlzheCare/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── frontend/
│   ├── public/
│   │   └── fonts/
│   │       └── montserrat-variable.woff2
│   │
│   ├── src/
│   │   ├── assets/
│   │   ├── components/
│   │   ├── contexts/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── App.jsx
│   │   └── main.jsx
│   │
│   └── package.json
│
├── docs/
└── README.md
```

La estructura representa las carpetas principales del proyecto.

### Navegación pública

| Ruta | Página | Estado |
|---|---|---|
| `/` | Bienvenida | Implementada |
| `/bienvenida` | Bienvenida | Implementada |
| `/publico` | Inicio público | Implementada |
| `/publico/categorias` | Categorías y consulta de artículos | Implementada |
| `/publico/busqueda` | Buscador | Redirige a categorías |
| `/publico/resultados` | Resultados | Redirige a categorías |
| `/publico/articulo/:id` | Detalle de artículo | Estructura provisional |
| `/publico/ayuda` | Ayuda | Estructura provisional |

El inicio público y la consulta de categorías están disponibles para visitantes y usuarios autenticados.

### Navegación de autenticación

| Ruta | Página | Estado |
|---|---|---|
| `/login` | Inicio de sesión | Implementada |
| `/registro` | Selección de tipo de usuario | Implementada |
| `/registro/:rol` | Formulario de registro | Implementada |

### Navegación privada

| Ruta | Página | Estado |
|---|---|---|
| `/inicio` | Inicio privado | Implementada |
| `/categorias` | Categorías | Redirige a la sección pública |
| `/mas` | Más opciones | Implementada |
| `/gestion-datos-personales` | Gestión de datos personales | Implementada |
| `/perfil` | Perfil y datos personales | Implementada |
| `/cambiar-contrasena` | Cambio de contraseña | Implementada |
| `/eliminar-cuenta` | Eliminación de cuenta | Implementada |
| `/ayuda` | Ayuda | Estructura provisional |
| `/contacto` | Contacto | Estructura provisional |

### Control de acceso

Se utilizan componentes de control de rutas:

- **RequireAuth:** protege las rutas privadas, comprueba la existencia de una sesión válida y verifica los roles autorizados.
- **GuestRoute:** controla el acceso a páginas destinadas a visitantes o usuarios no autenticados.

Los roles definidos en el backend son `PATIENT` y `CAREGIVER`.

### Consulta y filtrado de contenidos

La página de categorías centraliza la consulta de artículos y permite combinar criterios de búsqueda:

- Obtención de categorías desde el backend.
- Consulta de artículos.
- Búsqueda mediante texto.
- Selección de múltiples categorías.
- Actualización de resultados según los filtros.
- Eliminación individual de filtros.
- Limpieza de todos los filtros.
- Conservación de criterios de búsqueda en los parámetros de la URL.
- Paginación adaptada al tamaño de pantalla.

---

## 7. Autenticación y gestión de usuarios

El sistema de autenticación se basa en Spring Security y JWT. En esta entrega se amplía con funcionalidades de actualización de datos personales, cambio de contraseña, eliminación de cuenta y gestión de sesiones.

### Registro de usuarios

El proceso se divide en dos pasos:

1. Selección del tipo de usuario: paciente o cuidador.
2. Cumplimentación del formulario correspondiente y envío de los datos al backend.

### Inicio de sesión

El usuario introduce sus credenciales. El frontend envía una petición al backend, que comprueba los datos y devuelve el token y la información necesaria para gestionar la sesión.

### Gestión de sesión

- El backend genera un token tras autenticar correctamente al usuario.
- El frontend conserva el token para las siguientes peticiones.
- Las peticiones protegidas incluyen el token.
- El backend valida el token antes de permitir el acceso a recursos privados.
- Al iniciar la aplicación se comprueba si existe una sesión que pueda restaurarse.
- Se detectan respuestas de autenticación no válida y tokens expirados.
- Cuando la sesión deja de ser válida, se limpia la información de autenticación y se informa al usuario.
- El usuario puede cerrar sesión desde el apartado correspondiente.

Actualmente, el token se conserva en `localStorage`. Su almacenamiento se revisará durante la adaptación a Capacitor.

### Roles de usuario

| Rol | Descripción |
|---|---|
| `PATIENT` | Persona con Alzheimer que utiliza la aplicación. |
| `CAREGIVER` | Familiar, asistente o cuidador que utiliza la aplicación. |

Ambos roles pueden autenticarse y acceder al área privada. La incorporación de herramientas específicas para cada perfil se desarrollará progresivamente.

### Gestión del perfil

Los usuarios autenticados pueden consultar y modificar sus datos personales:

- Consulta de nombre, apellidos y correo electrónico.
- Actualización de nombre y apellidos.
- Actualización del correo electrónico.
- Validación de los datos enviados al backend.
- Comprobación de disponibilidad del correo electrónico.
- Actualización de la información de sesión.
- Renovación del token tras modificar el perfil.

### Cambio de contraseña

La aplicación permite cambiar la contraseña desde la sección Seguridad de Gestión de datos personales o desde las acciones relacionadas del perfil.

El proceso incorpora:

- Verificación de la contraseña actual.
- Comprobación mediante BCrypt en el backend.
- Validación de la nueva contraseña.
- Confirmación de la nueva contraseña en el frontend.
- Almacenamiento de la nueva contraseña mediante BCrypt.
- Notificaciones sobre el resultado.

### Verificación de contraseña y control de intentos

La verificación de contraseña incorpora un mecanismo de control:

- Se contabilizan los intentos incorrectos.
- Se permiten tres intentos consecutivos.
- Tras alcanzar el límite, la verificación queda bloqueada durante cinco minutos.
- Durante el bloqueo no se permiten nuevas verificaciones.
- Al finalizar el bloqueo, el contador se reinicia.
- Una verificación correcta reinicia el contador.

Este mecanismo se utiliza en operaciones sensibles, como el cambio de contraseña y la eliminación de cuenta.

### Eliminación de cuenta

El usuario puede eliminar definitivamente su cuenta desde Gestión de datos personales o desde el perfil.

El proceso incorpora:

- Advertencia sobre la irreversibilidad de la acción.
- Solicitud y verificación de la contraseña actual.
- Confirmación explícita de la eliminación.
- Eliminación del registro del usuario en la base de datos.
- Cierre de sesión y redirección al área pública.
- Conservación de los mensajes de contacto asociados, desvinculándolos del usuario eliminado.

### Endpoints de autenticación y gestión de usuarios

| Método | Endpoint | Función |
|---|---|---|
| POST | `/api/auth/register` | Registrar un nuevo usuario. |
| POST | `/api/auth/login` | Autenticar un usuario. |
| GET | `/api/auth/me` | Obtener la información del usuario autenticado. |
| GET | `/api/users/me` | Consultar los datos del perfil. |
| PUT | `/api/users/me` | Actualizar los datos personales. |
| POST | `/api/users/me/verify-password` | Verificar la contraseña y controlar los intentos. |
| PUT | `/api/users/me/password` | Cambiar la contraseña. |
| DELETE | `/api/users/me` | Eliminar definitivamente la cuenta. |

La seguridad del backend se apoya en Spring Security, JWT y BCrypt. Las contraseñas no se almacenan en texto plano.

---

## 8. Prototipado

Durante esta tercera entrega se ha ampliado la interfaz inicial, incorporando la consulta funcional de contenidos, los filtros, la gestión de cuentas y mejoras en la presentación de la información.

Las siguientes capturas muestran el estado visual de las principales secciones. Las imágenes se almacenarán en la carpeta `screenshots/`.

### Página de bienvenida

<table>
  <tr>
    <td align="center">
      <img src="screenshots/bienvenida.png" width="300">
      <br><b>Slide de bienvenida 1</b>
    </td>
    <td align="center">
      <img src="screenshots/bienvenida2.png" width="300">
      <br><b>Slide de bienvenida 2</b>
    </td>
    <td align="center">
      <img src="screenshots/bienvenida3.png" width="300">
      <br><b>Slide de bienvenida 3</b>
    </td>
  </tr>
</table>

### Opciones de acceso

<table align="center">
  <tr>
    <td align="center">
      <img src="screenshots/opciones-entrada.png" width="300">
      <br><b>Opciones de entrada: invitado, login o registro</b>
    </td>
  </tr>
</table>

### Inicio público

<table align="center">
  <tr>
    <td align="center">
      <img src="screenshots/inicio-publico.png" width="300">
      <br><b>Inicio público como invitado</b>
    </td>
  </tr>
</table>

### Consulta de categorías y búsqueda

<table>
  <tr>
    <td align="center">
      <img src="screenshots/categorias-busqueda.png" width="300">
      <br><b>Consulta de artículos y búsqueda</b>
    </td>
    <td align="center">
      <img src="screenshots/filtros-activos.png" width="300">
      <br><b>Filtros activos</b>
    </td>
    <td align="center">
      <img src="screenshots/resultados-paginacion.png" width="300">
      <br><b>Resultados y paginación</b>
    </td>
  </tr>
</table>

### Registro e inicio de sesión

<table>
  <tr>
    <td align="center">
      <img src="screenshots/login.png" width="300">
      <br><b>Inicio de sesión</b>
    </td>
    <td align="center">
      <img src="screenshots/registro-roles.png" width="300">
      <br><b>Selección de rol</b>
    </td>
    <td align="center">
      <img src="screenshots/registro.png" width="300">
      <br><b>Registro de usuario</b>
    </td>
  </tr>
</table>

### Inicio privado

<table align="center">
  <tr>
    <td align="center">
      <img src="screenshots/inicio-privado.png" width="300">
      <br><b>Inicio privado de AlzheCare</b>
    </td>
  </tr>
</table>

### Perfil y gestión de datos personales

<table>
  <tr>
    <td align="center">
      <img src="screenshots/perfil.png" width="300">
      <br><b>Perfil del usuario</b>
    </td>
    <td align="center">
      <img src="screenshots/gestion-datos-personales.png" width="300">
      <br><b>Gestión de datos personales</b>
    </td>
    <td align="center">
      <img src="screenshots/actualizacion-perfil.png" width="300">
      <br><b>Actualización del perfil</b>
    </td>
  </tr>
</table>

### Cambio de contraseña

<table>
  <tr>
    <td align="center">
      <img src="screenshots/verificacion-contrasena.png" width="300">
      <br><b>Verificación de contraseña</b>
    </td>
    <td align="center">
      <img src="screenshots/cambio-contrasena.png" width="300">
      <br><b>Formulario de cambio de contraseña</b>
    </td>
    <td align="center">
      <img src="screenshots/bloqueo-verificacion-contrasena.png" width="300">
      <br><b>Bloqueo temporal de verificación</b>
    </td>
  </tr>
</table>

### Eliminación de cuenta

<table>
  <tr>
    <td align="center">
      <img src="screenshots/eliminar-cuenta.png" width="300">
      <br><b>Advertencia de eliminación</b>
    </td>
    <td align="center">
      <img src="screenshots/confirmacion-eliminar-cuenta.png" width="300">
      <br><b>Confirmación de eliminación</b>
    </td>
    <td align="center">
      <img src="screenshots/eliminacion-cuenta-notificacion.png" width="300">
      <br><b>Resultado de la eliminación</b>
    </td>
  </tr>
</table>

### Gestión de sesión

<table>
  <tr>
    <td align="center">
      <img src="screenshots/sesion-expirada.png" width="300">
      <br><b>Notificación de sesión expirada</b>
    </td>
    <td align="center">
      <img src="screenshots/redireccion-sesion-expirada.png" width="300">
      <br><b>Redirección tras expirar la sesión</b>
    </td>
  </tr>
</table>

### Navegación y modo oscuro

<table>
  <tr>
    <td align="center">
      <img src="screenshots/inicio-privado-dark.png" width="300">
      <br><b>Inicio privado en modo oscuro</b>
    </td>
    <td align="center">
      <img src="screenshots/inicio-publico-dark.png" width="300">
      <br><b>Inicio público en modo oscuro</b>
    </td>
    <td align="center">
      <img src="screenshots/mas-opciones-dark.png" width="300">
      <br><b>Más opciones en modo oscuro</b>
    </td>
  </tr>
</table>

### Notificaciones y adaptación a dispositivos

<table>
  <tr>
    <td align="center">
      <img src="screenshots/notificaciones-estados.png" width="300">
      <br><b>Notificaciones y estados de consulta</b>
    </td>
    <td align="center">
      <img src="screenshots/responsive-categorias.png" width="300">
      <br><b>Vista responsive de categorías</b>
    </td>
  </tr>
</table>

---

## 9. Ejecutando las pruebas

Las comprobaciones de esta entrega se centran en verificar el frontend, la comunicación con el backend, la autenticación, la gestión de usuarios y las funcionalidades de consulta y filtrado.

### Comprobaciones del frontend

- Inicio correcto mediante `npm run dev`.
- Funcionamiento de las rutas y enlaces.
- Carga de estilos y recursos.
- Cambio entre tema claro y oscuro.
- Adaptación a diferentes tamaños de pantalla.
- Búsqueda textual y filtros combinados.
- Eliminación individual y limpieza de filtros.
- Paginación y actualización de resultados.
- Estados de carga, error y ausencia de resultados.
- Consulta y modificación del perfil.
- Cambio de contraseña.
- Eliminación de cuenta.
- Gestión de sesiones expiradas.
- Ausencia de errores relevantes en la consola.

### Comprobaciones del backend

- Compilación correcta del proyecto Spring Boot.
- Conexión con MariaDB.
- Registro e inicio de sesión.
- Generación y validación de tokens JWT.
- Consulta del usuario autenticado.
- Identificación de roles.
- Protección de recursos privados.
- Consulta y modificación de datos personales.
- Renovación de sesión tras modificar el perfil.
- Verificación de contraseña.
- Registro de intentos fallidos y bloqueo temporal.
- Cambio de contraseña.
- Eliminación definitiva del usuario.
- Rechazo de tokens que ya no corresponden a un usuario válido.

Compilación del backend:

```powershell
.\mvnw.cmd clean compile
```

### Pruebas de búsqueda y filtrado

1. Acceder a la sección pública de categorías.
2. Comprobar que se cargan las categorías y artículos.
3. Introducir un término en el buscador.
4. Seleccionar varias categorías.
5. Comprobar que los filtros se combinan.
6. Eliminar un filtro individual.
7. Limpiar todos los filtros.
8. Comprobar el número de resultados.
9. Navegar por las páginas o bloques de resultados.
10. Introducir una búsqueda sin resultados.
11. Comprobar los mensajes de error ante un fallo de conexión.

### Pruebas de autenticación y navegación

1. Acceder sin iniciar sesión.
2. Entrar en el área pública.
3. Registrarse como paciente o cuidador.
4. Iniciar sesión con las credenciales creadas.
5. Comprobar el acceso al área privada.
6. Verificar el nombre y el rol del usuario.
7. Intentar acceder a una ruta privada sin autenticación.
8. Comprobar las restricciones de acceso.
9. Cerrar sesión y verificar que se pierde el acceso privado.

### Pruebas de gestión de perfil

1. Iniciar sesión.
2. Acceder a Más y a Gestión de datos personales.
3. Entrar en Mi perfil.
4. Comprobar los datos cargados.
5. Modificar nombre o apellidos.
6. Guardar y comprobar los cambios.
7. Modificar el correo electrónico.
8. Comprobar la gestión de posibles duplicados.
9. Verificar que la sesión continúa funcionando.

### Pruebas de cambio de contraseña

1. Acceder al cambio de contraseña.
2. Introducir una contraseña actual incorrecta.
3. Comprobar que la verificación devuelve un resultado negativo.
4. Introducir la contraseña correcta.
5. Comprobar que se habilita el cambio.
6. Introducir y confirmar la nueva contraseña.
7. Completar la operación.
8. Comprobar que la nueva contraseña permite iniciar sesión.
9. Comprobar que la contraseña anterior ya no funciona.

### Pruebas de verificación y bloqueo temporal

1. Acceder a un proceso de verificación de contraseña.
2. Introducir una contraseña incorrecta.
3. Comprobar que se registra el intento fallido.
4. Repetir hasta alcanzar tres intentos incorrectos.
5. Comprobar el bloqueo temporal de cinco minutos.
6. Intentar verificar la contraseña durante el bloqueo.
7. Comprobar que no se permiten nuevas verificaciones.
8. Esperar a que expire el bloqueo.
9. Comprobar que se puede volver a verificar la contraseña.
10. Introducir la contraseña correcta y comprobar que el contador se reinicia.

### Pruebas de eliminación de cuenta

1. Iniciar sesión con un usuario de prueba.
2. Acceder a Gestión de datos personales.
3. Entrar en Eliminar cuenta.
4. Comprobar la advertencia de eliminación definitiva.
5. Introducir una contraseña incorrecta.
6. Comprobar que se muestra el error y que la cuenta no se elimina.
7. Repetir los intentos incorrectos hasta alcanzar el bloqueo.
8. Comprobar que se cierra la sesión y se muestra una notificación contextual.
9. Iniciar sesión de nuevo cuando corresponda.
10. Introducir la contraseña correcta.
11. Abrir la confirmación de eliminación.
12. Cancelar y comprobar que la cuenta permanece intacta.
13. Repetir el proceso y confirmar la eliminación.
14. Comprobar que el usuario desaparece de la base de datos.
15. Comprobar el cierre de sesión y la redirección al área pública.
16. Intentar utilizar el token anterior.
17. Comprobar que los mensajes de contacto se conservan desvinculados del usuario eliminado.

### Pruebas de expiración de sesión

1. Iniciar sesión.
2. Acceder a una sección privada.
3. Utilizar una sesión con un token inválido o expirado.
4. Realizar una petición a un recurso protegido.
5. Comprobar la respuesta de autenticación no válida del backend.
6. Verificar que el frontend elimina la información de autenticación.
7. Comprobar que se muestra el aviso de sesión expirada.
8. Verificar la redirección al área pública.
9. Comprobar que las rutas privadas dejan de estar disponibles.

### Pruebas de construcción

Para comprobar el frontend:

```bash
npm run build
```

Para previsualizar la versión generada:

```bash
npm run preview
```

Las pruebas automatizadas de frontend y backend podrán ampliarse en futuras fases del proyecto.

---

## 10. Estado del proyecto y próximas entregas

Esta tercera entrega amplía la base de AlzheCare mediante la consulta funcional de artículos, la búsqueda textual, los filtros múltiples, la gestión de usuarios y las mejoras de interfaz.

### Completado en esta entrega

- Mantenimiento de la página de bienvenida y del inicio público.
- Consulta funcional de categorías y artículos.
- Buscador textual.
- Filtros por categorías y selección simultánea.
- Visualización y eliminación individual de filtros.
- Limpieza de filtros.
- Paginación adaptativa y carga progresiva.
- Contador de resultados.
- Estados de carga, error y ausencia de resultados.
- Sistema global de notificaciones.
- Mejoras de accesibilidad y diseño responsive.
- Tipografía Montserrat local.
- Mejoras en la carga de componentes.
- Mantenimiento de autenticación y navegación pública y privada.
- Modo claro y oscuro.
- Consulta y modificación del perfil.
- Actualización de la sesión tras modificar el perfil.
- Cambio de contraseña.
- Verificación de contraseña y control de intentos fallidos.
- Bloqueo temporal tras alcanzar el máximo de intentos.
- Eliminación definitiva de cuentas.
- Confirmación de identidad y de la acción de eliminación.
- Conservación y desvinculación de mensajes de contacto.
- Gestión de tokens inválidos o expirados.
- Notificaciones de sesión expirada.
- Documentación de instalación, casos de uso, modelo de datos y manual de usuario.

### Próximos objetivos

- Desarrollo de las páginas de detalle de artículos.
- Incorporación de nuevas funcionalidades de gestión de contenidos.
- Desarrollo de las secciones de ayuda y contacto.
- Diferenciación de la página de inicio y herramientas según el rol.
- Incorporación de funcionalidades específicas para pacientes y cuidadores.
- Desarrollo de herramientas de apoyo, recordatorios y seguimiento.
- Adaptación de la aplicación móvil mediante Capacitor.
- Mejora del almacenamiento de credenciales y de la gestión de sesiones en dispositivos móviles.
- Ampliación de las pruebas automatizadas de frontend y backend.

---

## 11. Documentación complementaria

La documentación detallada del proyecto se organiza en los siguientes documentos:

| Documento | Contenido |
|---|---|
| [Casos de uso](docs/casos-de-uso.md) | Actores, objetivos, precondiciones, flujos principales, alternativas y resultados de los casos de uso. |
| [Modelo de datos](docs/modelo-de-datos.md) | Diagramas entidad/relación, UML y relacional; descripción de entidades, campos, claves y relaciones; mapeo ORM. |
| [Manual de instalación](docs/manual-instalacion.md) | Requisitos, configuración de MariaDB, variables de entorno e instrucciones de instalación y ejecución. |
| [Manual de usuario](docs/manual-usuario.md) | Instrucciones de uso de las áreas pública y privada, autenticación, consulta de contenidos y gestión de cuenta. |

Las capturas de pantalla de los manuales se almacenarán en `screenshots/instalacion/` y `screenshots/uso/`. Los diagramas del modelo de datos se almacenarán en `docs/diagramas/`.

---

## 12. Desarrollo

El proyecto AlzheCare se desarrolla de forma personal como parte de un proyecto estudiantil. No se busca la contribución activa ni pasiva de terceros, aunque los consejos y recomendaciones serán bienvenidos.

---

**AlzheCare – Tercera entrega: Búsqueda, Filtrado y Mejora de la Interfaz**

*Construyendo una aplicación accesible para acompañar, informar y ayudar a personas con Alzheimer, sus familiares y cuidadores.*