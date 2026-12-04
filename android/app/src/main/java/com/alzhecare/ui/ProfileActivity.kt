package com.alzhecare.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.ViewModelProvider
import com.alzhecare.viewmodel.AlzheCareViewModel
import com.alzhecare.R
import kotlinx.coroutines.launch

class ProfileActivity : AppCompatActivity() {
    private lateinit var viewModel: AlzheCareViewModel
    private lateinit var name: EditText
    private lateinit var surname: EditText
    private lateinit var email: EditText
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        viewModel = ViewModelProvider(this)[AlzheCareViewModel::class.java]
        name = findViewById(R.id.etName)
        surname = findViewById(R.id.etSurname)
        email = findViewById(R.id.etEmail)
        status = findViewById(R.id.txtStatus)
        loadProfile()

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            lifecycleScope.launch {
                try {
                    val response = viewModel.updateProfile(
                        name.text.toString().trim(),
                        surname.text.toString().trim(),
                        email.text.toString().trim()
                    )
                    viewModel.saveToken(response.token)
                    status.text = "Los datos se han actualizado."
                } catch (e: Exception) {
                    status.text = e.message
                }
            }
        }

        findViewById<Button>(R.id.btnPassword).setOnClickListener {
            val current = findViewById<EditText>(R.id.etCurrentPassword).text.toString()
            val next = findViewById<EditText>(R.id.etNewPassword).text.toString()

            if (current.isBlank() || next.length < 8) {
                status.text =
                    "Introduce la contraseña actual y una nueva de al menos 8 caracteres."
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    viewModel.changePassword(current, next)
                    findViewById<EditText>(R.id.etCurrentPassword).text.clear()
                    findViewById<EditText>(R.id.etNewPassword).text.clear()
                    status.text = "La contraseña se ha actualizado."
                } catch (e: Exception) {
                    status.text = e.message
                }
            }
        }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            val password = EditText(this).apply {
                hint = "Contraseña actual"
                inputType =
                    android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            android.app.AlertDialog.Builder(this)
                .setTitle("Eliminar cuenta")
                .setMessage("Esta operación es definitiva. Introduce tu contraseña para continuar.")
                .setView(password)
                .setNegativeButton(
                    "Cancelar",
                    null
                )
                .setPositiveButton(
                    "Eliminar"
                ) { _, _ -> deleteAccount(password.text.toString()) }
                .show()
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener { logout() }
    }

    private fun loadProfile() = lifecycleScope.launch {
        try {
            val user = viewModel.profile()
            name.setText(user.nombre)
            surname.setText(user.apellidos)
            email.setText(user.correoElectronico)
        } catch (e: Exception) {
            status.text = e.message
            if (!viewModel.hasSession()) logout()
        }
    }

    private fun deleteAccount(password: String) = lifecycleScope.launch {
        try {
            val verification = viewModel.verifyPassword(password)
            if (verification.bloqueado) {
                status.text =
                    verification.message ?: "La verificación está bloqueada temporalmente."
                viewModel.clearSession()
                openHome()
                return@launch
            }
            if (!verification.verified) {
                status.text = verification.message
                    ?: "No se ha podido verificar la contraseña."
                return@launch
            }
            viewModel.deleteAccount()
            viewModel.clearSession()
            Toast.makeText(
                this@ProfileActivity,
                "Cuenta eliminada.",
                Toast.LENGTH_LONG
            ).show()
            openHome()
        } catch (e: Exception) {
            status.text = e.message
        }
    }

    private fun logout() {
        viewModel.clearSession()
        openHome()
    }

    private fun openHome() {
        val intent = Intent(
            this,
            MainActivity::class.java
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(intent)
        finish()
    }
}
