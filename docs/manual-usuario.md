# AlzheCare – Manual de usuario

## 1. Introducción

Este manual describe cómo utilizar las funcionalidades disponibles en AlzheCare.

La aplicación está dirigida a personas con Alzheimer, familiares y cuidadores. Dispone de un área pública, accesible sin registrarse, y un área privada para usuarios autenticados.

## 2. Acceso a la aplicación

Al abrir AlzheCare se muestra la página de bienvenida, desde la que se puede acceder a la información pública, iniciar sesión o registrarse.

**Captura 1.** Página de bienvenida.

![Bienvenida](../screenshots/uso/bienvenida.png)

### 2.1. Acceder como visitante

El visitante puede consultar las secciones informativas públicas sin necesidad de crear una cuenta.

**Captura 2.** Opciones de acceso a la aplicación.

![Opciones de acceso](../screenshots/uso/opciones-acceso.png)

## 3. Consultar información pública

### 3.1. Inicio público

El inicio público presenta información introductoria y accesos a los contenidos disponibles.

**Captura 3.** Inicio público.

![Inicio público](../screenshots/uso/inicio-publico.png)

### 3.2. Consultar categorías y artículos

Para consultar los artículos:

1. Acceder a la sección de categorías.
2. Consultar las categorías disponibles.
3. Revisar los artículos mostrados.
4. Seleccionar los contenidos que se desean consultar.

**Captura 4.** Consulta de categorías y artículos.

![Categorías](../screenshots/uso/categorias.png)

### 3.3. Buscar artículos

Para realizar una búsqueda:

1. Acceder al buscador de la sección de categorías.
2. Introducir el texto que se desea localizar.
3. Consultar los resultados obtenidos.
4. Modificar o limpiar la búsqueda cuando sea necesario.

**Captura 5.** Búsqueda de artículos.

![Búsqueda](../screenshots/uso/busqueda.png)

### 3.4. Filtrar por categorías

Para aplicar filtros:

1. Seleccionar una categoría.
2. Seleccionar otras categorías si se desea combinar criterios.
3. Comprobar los filtros activos.
4. Eliminar individualmente los filtros que ya no se necesiten.
5. Utilizar la opción de limpiar filtros para restablecer la consulta.

**Captura 6.** Selección y combinación de filtros.

![Filtros](../screenshots/uso/filtros.png)

### 3.5. Navegar por los resultados

Cuando existen varios resultados, se puede utilizar el sistema de paginación o carga progresiva para consultar el contenido disponible.

**Captura 7.** Resultados y paginación.

![Paginación](../screenshots/uso/paginacion.png)

## 4. Registro de usuario

Para crear una cuenta:

1. Acceder a la opción de registro.
2. Seleccionar el tipo de usuario.
3. Elegir entre paciente y cuidador.
4. Completar los datos solicitados.
5. Enviar el formulario.
6. Comprobar que el registro se ha realizado correctamente.

**Captura 8.** Selección del tipo de usuario.

![Selección de rol](../screenshots/uso/registro-roles.png)

**Captura 9.** Formulario de registro.

![Formulario de registro](../screenshots/uso/registro.png)

## 5. Inicio de sesión

Para acceder al área privada:

1. Seleccionar la opción de inicio de sesión.
2. Introducir el correo electrónico.
3. Introducir la contraseña.
4. Enviar el formulario.
5. Acceder al área privada si las credenciales son correctas.

**Captura 10.** Formulario de inicio de sesión.

![Inicio de sesión](../screenshots/uso/login.png)

## 6. Área privada

Una vez iniciada la sesión, el usuario accede al área privada.

Desde la navegación inferior puede acceder a las secciones disponibles, incluido el apartado Más.

**Captura 11.** Inicio privado.

![Inicio privado](../screenshots/uso/inicio-privado.png)

## 7. Gestión de datos personales

Desde el apartado Más se puede acceder a Gestión de datos personales.

Esta sección agrupa las opciones relacionadas con la información personal y la seguridad de la cuenta.

**Captura 12.** Acceso a gestión de datos personales.

![Gestión de datos](../screenshots/uso/gestion-datos-personales.png)

### 7.1. Consultar el perfil

Para consultar los datos personales:

1. Acceder a Gestión de datos personales.
2. Seleccionar Mi perfil.
3. Consultar el nombre, los apellidos y el correo electrónico.

**Captura 13.** Perfil del usuario.

![Perfil](../screenshots/uso/perfil.png)

### 7.2. Modificar los datos personales

Para actualizar el perfil:

1. Acceder a Mi perfil.
2. Modificar los campos deseados.
3. Guardar los cambios.
4. Comprobar la notificación de confirmación.
5. Verificar que los datos actualizados aparecen correctamente.

El correo electrónico debe ser único. Si ya está registrado por otro usuario, el backend rechazará la modificación.

**Captura 14.** Formulario de modificación del perfil.

![Actualización del perfil](../screenshots/uso/actualizacion-perfil.png)

## 8. Cambiar contraseña

