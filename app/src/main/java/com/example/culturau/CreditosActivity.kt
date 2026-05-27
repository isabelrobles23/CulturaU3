package com.example.culturau

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.culturau.ui.theme.CulturaUTheme

class CreditosActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CulturaUTheme {
                PantallaCreditos()
            }
        }
    }
}

data class Evento(
    val nombre: String,
    val creditos: Int,
    val imagen: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCreditos() {

    val eventos = listOf(

        Evento(
            "Carrera de colores",
            5,
            R.drawable.evento1
        ),

        Evento(
            "Dragonball fighterz",
            4,
            R.drawable.evento2
        ),

        Evento(
            "Boxeo",
            3,
            R.drawable.evento3
        ),

        Evento(
            "Super smash bros",
            6,
            R.drawable.evento4
        )
    )

    // ===== COLORES EDITABLES =====

    val colorFondo = Color(0xFF0F1C28)

    val colorBarra = Color(0xFF1F3453)

    val colorTarjetaPerfil = Color(0xFFE0AD29)

    val colorTarjetaEvento = Color(0xFF2E4065)

    val colorTexto = Color.White

    val colorCreditos = Color(0xFF6AFA17)

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Créditos",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorBarra
                )
            )
        },

        containerColor = colorFondo

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            item {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // FOTO DEL ALUMNO

                    Image(
                        painter = painterResource(id = R.drawable.perfil3),
                        contentDescription = "Foto alumno",
                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    // TARJETA DE INFORMACIÓN

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = colorTarjetaPerfil
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = "Norma Isabel Quiroa Robles",
                                color = colorTexto,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Lic. en informatica 3-5",
                                color = colorTexto
                            )

                            Text(
                                text = "No. Cuenta: 20260045",
                                color = colorTexto
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                // TOTAL DE CRÉDITOS

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "TOTAL DE CRÉDITOS",
                        color = colorTexto,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "18",
                        color = colorCreditos,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = "Eventos Participados",
                    color = colorTexto,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            // EVENTOS

            items(eventos) { evento ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = colorTarjetaEvento
                    ),

                    shape = RoundedCornerShape(18.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // IMAGEN DIFERENTE POR EVENTO

                        Image(
                            painter = painterResource(id = evento.imagen),
                            contentDescription = "Evento",
                            modifier = Modifier
                                .size(80.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = evento.nombre,
                                color = colorTexto,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Créditos",
                                    tint = colorCreditos
                                )

                                Spacer(modifier = Modifier.width(6.dp))

                                Text(
                                    text = "${evento.creditos} créditos",
                                    color = colorTexto
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}