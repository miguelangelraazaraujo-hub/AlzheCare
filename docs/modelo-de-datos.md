# Modelo de datos de AlzheCare

## 1. Introducción

La base de datos de AlzheCare utiliza MariaDB y está diseñada para almacenar la información de los usuarios, los artículos informativos, las categorías y las relaciones entre ambos. También incluye una tabla destinada a almacenar mensajes de contacto, cuya funcionalidad todavía no está integrada en la aplicación.

El modelo está formado por cinco tablas:

- `usuario`: almacena los datos de las cuentas registradas.
- `articulo`: contiene los artículos informativos.
- `categoria`: almacena las categorías temáticas.
- `articulo_categoria`: establece la relación entre artículos y categorías.
- `mensaje_contacto`: almacena los mensajes enviados mediante el futuro formulario de contacto.

La persistencia de las entidades implementadas se realiza mediante JPA e Hibernate, utilizando anotaciones para establecer la correspondencia entre las clases Java y las tablas de MariaDB.

## 2. Diagrama entidad-relación

El siguiente diagrama representa las entidades y sus relaciones en la base de datos:

```mermaid
erDiagram
    USUARIO {
        int id_usuario PK
        string nombre
        string apellidos
        string correo_electronico UK
        string contrasena_hash
        enum rol
        int intentos_verificacion_fallidos
        datetime bloqueado_hasta
    }

    ARTICULO {
        int id_articulo PK
        string titulo
        longtext contenido
        string imagen
        string fuente
        datetime fecha_publicacion
        datetime fecha_actualizacion
    }

    CATEGORIA {
        int id_categoria PK
        string nombre
        text descripcion
    }

    ARTICULO_CATEGORIA {
        int id_articulo_categoria PK
        int id_articulo FK
        int id_categoria FK
    }

    MENSAJE_CONTACTO {
        int id_mensaje PK
        string nombre_contacto
        string correo_contacto
        string asunto
        text mensaje
        datetime fecha_envio
        enum estado
        int id_usuario FK
    }

    ARTICULO ||--o{ ARTICULO_CATEGORIA : pertenece
    CATEGORIA ||--o{ ARTICULO_CATEGORIA : clasifica
    USUARIO o|--o{ MENSAJE_CONTACTO : envia
```

La relación entre artículos y categorías es de muchos a muchos: un artículo puede pertenecer a varias categorías y una categoría puede clasificar varios artículos. Esta relación se implementa mediante la tabla intermedia `articulo_categoria`.

La relación entre usuarios y mensajes de contacto permite que un mensaje esté asociado opcionalmente a un usuario. Un usuario puede tener varios mensajes, mientras que cada mensaje puede estar asociado a cero o un usuario.

**Nota:** `mensaje_contacto` existe actualmente en MariaDB, pero todavía no dispone de una entidad JPA ni de funcionalidades implementadas en la aplicación.

## 3. Descripción de las tablas

### 3.1. Tabla `usuario`

Almacena la información de los usuarios registrados en AlzheCare.

| Campo | Tipo MariaDB | Restricciones | Descripción |
|---|---|---|---|
| `id_usuario` | INT(11) | PK, AUTO_INCREMENT, NOT NULL | Identificador único del usuario. |
| `nombre` | VARCHAR(100) | NOT NULL | Nombre del usuario. |
| `apellidos` | VARCHAR(150) | NOT NULL | Apellidos del usuario. |
| `correo_electronico` | VARCHAR(150) | UNIQUE, NOT NULL | Correo electrónico utilizado para identificar la cuenta. |
| `contrasena_hash` | VARCHAR(255) | NOT NULL | Contraseña almacenada mediante un hash seguro. |
| `rol` | ENUM('paciente','cuidador') | NOT NULL | Tipo de usuario registrado. |
| `intentos_verificacion_fallidos` | INT(11) | NOT NULL, DEFAULT 0 | Número de intentos fallidos al verificar la contraseña. |
| `bloqueado_hasta` | DATETIME | NULL | Fecha y hora hasta la que permanece bloqueada temporalmente la verificación. |

