package com.alzhecare.model

data class User(
    val idUsuario: Int = 0,
    val nombre: String = "",
    val apellidos: String = "",
    val correoElectronico: String = "",
    val rol: String = "PATIENT"
)

data class AuthResponse(
    val token: String = "",
    val tokenType: String = "Bearer",
    val user: User? = null
)

data class Category(
    val idCategoria: Int = 0,
    val nombre: String = "",
    val descripcion: String? = null
)

data class Article(
    val idArticulo: Int = 0,
    val titulo: String = "",
    val contenido: String = "",
    val imagen: String? = null,
    val fuente: String? = null,
    val fechaPublicacion: String? = null,
    val categorias: List<Category> = emptyList()
)

data class PasswordVerification(
    val verified: Boolean = false,
    val message: String? = null,
    val intentosRestantes: Int = 0,
    val bloqueado: Boolean = false
)
