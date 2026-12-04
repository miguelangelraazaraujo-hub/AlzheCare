package com.alzhecare.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.TextStyle
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.text.font.FontWeight
import com.alzhecare.R
import androidx.compose.ui.unit.sp
import com.alzhecare.data.SessionStore

private val Indigo = Color(0xFF4658D9)
private val Lavender = Color(0xFF8067D9)
private val Ink = Color(0xFF19233B)
private val Canvas = Color(0xFFF5F7FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val darkMode = isSystemInDarkTheme()
            MaterialTheme(
                colorScheme = if (darkMode) darkColorScheme(
                    primary = Color(0xFF9AA5FF),
                    secondary = Color(0xFFB6A5FF),
                    background = Color(0xFF111827),
                    surface = Color(0xFF202A3A)
                ) else lightColorScheme(primary = Indigo, secondary = Lavender, background = Canvas)
            ) {
                CompositionLocalProvider(
                    LocalTextStyle provides TextStyle(
                        fontFamily = FontFamily(
                            Font(R.font.montserrat_variable)
                        )
                    )
                ) {
                    HomeScreen(
                        darkMode = darkMode,
                        signedIn = SessionStore(this).token() != null,
                        onArticles = {
                            startActivity(
                                Intent(
                                    this,
                                    ArticlesActivity::class.java
                                )
                            )
                        },
                        onProfile = {
                            startActivity(
                                Intent(
                                    this,
                                    ProfileActivity::class.java
                                )
                            )
                        },
                        onLogin = {
                            startActivity(
                                Intent(
                                    this,
                                    LoginActivity::class.java
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    darkMode: Boolean,
    signedIn: Boolean,
    onArticles: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    val background = if (darkMode) Color(0xFF111827) else Canvas
    val ink = if (darkMode) Color(0xFFF3F5FC) else Ink
    val card = if (darkMode) Color(0xFF202A3A) else Color.White

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 30.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Image(
                painter = painterResource(
                    if (darkMode) R.drawable.alzhecare_logo_dark
                    else R.drawable.alzhecare_logo
                ),
                contentDescription = "AlzheCare",
                modifier = Modifier
                    .height(54.dp)
                    .width(190.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Text(
                "Acompañamiento, información y cuidado",
                color = ink,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = card)
            ) {
                Column(
                    Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Información para cada día",
                        color = ink,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Consulta contenidos sobre el Alzheimer, el cuidado y el bienestar de las personas y sus familias.",
                        color = ink.copy(alpha = .75f),
                        lineHeight = 23.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Button(
                        onClick = onArticles,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Explorar artículos")
                    }
                }
            }
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor =
                        if (darkMode) Color(0xFF302B4A)
                        else Color(0xFFEDEBFF)
                )
            ) {
                Column(
                    Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        if (signedIn) "Tu espacio personal"
                        else "Accede a tu espacio",
                        color = ink,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Gestiona tus datos personales y la seguridad de tu cuenta.",
                        color = ink.copy(alpha = .75f),
                        lineHeight = 23.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Button(
                        onClick =
                            if (signedIn) onProfile
                            else onLogin,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Lavender)
                    ) {
                        Text(
                            if (signedIn) "Mi perfil"
                            else "Iniciar sesión"
                        )
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Text(
                "AlzheCare · Información y apoyo",
                color = ink.copy(alpha = .55f),
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}