El correo electrónico tiene una restricción de unicidad para impedir que existan varias cuentas con la misma dirección.

Los campos `intentos_verificacion_fallidos` y `bloqueado_hasta` permiten implementar el mecanismo de protección de la verificación de contraseñas, que bloquea temporalmente nuevos intentos cuando se supera el límite establecido.

El campo `rol` se almacena en la base de datos con los valores `paciente` y `cuidador`. En Java se representa mediante el enumerado `UserRole`, cuyos valores son `PATIENT` y `CAREGIVER`, realizando la conversión mediante `UserRoleConverter`.

### 3.2. Tabla `articulo`

Almacena los artículos informativos disponibles en la aplicación.

| Campo | Tipo MariaDB | Restricciones | Descripción |
|---|---|---|---|
| `id_articulo` | INT(11) | PK, AUTO_INCREMENT, NOT NULL | Identificador único del artículo. |
| `titulo` | VARCHAR(200) | NOT NULL | Título del artículo. |
| `contenido` | LONGTEXT | NOT NULL | Contenido completo del artículo. |
| `imagen` | VARCHAR(255) | NULL | Referencia o ruta de la imagen asociada. |
| `fuente` | VARCHAR(255) | NULL | Fuente de información del artículo. |
| `fecha_publicacion` | DATETIME | DEFAULT CURRENT_TIMESTAMP | Fecha de publicación. |
| `fecha_actualizacion` | DATETIME | DEFAULT CURRENT_TIMESTAMP, ON UPDATE CURRENT_TIMESTAMP | Fecha de la última actualización. |

Los campos de imagen y fuente son opcionales. Las fechas permiten conocer cuándo se publicó y cuándo se modificó por última vez un artículo.

En la entidad Java, Hibernate utiliza `@CreationTimestamp` para gestionar la fecha de publicación y `@UpdateTimestamp` para gestionar la fecha de actualización.

### 3.3. Tabla `categoria`

Contiene las categorías temáticas utilizadas para organizar los artículos.

| Campo | Tipo MariaDB | Restricciones | Descripción |
|---|---|---|---|
| `id_categoria` | INT(11) | PK, AUTO_INCREMENT, NOT NULL | Identificador único de la categoría. |
| `nombre` | VARCHAR(100) | NOT NULL | Nombre de la categoría. |
| `descripcion` | TEXT | NULL | Descripción de la categoría. |

Cada categoría puede estar asociada a varios artículos mediante la tabla `articulo_categoria`.

### 3.4. Tabla `articulo_categoria`

Es la tabla intermedia que permite establecer relaciones entre artículos y categorías.

| Campo | Tipo MariaDB | Restricciones | Descripción |
|---|---|---|---|
| `id_articulo_categoria` | INT(11) | PK, AUTO_INCREMENT, NOT NULL | Identificador único de la relación. |
| `id_articulo` | INT(11) | FK, NOT NULL | Identificador del artículo relacionado. |
| `id_categoria` | INT(11) | FK, NOT NULL | Identificador de la categoría relacionada. |

Además de su clave primaria, esta tabla tiene una restricción UNIQUE denominada `uk_articulo_categoria`, aplicada conjuntamente sobre `id_articulo` e `id_categoria`.

Esta restricción impide que un mismo artículo se asocie dos veces a la misma categoría.

Las claves foráneas tienen las siguientes reglas:

- `id_articulo` referencia a `articulo.id_articulo`.
- `id_categoria` referencia a `categoria.id_categoria`.
- Ambas relaciones utilizan `ON DELETE CASCADE` y `ON UPDATE CASCADE`.

Por tanto, al eliminar un artículo o una categoría, se eliminan también sus registros relacionados en esta tabla.

### 3.5. Tabla `mensaje_contacto`