La opción de cambio de contraseña está disponible en la sección Seguridad.

Para cambiarla:

1. Acceder a Gestión de datos personales.
2. Entrar en Cambiar contraseña.
3. Introducir la contraseña actual.
4. Verificar la contraseña.
5. Introducir la nueva contraseña.
6. Confirmar la nueva contraseña.
7. Completar el proceso.
8. Comprobar la notificación de resultado.

**Captura 15.** Verificación de contraseña actual.

![Verificación de contraseña](../screenshots/uso/verificacion-contrasena.png)

**Captura 16.** Formulario de cambio de contraseña.

![Cambio de contraseña](../screenshots/uso/cambio-contrasena.png)

## 9. Verificación y bloqueo temporal

Las operaciones sensibles requieren verificar la contraseña actual.

El sistema permite un máximo de tres intentos incorrectos consecutivos. Al alcanzar ese límite, la verificación se bloquea durante cinco minutos.

- Tras el primer error, se informa de que quedan dos intentos.
- Tras el segundo error, se informa de que queda un intento.
- Tras el tercer error, se bloquea temporalmente la verificación y se cierra la sesión.
- Cuando termina el bloqueo, se puede volver a iniciar sesión y verificar la contraseña.

Una verificación correcta reinicia el contador de intentos fallidos.

**Captura 17.** Mensaje de contraseña incorrecta e intentos restantes.

![Intentos fallidos](../screenshots/uso/errores-verificacion.png)

**Captura 18.** Aviso de bloqueo temporal.

![Bloqueo temporal](../screenshots/uso/bloqueo-verificacion.png)

## 10. Eliminar cuenta

La eliminación de cuenta es definitiva y no puede deshacerse.

Para iniciar el proceso:

1. Acceder a Gestión de datos personales.
2. Seleccionar Eliminar cuenta.
3. Leer la advertencia sobre las consecuencias de la eliminación.
4. Introducir la contraseña actual.
5. Continuar con el proceso.
6. Revisar la ventana de confirmación.
7. Confirmar la eliminación definitiva.

Antes de eliminar la cuenta, el sistema verifica la contraseña mediante el mecanismo de verificación de operaciones sensibles.

Si la contraseña es incorrecta, la cuenta no se elimina y se informa de los intentos restantes. Si se alcanza el límite de intentos, se bloquea temporalmente la verificación y se cierra la sesión.

Si el usuario cancela la confirmación, la cuenta permanece activa.

Cuando la eliminación se completa:

- Se elimina el registro del usuario.
- Se cierra la sesión.
- Se redirige al área pública.
- Los mensajes de contacto asociados se conservan desvinculados de la cuenta eliminada.

**Captura 19.** Pantalla de eliminación de cuenta.

![Eliminar cuenta](../screenshots/uso/eliminar-cuenta.png)

**Captura 20.** Confirmación de eliminación.

![Confirmación](../screenshots/uso/confirmacion-eliminar-cuenta.png)

**Captura 21.** Notificación de eliminación completada.

![Resultado de eliminación](../screenshots/uso/eliminacion-cuenta-notificacion.png)

## 11. Cerrar sesión

Para cerrar la sesión:

1. Acceder al apartado Más.
2. Seleccionar la opción de cierre de sesión.
3. Confirmar la operación.
4. Comprobar que se vuelve al área pública.

**Captura 22.** Confirmación de cierre de sesión.

![Cierre de sesión](../screenshots/uso/cierre-sesion.png)

## 12. Sesión expirada o inválida

Si el token de autenticación deja de ser válido, el sistema detecta la respuesta del backend y finaliza la sesión en el frontend.

El usuario recibe un aviso y es redirigido al área pública. Para volver a utilizar las funcionalidades privadas deberá iniciar sesión de nuevo.

**Captura 23.** Aviso de sesión expirada.

![Sesión expirada](../screenshots/uso/sesion-expirada.png)

## 13. Apariencia y personalización

La aplicación permite alternar entre modo claro y oscuro. La preferencia seleccionada se conserva para posteriores accesos.

**Captura 24.** Interfaz en modo oscuro.

![Modo oscuro](../screenshots/uso/modo-oscuro.png)

## 14. Notificaciones

AlzheCare dispone de un sistema global de notificaciones para informar sobre:

- Operaciones completadas correctamente.
- Errores de validación.
- Contraseñas incorrectas.
- Intentos restantes.
- Bloqueos temporales.
- Actualización del perfil.
- Eliminación de cuenta.
- Cierre o expiración de sesión.

**Captura 25.** Ejemplos de notificaciones.

![Notificaciones](../screenshots/uso/notificaciones.png)

## 15. Adaptación a dispositivos

La interfaz se adapta a diferentes tamaños de pantalla para facilitar su utilización desde dispositivos móviles y equipos de escritorio.

**Captura 26.** Vista adaptada a diferentes tamaños.

![Diseño responsive](../screenshots/uso/responsive.png)

## 16. Directorio de capturas

Las capturas de este manual se almacenarán en:

```text
screenshots/uso/
```
