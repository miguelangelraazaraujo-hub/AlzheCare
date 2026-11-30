# AlzheCare – Documentación de casos de uso

## 1. Introducción

Este documento describe los casos de uso de AlzheCare, identificando los actores que interactúan con el sistema, sus objetivos y los flujos principales de las funcionalidades disponibles.

## 2. Actores

| Actor | Descripción |
|---|---|
| Visitante | Persona que accede al área pública sin iniciar sesión. |
| Usuario autenticado | Usuario que ha iniciado sesión y puede acceder al área privada. |
| Paciente (`PATIENT`) | Usuario registrado como persona con Alzheimer. |
| Cuidador (`CAREGIVER`) | Usuario registrado como familiar, asistente o cuidador. |

Los actores Paciente y Cuidador comparten actualmente las funcionalidades privadas implementadas. La diferenciación funcional entre ambos perfiles se desarrollará en futuras fases.

## 3. Diagrama general de casos de uso

```mermaid
flowchart TB
    V[Visitante]
    U[Usuario autenticado]
    P[Paciente]
    C[Cuidador]

    subgraph Sistema["Sistema AlzheCare"]
        UC1((Consultar información pública))
        UC2((Consultar categorías))
        UC3((Buscar artículos))
        UC4((Filtrar artículos))
        UC5((Registrarse))
        UC6((Iniciar sesión))
        UC7((Consultar perfil))
        UC8((Actualizar perfil))
        UC9((Cambiar contraseña))
        UC10((Eliminar cuenta))
        UC11((Cerrar sesión))
        UC12((Consultar ayuda y contacto))
    end

    V --> UC1
    V --> UC2
    V --> UC3
    V --> UC4
    V --> UC5
    V --> UC6
    V --> UC12

    U --> UC1
    U --> UC2
    U --> UC3
    U --> UC4
    U --> UC7
    U --> UC8
    U --> UC9
    U --> UC10
    U --> UC11
    U --> UC12

    P --> UC7
    C --> UC7
```

<table align="center">
  <tr>
    <td align="center">
      <img src="../screenshots/casos-de-uso.png" width="300">
      <br><b>Casos de uso de AlzheCare</b>
    </td>
  </tr>
</table>

## 4. Descripción de los casos de uso

### CU-01. Consultar información pública

- **Actor principal:** Visitante.
- **Objetivo:** consultar información general sobre AlzheCare y el Alzheimer.
- **Precondiciones:** ninguna.
- **Flujo principal:**
  1. El visitante accede a la aplicación.
  2. El sistema muestra la página de bienvenida.
  3. El visitante accede al inicio público.
  4. El sistema presenta los contenidos informativos disponibles.
- **Resultado:** el visitante puede consultar la información pública sin autenticarse.

### CU-02. Consultar categorías y artículos

- **Actor principal:** Visitante o usuario autenticado.
- **Objetivo:** consultar los artículos disponibles.
- **Precondiciones:** el backend y la base de datos están disponibles.
- **Flujo principal:**
  1. El usuario accede a la sección de categorías.
  2. El sistema solicita las categorías al backend.
  3. El sistema obtiene los artículos disponibles.
  4. Se muestran los resultados.
- **Flujos alternativos:**
  - Si no existen artículos, se muestra un mensaje informativo.
  - Si se produce un error de comunicación, se informa al usuario.
- **Resultado:** se presenta el listado de artículos disponible.

### CU-03. Buscar artículos

- **Actor principal:** Visitante o usuario autenticado.
- **Objetivo:** localizar artículos mediante un texto.
- **Precondiciones:** acceso a la sección de categorías.
- **Flujo principal:**
  1. El usuario introduce un término de búsqueda.
  2. El sistema actualiza los criterios de consulta.
  3. Se muestran los artículos que coinciden con la búsqueda.
- **Flujo alternativo:** si no existen coincidencias, se muestra el estado de ausencia de resultados.
- **Resultado:** listado de artículos filtrado por el texto introducido.

### CU-04. Filtrar artículos por categorías

- **Actor principal:** Visitante o usuario autenticado.
- **Objetivo:** limitar los artículos mostrados mediante una o varias categorías.
- **Precondiciones:** acceso a la sección de categorías.
- **Flujo principal:**
  1. El usuario selecciona una categoría.
  2. El sistema actualiza los resultados.
  3. El usuario puede seleccionar categorías adicionales.
  4. El sistema combina los filtros seleccionados.
  5. Se muestran los filtros activos.
- **Flujos alternativos:**
  - El usuario puede eliminar un filtro individual.
  - El usuario puede limpiar todos los filtros.
  - Si no existen resultados, se informa de ello.
- **Resultado:** listado de artículos adaptado a los filtros seleccionados.

### CU-05. Registrarse

- **Actor principal:** Visitante.
- **Objetivo:** crear una cuenta en AlzheCare.
- **Precondiciones:** no tener una cuenta que utilice el mismo correo electrónico.
- **Flujo principal:**
  1. El visitante accede al registro.
  2. Selecciona el tipo de usuario: paciente o cuidador.
  3. Completa el formulario correspondiente.
  4. El sistema valida los datos.
  5. El backend registra el usuario.
- **Flujos alternativos:**
  - Si los datos no son válidos, se muestran los errores.
  - Si el correo ya está registrado, se informa al usuario.
- **Resultado:** cuenta creada correctamente.

### CU-06. Iniciar sesión