Esta tabla está creada en MariaDB para almacenar los mensajes enviados mediante el futuro sistema de contacto.

| Campo | Tipo MariaDB | Restricciones | Descripción |
|---|---|---|---|
| `id_mensaje` | INT(11) | PK, AUTO_INCREMENT, NOT NULL | Identificador único del mensaje. |
| `nombre_contacto` | VARCHAR(100) | NOT NULL | Nombre de la persona que envía el mensaje. |
| `correo_contacto` | VARCHAR(150) | NOT NULL | Correo electrónico de contacto. |
| `asunto` | VARCHAR(200) | NOT NULL | Asunto del mensaje. |
| `mensaje` | TEXT | NOT NULL | Contenido del mensaje. |
| `fecha_envio` | DATETIME | DEFAULT CURRENT_TIMESTAMP | Fecha y hora de envío. |
| `estado` | ENUM('pendiente','en_revision','respondido') | DEFAULT 'pendiente' | Estado de gestión del mensaje. |
| `id_usuario` | INT(11) | FK, NULL | Usuario asociado al mensaje, si existe. |

La relación con la tabla `usuario` es opcional, ya que el campo `id_usuario` admite valores nulos.

La clave foránea utiliza `ON DELETE SET NULL` y `ON UPDATE CASCADE`. Por tanto, si se elimina un usuario, los mensajes asociados se conservan, pero su referencia al usuario pasa a ser nula.

**Estado de implementación:** esta tabla todavía no se utiliza desde la aplicación. No existe una clase `ContactMessage.java`, ni repositorio, servicio o controlador asociado. Su inclusión en el modelo responde a su existencia en la base de datos y a su futura utilización.

## 4. Claves y restricciones

### 4.1. Claves primarias

Todas las tablas disponen de una clave primaria autoincremental:

- `usuario.id_usuario`
- `articulo.id_articulo`
- `categoria.id_categoria`
- `articulo_categoria.id_articulo_categoria`
- `mensaje_contacto.id_mensaje`

### 4.2. Claves foráneas

| Tabla | Campo | Tabla referenciada | Campo referenciado |
|---|---|---|---|
| `articulo_categoria` | `id_articulo` | `articulo` | `id_articulo` |
| `articulo_categoria` | `id_categoria` | `categoria` | `id_categoria` |
| `mensaje_contacto` | `id_usuario` | `usuario` | `id_usuario` |

### 4.3. Restricciones adicionales

- `usuario.correo_electronico` es único.
- La combinación `articulo_categoria.id_articulo` y `articulo_categoria.id_categoria` es única.
- Las claves foráneas de `articulo_categoria` utilizan eliminación y actualización en cascada.
- La clave foránea de `mensaje_contacto` conserva los mensajes cuando se elimina un usuario, estableciendo `id_usuario` a `NULL`.
- Los campos obligatorios están definidos como `NOT NULL`.
- Los campos opcionales permiten valores `NULL`.

## 5. Modelo relacional

El modelo relacional expresa la estructura de las tablas, sus atributos y las relaciones mediante claves primarias y foráneas.

```text
USUARIO(
    id_usuario PK,
    nombre,
    apellidos,
    correo_electronico UK,
    contrasena_hash,
    rol,
    intentos_verificacion_fallidos,
    bloqueado_hasta
)

ARTICULO(
    id_articulo PK,
    titulo,
    contenido,
    imagen,
    fuente,
    fecha_publicacion,
    fecha_actualizacion
)

CATEGORIA(
    id_categoria PK,
    nombre,
    descripcion
)

ARTICULO_CATEGORIA(
    id_articulo_categoria PK,
    id_articulo FK -> ARTICULO.id_articulo,
    id_categoria FK -> CATEGORIA.id_categoria,
    UNIQUE(id_articulo, id_categoria)
)

MENSAJE_CONTACTO(
    id_mensaje PK,
    nombre_contacto,
    correo_contacto,
    asunto,
    mensaje,
    fecha_envio,
    estado,
    id_usuario FK -> USUARIO.id_usuario
)
```

