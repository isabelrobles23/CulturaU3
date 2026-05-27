package com.example.culturau

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.culturau.ui.theme.CulturaUTheme

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CulturaUTheme {
                HomeScreen(
                    onCreditosClick = {
                        val intent = Intent(this, CreditosActivity::class.java)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

data class Ganador(
    val nombre: String,
    val lugar: String,
    val foto: Int
)

data class Publicacion(
    val texto: String
)

@Composable
fun TiempoBox(
    numero: String,
    texto: String
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0E1726)
        )
    ) {

        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = numero,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = texto,
                color = Color.LightGray
            )
        }
    }
}

@Composable
fun EventoCardExpandible(
    titulo: String,
    imagen: Int,
    descripcion: String,
    permitido: String,
    noPermitido: String,
    creditos: String,
    dias: Int,
    horas: Int,
    minutos: Int,
    finalizado: Boolean = false,
    ganadores: List<Ganador> = emptyList()
) {

    var expandido by rememberSaveable(titulo) {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        ),

        shape = RoundedCornerShape(20.dp)

    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = titulo,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = if (expandido) "Cerrar" else "Más información",
                    color = Color.Yellow,
                    fontSize = 13.sp,
                    modifier = Modifier.clickable {
                        expandido = !expandido
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Imagen segura
            runCatching {

                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                )

            }.onFailure {

                Text(
                    text = "Imagen no encontrada",
                    color = Color.Red
                )
            }

            AnimatedVisibility(visible = expandido) {

                Column {

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "¿De qué trata?",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = descripcion,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "✅ Se permite:",
                        color = Color.Green,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = permitido,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "❌ No se permite:",
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = noPermitido,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "El evento comienza en",
                        color = Color.Yellow,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {

                        TiempoBox(
                            dias.toString(),
                            "Días"
                        )

                        TiempoBox(
                            horas.toString(),
                            "Horas"
                        )

                        TiempoBox(
                            minutos.toString(),
                            "Min"
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF16253D)
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {

                            Text(
                                text = "Créditos y premios",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = creditos,
                                color = Color.LightGray
                            )
                        }
                    }

                    if (finalizado && ganadores.isNotEmpty()) {

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "🏁 Evento finalizado",
                            color = Color.Red,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Ganadores",
                            color = Color.Yellow,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        ganadores.forEach { ganador ->

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 8.dp)
                            ) {

                                runCatching {

                                    Image(
                                        painter = painterResource(id = ganador.foto),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .size(55.dp)
                                            .clip(CircleShape)
                                    )

                                }.onFailure {

                                    Icon(
                                        imageVector = Icons.Default.AccountCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(55.dp),
                                        tint = Color.Gray
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {

                                    Text(
                                        text = ganador.nombre,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Text(
                                        text = ganador.lugar,
                                        color = Color.LightGray
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onCreditosClick: () -> Unit
) {

    var selectedItem by remember { mutableIntStateOf(0) }

    val fondoPantalla = Color(0xFF0F1C28)
    val colorTopBar = Color(0xFF1F3453)
    val colorCardPerfil = Color(0xFF68A8E8)
    val colorBottomBar = Color(0xFF000000)
    val colorBoton = Color(0xFF1A284C)
    val colorTexto = Color.White
    val colorSecundario = Color(0xFFFFFFFF)

    Scaffold(

        containerColor = fondoPantalla,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "CulturaU",
                        color = Color.White
                    )
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorTopBar
                )
            )
        },

        bottomBar = {

            NavigationBar(
                containerColor = colorBottomBar
            ) {

                NavigationBarItem(
                    selected = selectedItem == 0,
                    onClick = { selectedItem = 0 },

                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Inicio"
                        )
                    },

                    label = {
                        Text("Inicio")
                    }
                )

                NavigationBarItem(
                    selected = selectedItem == 1,
                    onClick = { selectedItem = 1 },

                    icon = {
                        Icon(
                            Icons.Default.Group,
                            contentDescription = "Facultades"
                        )
                    },

                    label = {
                        Text("Facultades")
                    }
                )

                NavigationBarItem(
                    selected = selectedItem == 2,
                    onClick = { selectedItem = 2 },

                    icon = {
                        Icon(
                            Icons.Default.Event,
                            contentDescription = "Eventos"
                        )
                    },

                    label = {
                        Text("Eventos")
                    }
                )

                NavigationBarItem(
                    selected = selectedItem == 3,
                    onClick = { selectedItem = 3 },

                    icon = {
                        Icon(
                            Icons.Default.Bookmark,
                            contentDescription = "Guardado"
                        )
                    },

                    label = {
                        Text("Guardado")
                    }
                )
            }
        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .padding(padding)
                .padding(16.dp)

        ) {

            item {

                Card(

                    modifier = Modifier.fillMaxWidth(),

                    colors = CardDefaults.cardColors(
                        containerColor = colorCardPerfil
                    ),

                    shape = RoundedCornerShape(24.dp)

                ) {

                    Column(

                        modifier = Modifier.padding(20.dp)

                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Perfil",
                                modifier = Modifier.size(90.dp),
                                tint = Color.White
                            )

                            Spacer(modifier = Modifier.width(16.dp))

                            Column {

                                Text(
                                    text = "Isabel Robles",
                                    color = colorTexto,
                                    style = MaterialTheme.typography.headlineSmall
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Lic. Informática",
                                    color = colorSecundario
                                )

                                Text(
                                    text = "3-5",
                                    color = colorSecundario
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(

                            onClick = onCreditosClick,

                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorBoton
                            ),

                            modifier = Modifier.fillMaxWidth()

                        ) {

                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Créditos"
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "Ver créditos acumulados",
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Actividades recientes",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            item {

                EventoCardExpandible(

                    titulo = "Rally deportivo y acuatico 2026",

                    imagen = R.drawable.evento1,

                    descripcion =
                        "Relly deportivo y acutico equipos de 8 a 10 integrantes.",

                    permitido =
                        "Celulares, cámaras y un cambio extra de ropa.",

                    noPermitido =
                        "Alcohol y objetos peligrosos.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "1er lugar: 4 créditos + premio monetario\n" +
                                "2do lugar: 3 créditos\n" +
                                "3er lugar: 2 crédito",

                    dias = 3,
                    horas = 12,
                    minutos = 45
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Maraton de conocimiento",

                    imagen = R.drawable.evento5,

                    descripcion =
                        "Maraton del conocimiento.",

                    permitido =
                        "Celulares, cámaras y cambio de ropa.",

                    noPermitido =
                        "Alcohol y objetos peligrosos.",

                    creditos =
                        "Participacion: 1 crédito\n" +
                        "2 creditos al ganador\n",
                     dias= 3,
                    horas = 12,
                    minutos = 45
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Torneo Dragon Ball FighterZ 🎮",

                    imagen = R.drawable.evento2,

                    descripcion =
                        "Demuestra tus habilidades en Dragon Ball FighterZ.",

                    permitido =
                        "Celular y cámara.",

                    noPermitido =
                        "Lenguaje ofensivo.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "1er lugar: 2 créditos + premio monetario\n" +
                                "2do lugar: 1.5 créditos\n" +
                                "3er lugar: 1 crédito",

                    dias = 0,
                    horas = 0,
                    minutos = 0,

                    finalizado = true,

                    ganadores = listOf(

                        Ganador(
                            "Isabel Robles",
                            "🥇 1er Lugar",
                            R.drawable.perfil1
                        ),

                        Ganador(
                            "Carlos López",
                            "🥈 2do Lugar",
                            R.drawable.perfil2
                        ),

                        Ganador(
                            "Ana García",
                            "🥉 3er Lugar",
                            R.drawable.perfil3
                        )
                    )
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Expo Anime y Cosplay 🎭",

                    imagen = R.drawable.evento1,

                    descripcion =
                        "Evento de cosplay, anime y concursos temáticos.",

                    permitido =
                        "Disfraces, cámaras y accesorios cosplay.",

                    noPermitido =
                        "Objetos peligrosos.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "1er lugar: 3 créditos + premio monetario\n" +
                                "2do lugar: 2 créditos\n" +
                                "3er lugar: 1 crédito",

                    dias = 6,
                    horas = 14,
                    minutos = 20
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Concurso de Baile Urbano 🕺",

                    imagen = R.drawable.evento2,

                    descripcion =
                        "Competencia de baile entre facultades.",

                    permitido =
                        "Vestuario urbano y música.",

                    noPermitido =
                        "Lenguaje ofensivo.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "1er lugar: 4 créditos\n" +
                                "2do lugar: 3 créditos\n" +
                                "3er lugar: 2 créditos",

                    dias = 2,
                    horas = 9,
                    minutos = 15
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Festival Gastronómico 🍔",

                    imagen = R.drawable.evento1,

                    descripcion =
                        "Competencia y venta de comida universitaria.",

                    permitido =
                        "Utensilios de cocina.",

                    noPermitido =
                        "Alcohol o sustancias peligrosas.",

                    creditos =
                        "Participar: 1 crédito\n" +
                                "1er lugar: 5 créditos + premio monetario\n" +
                                "2do lugar: 3 créditos\n" +
                                "3er lugar: 2 créditos",

                    dias = 4,
                    horas = 11,
                    minutos = 50
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Maratón Universitario 🏃",

                    imagen = R.drawable.evento2,

                    descripcion =
                        "Carrera universitaria de resistencia física.",

                    permitido =
                        "Ropa deportiva y agua.",

                    noPermitido =
                        "Empujar participantes.",

                    creditos =
                        "Participar: 1 crédito\n" +
                                "Ganador: 3 créditos",

                    dias = 0,
                    horas = 1,
                    minutos = 20
                )

                Text(
                    text = "⏰ Finaliza hoy a las 8:30 PM",
                    color = Color.Yellow,
                    modifier = Modifier.padding(bottom = 20.dp)
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Conferencia IA 🤖",

                    imagen = R.drawable.evento1,

                    descripcion =
                        "Conferencia sobre inteligencia artificial.",

                    permitido =
                        "Laptop y celular.",

                    noPermitido =
                        "Interrumpir ponencias.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "Asistencia completa: 1 crédito",

                    dias = 0,
                    horas = 2,
                    minutos = 5
                )

                Text(
                    text = "⏰ Finaliza hoy a las 10:00 PM",
                    color = Color.Yellow,
                    modifier = Modifier.padding(bottom = 20.dp)
                )
            }

            item {

                EventoCardExpandible(

                    titulo = "Torneo Dragon Ball FighterZ 🎮",

                    imagen = R.drawable.evento2,

                    descripcion =
                        "Demuestra tus habilidades en Dragon Ball FighterZ.",

                    permitido =
                        "Celular y cámara.",

                    noPermitido =
                        "Lenguaje ofensivo.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "1er lugar: 2 créditos + premio monetario\n" +
                                "2do lugar: 1.5 créditos\n" +
                                "3er lugar: 1 crédito",

                    dias = 0,
                    horas = 0,
                    minutos = 0,

                    finalizado = true,

                    ganadores = listOf(

                        Ganador(
                            "Isabel Robles",
                            "🥇 1er Lugar",
                            R.drawable.perfil1
                        ),

                        Ganador(
                            "Carlos López",
                            "🥈 2do Lugar",
                            R.drawable.perfil2
                        ),

                        Ganador(
                            "Ana García",
                            "🥉 3er Lugar",
                            R.drawable.perfil3
                        )
                    )
                )
            }


            item{

                EventoCardExpandible(

                    titulo = "Concurso de Fotografía 📸",

                    imagen = R.drawable.evento1,

                    descripcion =
                        "Competencia de fotografía artística.",

                    permitido =
                        "Cámaras y celulares.",

                    noPermitido =
                        "Editar imágenes con IA.",

                    creditos =
                        "Participar: 0.5 créditos\n" +
                                "1er lugar: 4 créditos + premio monetario",

                    dias = 0,
                    horas = 0,
                    minutos = 0,

                    finalizado = true,

                    ganadores = listOf(

                        Ganador(
                            "Liza yanthe medrano martines",
                            "🥇 1er Lugar",
                            R.drawable.perfil1
                        ),

                        Ganador(
                            "Norma isabel quiroa robles",
                            "🥈 2do Lugar",
                            R.drawable.perfil3
                        ),

                        Ganador(
                            "Sergio alejandro ordoñez mayorquin",
                            "🥉 3er Lugar",
                            R.drawable.perfil2
                        )
                    )
                )
            }
        }
    }
}