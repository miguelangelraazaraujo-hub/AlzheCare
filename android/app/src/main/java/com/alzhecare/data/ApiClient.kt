package com.alzhecare.data

import com.alzhecare.BuildConfig
import com.alzhecare.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException
import java.net.URLEncoder
import java.util.concurrent.TimeUnit

class ApiClient(private val session: SessionStore) {
    private val gson = Gson()
    private val jsonType = "application/json; charset=utf-8".toMediaType()
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    private inline fun <reified T> request(
        path: String,
        method: String = "GET",
        body: Any? = null
    ): T {
        val builder = Request.Builder().url(BuildConfig.API_BASE_URL.trimEnd('/') + path)
            .header("Accept", "application/json")

        if (!path.startsWith("/api/auth/login") && !path.startsWith("/api/auth/register")) {
            session.token()?.let { builder.header("Authorization", "Bearer $it") }
        }

        val requestBody = body?.let { gson.toJson(it).toRequestBody(jsonType) }

        builder.method(
            method, when (method) {
                "GET", "DELETE" -> if (method == "DELETE" && requestBody != null) requestBody else null
                else -> requestBody ?: "{}".toRequestBody(jsonType)
            }
        )

        val response = client.newCall(builder.build()).execute()

        try {
            val text = response.body?.string().orEmpty()

            if (!response.isSuccessful) {
                if (response.code == 401) session.clear()

                val message = runCatching {
                    val map = gson.fromJson(text, Map::class.java)
                    (map["detail"] ?: map["message"] ?: map["error"])?.toString()
                }.getOrNull()

                throw IOException(
                    message ?: when (response.code) {
                        401 -> "La sesión ha caducado. Inicia sesión de nuevo."
                        403 -> "No tienes permisos para realizar esta operación."
                        404 -> "No se ha encontrado la información solicitada."
                        409 -> "Ya existe una cuenta con esos datos."
                        in 500..599 -> "El servidor no está disponible."
                        else -> "No se ha podido completar la solicitud."
                    }
                )
            }

            if (T::class == Unit::class || text.isBlank()) return Unit as T
            return gson.fromJson(text, object : TypeToken<T>() {}.type)
        } finally {
            response.close()
        }
    }

    fun login(email: String, password: String) =
        request<AuthResponse>(
            "/api/auth/login",
            "POST",
            mapOf("correoElectronico" to email, "contrasena" to password)
        )

    fun register(
        name: String,
        surname: String,
        email: String,
        password: String,
        role: String
    ) =
        request<AuthResponse>(
            "/api/auth/register",
            "POST",
            mapOf(
                "nombre" to name,
                "apellidos" to surname,
                "correoElectronico" to email,
                "contrasena" to password,
                "rol" to role
            )
        )

    fun currentUser() = request<User>(
        "/api/users/me"
    )

    fun categories() = request<List<Category>>(
        "/api/categories"
    )

    fun articles(
        search: String = "",
        categoryIds: List<Int> = emptyList()
    ): List<Article> {

        val params = buildList {
            if (search.isNotBlank())
                add(
                    "search=" + URLEncoder.encode(
                        search.trim(),
                        "UTF-8"
                    )
                )

            if (categoryIds.isNotEmpty())
                add(
                    "categoryIds=" + categoryIds.joinToString(
                        ","
                    )
                )

        }.joinToString("&")

        return request(
            "/api/articles" + if (params.isNotEmpty()) "?$params" else ""
        )
    }

    fun updateProfile(name: String, surname: String, email: String) = request<AuthResponse>(
        "/api/users/me",
        "PUT",
        mapOf("nombre" to name, "apellidos" to surname, "correoElectronico" to email)
    )

    fun verifyPassword(password: String) = request<PasswordVerification>(
        "/api/users/me/verify-password",
        "POST",
        mapOf("contrasenaActual" to password)
    )

    fun changePassword(current: String, next: String) = request<Unit>(
        "/api/users/me/password",
        "PUT",
        mapOf("contrasenaActual" to current, "nuevaContrasena" to next)
    )

    fun deleteAccount() = request<Unit>("/api/users/me", "DELETE")
}