## 6. Correspondencia con las entidades JPA

La aplicación utiliza Spring Data JPA e Hibernate para gestionar la persistencia de las entidades implementadas.

Las clases Java se encuentran en el paquete:

`com.alzhecare.backend.model`

| Tabla MariaDB | Clase Java | Estado |
|---|---|---|
| `usuario` | `User` | Implementada |
| `articulo` | `Article` | Implementada |
| `categoria` | `Category` | Implementada |
| `articulo_categoria` | `ArticleCategory` | Implementada |
| `mensaje_contacto` | No existe | Pendiente de implementación |

### 6.1. Entidad `User`

La clase `User` representa la tabla `usuario`.

Utiliza las anotaciones `@Entity` y `@Table(name = "usuario")` para establecer el mapeo con la tabla correspondiente.

Su identificador se genera mediante `@GeneratedValue(strategy = GenerationType.IDENTITY)`. Los campos se vinculan a las columnas mediante `@Column`.

El atributo `rol` utiliza `@Convert(converter = UserRoleConverter.class)` para transformar los valores entre el enumerado Java y los valores almacenados en MariaDB.

### 6.2. Entidad `Article`

La clase `Article` representa la tabla `articulo`.

Utiliza `@CreationTimestamp` y `@UpdateTimestamp` para gestionar las fechas de publicación y actualización.

Mantiene una relación `@OneToMany` con `ArticleCategory`, mediante el atributo `articleCategories`.

La relación está configurada con `CascadeType.ALL` y `orphanRemoval = true`, de manera que las operaciones de persistencia y eliminación se propagan a las relaciones dependientes gestionadas desde la entidad.

### 6.3. Entidad `Category`

La clase `Category` representa la tabla `categoria`.

Mantiene una relación `@OneToMany` con `ArticleCategory`, también configurada con `CascadeType.ALL` y `orphanRemoval = true`.

### 6.4. Entidad `ArticleCategory`

La clase `ArticleCategory` representa la tabla intermedia `articulo_categoria`.

Dispone de un identificador propio y dos relaciones `@ManyToOne`:

- `article`, que referencia a `Article`.
- `category`, que referencia a `Category`.

Ambas relaciones utilizan `FetchType.LAZY` y se vinculan a las columnas correspondientes mediante `@JoinColumn`.

La entidad también define la restricción única conjunta mediante `@UniqueConstraint`.

### 6.5. Tabla `mensaje_contacto`

Aunque la tabla existe en MariaDB, no tiene una entidad Java asociada. Por tanto, no forma parte todavía del mapeo ORM de la aplicación.

## 7. Diagrama UML de entidades

El diagrama UML de clases correspondiente a las entidades JPA implementadas se encuentra en:

[`diagramas/uml-entidades.md`](diagramas/uml-entidades.md)

Este diagrama representa las clases `User`, `Article`, `Category` y `ArticleCategory`, así como sus atributos principales, enumerados y relaciones.

La tabla `mensaje_contacto` no aparece como clase porque todavía no existe una entidad JPA que la represente.

## 8. Diagrama del modelo relacional

El diagrama del modelo relacional se encuentra en:

[`diagramas/modelo-relacional.md`](diagramas/modelo-relacional.md)

En él se representan las cinco tablas de MariaDB, sus claves primarias, claves foráneas y restricciones de unicidad.

## 9. Consideraciones finales

El modelo de datos permite gestionar las cuentas de usuario, organizar el contenido informativo mediante categorías y mantener las relaciones entre artículos y categorías.

La tabla `mensaje_contacto` está preparada en la base de datos para una futura ampliación, pero su funcionalidad todavía no se encuentra implementada.

La correspondencia entre las tablas y las entidades Java se realiza mediante JPA e Hibernate, mientras que las restricciones de integridad referencial se garantizan mediante las claves y reglas definidas en MariaDB.