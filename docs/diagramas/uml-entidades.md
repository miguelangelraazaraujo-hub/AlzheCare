# Diagrama UML de entidades de AlzheCare

El siguiente diagrama UML representa las clases Java que actualmente participan en el modelo de persistencia de AlzheCare.

Se incluyen las entidades `User`, `Article`, `Category` y `ArticleCategory`, junto con el enumerado `UserRole`.

La tabla `mensaje_contacto` no se representa como clase porque todavía no existe una entidad JPA asociada.

```mermaid
classDiagram
    class User {
        -Integer idUsuario
        -String nombre
        -String apellidos
        -String correoElectronico
        -String contrasenaHash
        -UserRole rol
        -int intentosVerificacionFallidos
        -LocalDateTime bloqueadoHasta
        +getIdUsuario() Integer
        +getNombre() String
        +getApellidos() String
        +getCorreoElectronico() String
        +getRol() UserRole
    }

    class Article {
        -Integer idArticulo
        -String titulo
        -String contenido
        -String imagen
        -String fuente
        -LocalDateTime fechaPublicacion
        -LocalDateTime fechaActualizacion
        -List~ArticleCategory~ articleCategories
        +addCategory(Category) void
        +removeCategory(Category) void
    }

    class Category {
        -Integer idCategoria
        -String nombre
        -String descripcion
        -List~ArticleCategory~ articleCategories
    }

    class ArticleCategory {
        -Integer idArticuloCategoria
        -Article article
        -Category category
    }

    class UserRole {
        <<enumeration>>
        PATIENT
        CAREGIVER
    }

    User --> UserRole : rol
    Article "1" --> "0..*" ArticleCategory : articleCategories
    Category "1" --> "0..*" ArticleCategory : articleCategories
    ArticleCategory "0..*" --> "1" Article : article
    ArticleCategory "0..*" --> "1" Category : category
```

## Descripción de las clases

### User

Representa a los usuarios registrados. Contiene los datos personales, las credenciales cifradas mediante hash, el rol y los atributos utilizados para controlar los intentos fallidos de verificación de contraseña.

### Article

Representa los artículos informativos. Mantiene una colección de relaciones con `ArticleCategory` y proporciona los métodos `addCategory()` y `removeCategory()` para gestionar las categorías asociadas.

### Category

Representa las categorías temáticas. Mantiene una colección de relaciones con `ArticleCategory`.

### ArticleCategory

Representa la relación entre un artículo y una categoría. Es una entidad independiente con identificador propio y referencias a ambas entidades.

### UserRole

Enumerado que define los roles disponibles en Java:

- `PATIENT`
- `CAREGIVER`

La conversión a los valores almacenados en MariaDB se realiza mediante `UserRoleConverter`.

## Relaciones y mapeo ORM

| Relación | Anotación JPA | Descripción |
|---|---|---|
| `Article` - `ArticleCategory` | `@OneToMany` / `@ManyToOne` | Un artículo puede tener varias relaciones con categorías. |
| `Category` - `ArticleCategory` | `@OneToMany` / `@ManyToOne` | Una categoría puede estar relacionada con varios artículos. |
| `User` - `UserRole` | `@Convert` | Conversión del enumerado Java a los valores de MariaDB. |

Las relaciones entre `Article` y `ArticleCategory`, y entre `Category` y `ArticleCategory`, utilizan `CascadeType.ALL` y `orphanRemoval = true` en el lado `@OneToMany`.

La tabla `mensaje_contacto` no aparece en este diagrama porque todavía no dispone de una clase Java ni de un mapeo JPA.