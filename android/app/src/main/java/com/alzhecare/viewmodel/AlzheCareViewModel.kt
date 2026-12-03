package com.alzhecare.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.alzhecare.data.ApiClient
import com.alzhecare.data.SessionStore
import com.alzhecare.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AlzheCareViewModel(application: Application) : AndroidViewModel(application) {
    private val session = SessionStore(application)
    private val api = ApiClient(session)

    fun saveToken(token: String) = session.saveToken(token)
    fun hasSession(): Boolean = session.token() != null
    fun clearSession() = session.clear()

    suspend fun login(email: String, password: String): AuthResponse = withContext(Dispatchers.IO) { api.login(email, password) }
    suspend fun register(name: String, surname: String, email: String, password: String, role: String): AuthResponse = withContext(Dispatchers.IO) { api.register(name, surname, email, password, role) }
    suspend fun categories(): List<Category> = withContext(Dispatchers.IO) { api.categories() }
    suspend fun articles(search: String, categoryIds: List<Int>): List<Article> = withContext(Dispatchers.IO) { api.articles(search, categoryIds) }
    suspend fun profile(): User = withContext(Dispatchers.IO) { api.currentUser() }
    suspend fun updateProfile(name: String, surname: String, email: String): AuthResponse = withContext(Dispatchers.IO) { api.updateProfile(name, surname, email) }
    suspend fun changePassword(current: String, next: String) = withContext(Dispatchers.IO) { api.changePassword(current, next) }
    suspend fun verifyPassword(password: String): PasswordVerification = withContext(Dispatchers.IO) { api.verifyPassword(password) }
    suspend fun deleteAccount() = withContext(Dispatchers.IO) { api.deleteAccount() }
}