- **Actor principal:** Visitante registrado.
- **Objetivo:** acceder al área privada.
- **Precondiciones:** disponer de una cuenta registrada.
- **Flujo principal:**
  1. El usuario introduce su correo y contraseña.
  2. El frontend envía las credenciales al backend.
  3. El backend verifica las credenciales.
  4. El backend genera un token JWT.
  5. El frontend establece la sesión.
  6. El usuario accede al área privada.
- **Flujo alternativo:** si las credenciales no son válidas, se muestra un mensaje de error.
- **Resultado:** sesión autenticada.

### CU-07. Consultar perfil

- **Actor principal:** Usuario autenticado.
- **Objetivo:** consultar los datos personales.
- **Precondiciones:** sesión autenticada.
- **Flujo principal:**
  1. El usuario accede a Gestión de datos personales.
  2. Selecciona Mi perfil.
  3. El sistema solicita los datos al backend.
  4. Se muestran nombre, apellidos y correo electrónico.
- **Resultado:** datos personales consultados.

### CU-08. Actualizar perfil

- **Actor principal:** Usuario autenticado.
- **Objetivo:** modificar sus datos personales.
- **Precondiciones:** sesión autenticada.
- **Flujo principal:**
  1. El usuario accede al perfil.
  2. Modifica uno o varios campos.
  3. Envía el formulario.
  4. El backend valida los datos y comprueba la disponibilidad del correo.
  5. Se guardan los cambios.
  6. Se actualiza la sesión y se renueva el token cuando corresponde.
  7. Se informa del resultado.
- **Flujos alternativos:**
  - Si los datos no son válidos, se muestran los errores.
  - Si el correo ya pertenece a otro usuario, se rechaza la modificación.
- **Resultado:** perfil actualizado.

### CU-09. Cambiar contraseña

- **Actor principal:** Usuario autenticado.
- **Objetivo:** sustituir la contraseña actual por una nueva.
- **Precondiciones:** sesión autenticada.
- **Flujo principal:**
  1. El usuario accede a la sección de cambio de contraseña.
  2. Introduce la contraseña actual.
  3. El sistema verifica la contraseña.
  4. Si es correcta, permite continuar.
  5. El usuario introduce y confirma la nueva contraseña.
  6. El backend valida y almacena la nueva contraseña mediante BCrypt.
  7. El sistema informa del resultado.
- **Flujos alternativos:**
  - Si la contraseña actual es incorrecta, se informa del error y de los intentos restantes.
  - Tras tres intentos fallidos, la verificación se bloquea durante cinco minutos.
  - Si la nueva contraseña no cumple las validaciones, se solicita su corrección.
- **Resultado:** contraseña actualizada.

### CU-10. Eliminar cuenta

- **Actor principal:** Usuario autenticado.
- **Objetivo:** eliminar definitivamente su cuenta.
- **Precondiciones:** sesión autenticada.
- **Flujo principal:**
  1. El usuario accede a Eliminar cuenta.
  2. El sistema muestra una advertencia sobre la irreversibilidad de la acción.
  3. El usuario introduce su contraseña actual.
  4. El sistema verifica la contraseña mediante el servicio de verificación.
  5. Si es correcta, el usuario continúa con la confirmación.
  6. El usuario confirma la eliminación.
  7. El backend elimina el registro del usuario.
  8. El sistema cierra la sesión y redirige al área pública.
- **Flujos alternativos:**
  - Si la contraseña es incorrecta, se informa del error y de los intentos restantes.
  - Tras tres intentos fallidos, la verificación queda bloqueada durante cinco minutos y se cierra la sesión.
  - Si el usuario cancela la confirmación, no se elimina la cuenta.
- **Resultado:** cuenta eliminada definitivamente. Los mensajes de contacto asociados se conservan desvinculados del usuario.

### CU-11. Cerrar sesión

- **Actor principal:** Usuario autenticado.
- **Objetivo:** finalizar la sesión.
- **Precondiciones:** sesión autenticada.
- **Flujo principal:**
  1. El usuario accede al apartado Más.
  2. Selecciona cerrar sesión.
  3. Confirma la operación.
  4. El sistema elimina la información de autenticación del frontend.
  5. El usuario vuelve al área pública.
- **Resultado:** sesión finalizada.

### CU-12. Gestionar una sesión expirada

- **Actor principal:** Usuario autenticado.
- **Objetivo:** informar al usuario cuando su sesión deja de ser válida.
- **Precondiciones:** existe una sesión cuyo token ha expirado o es inválido.
- **Flujo principal:**
  1. El usuario realiza una petición a un recurso protegido.
  2. El backend valida el token.
  3. El backend devuelve una respuesta HTTP 401.
  4. El frontend detecta la respuesta.
  5. Se limpia la información de autenticación.
  6. Se informa al usuario mediante el aviso de sesión expirada.
  7. Se redirige al área pública.
- **Resultado:** sesión inválida finalizada en el frontend.

## 5. Reglas de negocio relevantes

- El acceso a las rutas privadas requiere autenticación.
- Los roles disponibles son `PATIENT` y `CAREGIVER`.
- Las contraseñas se almacenan mediante BCrypt.
- Las operaciones sensibles requieren verificar la contraseña actual.
- La verificación permite tres intentos fallidos consecutivos.
- Tras el tercer intento fallido, se aplica un bloqueo temporal de cinco minutos.
- La eliminación de cuenta es definitiva.
- Los mensajes de contacto asociados se conservan y se desvinculan del usuario eliminado.
- Los tokens inválidos o expirados no permiten acceder a recursos protegidos.