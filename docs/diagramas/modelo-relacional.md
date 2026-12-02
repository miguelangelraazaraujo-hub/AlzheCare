# Diagrama del modelo relacional de AlzheCare

Este diagrama representa las cinco tablas existentes en la base de datos MariaDB de AlzheCare, incluyendo sus atributos, claves primarias, claves foráneas y restricciones de unicidad.

```mermaid
erDiagram
    USUARIO {
        INT id_usuario PK
        VARCHAR nombre
        VARCHAR apellidos
        VARCHAR correo_electronico UK
        VARCHAR contrasena_hash
        ENUM rol
        INT intentos_verificacion_fallidos
        DATETIME bloqueado_hasta
    }

    ARTICULO {
        INT id_articulo PK
        VARCHAR titulo
        LONGTEXT contenido
        VARCHAR imagen
        VARCHAR fuente
        DATETIME fecha_publicacion
        DATETIME fecha_actualizacion
    }

    CATEGORIA {
        INT id_categoria PK
        VARCHAR nombre
        TEXT descripcion
    }

    ARTICULO_CATEGORIA {
        INT id_articulo_categoria PK
        INT id_articulo FK
        INT id_categoria FK
    }

    MENSAJE_CONTACTO {
        INT id_mensaje PK
        VARCHAR nombre_contacto
        VARCHAR correo_contacto
        VARCHAR asunto
        TEXT mensaje
        DATETIME fecha_envio
        ENUM estado
        INT id_usuario FK
    }

    ARTICULO ||--o{ ARTICULO_CATEGORIA : id_articulo
    CATEGORIA ||--o{ ARTICULO_CATEGORIA : id_categoria
    USUARIO o|--o{ MENSAJE_CONTACTO : id_usuario
```

## Restricciones de integridad

| Tabla | Restricción | Descripción |
|---|---|---|
| `usuario` | PRIMARY KEY (`id_usuario`) | Identificador único. |
| `usuario` | UNIQUE (`correo_electronico`) | Impide correos duplicados. |
| `articulo` | PRIMARY KEY (`id_articulo`) | Identificador único. |
| `categoria` | PRIMARY KEY (`id_categoria`) | Identificador único. |
| `articulo_categoria` | PRIMARY KEY (`id_articulo_categoria`) | Identificador único de la relación. |
| `articulo_categoria` | UNIQUE (`id_articulo`, `id_categoria`) | Impide asociaciones duplicadas. |
| `articulo_categoria` | FOREIGN KEY (`id_articulo`) | Referencia a `articulo.id_articulo`. |
| `articulo_categoria` | FOREIGN KEY (`id_categoria`) | Referencia a `categoria.id_categoria`. |
| `mensaje_contacto` | PRIMARY KEY (`id_mensaje`) | Identificador único. |
| `mensaje_contacto` | FOREIGN KEY (`id_usuario`) | Referencia a `usuario.id_usuario`, opcional. |

## Reglas de eliminación y actualización

- Las relaciones de `articulo_categoria` utilizan `ON DELETE CASCADE` y `ON UPDATE CASCADE`.
- La relación entre `mensaje_contacto` y `usuario` utiliza `ON DELETE SET NULL` y `ON UPDATE CASCADE`.

**Nota:** `mensaje_contacto` está incluida porque existe físicamente en MariaDB, aunque su integración en la aplicación está pendiente.