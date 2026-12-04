package com.alzhecare.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.ViewModelProvider
import com.alzhecare.viewmodel.AlzheCareViewModel
import com.alzhecare.R
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var viewModel: AlzheCareViewModel
    private var registering = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        viewModel = ViewModelProvider(this)[AlzheCareViewModel::class.java]

        val name = findViewById<EditText>(R.id.etName)
        val surname = findViewById<EditText>(R.id.etSurname)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val role = findViewById<Spinner>(R.id.spRole)
        val title = findViewById<TextView>(R.id.txtTitle)
        val submit = findViewById<Button>(R.id.btnSubmit)
        val toggle = findViewById<TextView>(R.id.btnToggle)
        val error = findViewById<TextView>(R.id.txtError)

        toggle.setOnClickListener {
            registering = !registering
            name.visibility = if (registering) View.VISIBLE else View.GONE
            surname.visibility = if (registering) View.VISIBLE else View.GONE
            role.visibility = if (registering) View.VISIBLE else View.GONE
            title.text = if (registering) "Crear cuenta" else "Iniciar sesión"
            submit.text = if (registering) "Registrarme" else "Entrar"
            toggle.text =
                if (registering) "¿Ya tienes cuenta? Inicia sesión"
                else "¿No tienes cuenta? Regístrate"
            error.visibility = View.GONE
        }

        submit.setOnClickListener {
            val mail = email.text.toString().trim()
            val pass = password.text.toString()
            if (
                mail.isBlank() || pass.isBlank() || (registering && (name.text.isBlank() || surname.text.isBlank()))
            ) {
                error.text = "Completa todos los campos."
                error.visibility = View.VISIBLE
                return@setOnClickListener
            }
            submit.isEnabled = false
            lifecycleScope.launch {
                try {
                    val result = if (registering) viewModel.register(
                        name.text.toString().trim(),
                        surname.text.toString().trim(),
                        mail,
                        pass,
                        if (role.selectedItemPosition == 0) "PATIENT" else "CAREGIVER"
                    ) else viewModel.login(
                        mail,
                        pass
                    )
                    viewModel.saveToken(result.token)
                    startActivity(
                        Intent(
                            this@LoginActivity,
                            ProfileActivity::class.java
                        )
                    )
                    finish()
                } catch (e: Exception) {
                    error.text = e.message ?: "No se ha podido completar la operación."
                    error.visibility = View.VISIBLE
                } finally {
                    submit.isEnabled = true
                }
            }
        }
    }
}
