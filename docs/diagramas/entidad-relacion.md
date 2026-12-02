# Diagrama entidad-relación de AlzheCare

El diagrama entidad-relación representa las entidades principales de la base de datos y las relaciones existentes entre ellas.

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

## Interpretación de las relaciones

### Artículo y categoría

La relación entre `ARTICULO` y `CATEGORIA` es de muchos a muchos y se resuelve mediante la entidad intermedia `ARTICULO_CATEGORIA`.

- Un artículo puede estar relacionado con ninguna o varias categorías.
- Una categoría puede clasificar ninguno o varios artículos.
- Cada registro de `ARTICULO_CATEGORIA` referencia obligatoriamente un artículo y una categoría.

### Usuario y mensaje de contacto

La relación entre `USUARIO` y `MENSAJE_CONTACTO` es opcional desde el lado del mensaje.

- Un usuario puede estar asociado a varios mensajes.
- Un mensaje puede estar asociado a un usuario o no tener usuario asociado.
- Si se elimina un usuario, sus mensajes se conservan y la referencia al usuario pasa a ser nula.

## Consideración sobre la implementación

Las entidades `USUARIO`, `ARTICULO`, `CATEGORIA` y `ARTICULO_CATEGORIA` cuentan con sus correspondientes clases Java y mapeos JPA.

`MENSAJE_CONTACTO` existe en MariaDB, pero todavía no dispone de una entidad JPA ni de funcionalidad integrada en AlzheCare. Se incluye en el diagrama para representar el esquema completo de la base de datos actual.