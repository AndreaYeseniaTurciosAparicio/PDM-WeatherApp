package com.example.weatherapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            visualizar()
        }
    }
}

@Composable
fun PantallaClima() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF72EAFF),
                        Color(0xFFC96BFF),
                        Color(0xFF003888)
                    )
                )
            )
            .padding(16.dp)
    ) {

        Column {
            Text(
                "El Salvador",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "25°C", color = Color.White,
                fontSize = 50.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Soleado",
                color = Color.White,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            "PRONÓSTICO POR HORAS",
            color = Color.White.copy(0.7f),
            fontSize = 14.sp)

        Spacer(modifier = Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            val horas = listOf(
                Triple("12:00", "☀️", "25°"),
                Triple("14:00", "☀️", "26°"),
                Triple("16:00", "🌤️", "24°"),
                Triple("18:00", "🌥️", "22°"),
                Triple("20:00", "🌙", "20°")
            )

            horas.forEach {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        it.first,
                        color = Color.White,
                        fontSize = 12.sp)
                    Text(
                        it.second,
                        fontSize = 20.sp)
                    Text(
                        it.third,
                        color = Color.White,
                        fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("DETALLES", color = Color.White.copy(0.7f))

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "Humedad",
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Text(
                            "65%",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column {
                        Text(
                            "Viento",
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Text(
                            "12km/h",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "Presión",
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Text(
                            "1012hPa",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column {
                        Text(
                            "UV",
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Text(
                            "5",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("PRONÓSTICO SEMANAL", color = Color.White.copy(0.7f))
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                val dias = listOf(
                    Triple("Lun", "☀️", "28° / 22°"),
                    Triple("Mar", "🌤️", "27° / 21°"),
                    Triple("Mié", "🌧️", "26° / 20°"),
                    Triple("Jue", "🌥️", "25° / 19°"),
                    Triple("Vie", "🌤️", "24° / 18°")
                )

                dias.forEach {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(it.first, color = Color.White)
                        Text(it.second, fontSize = 18.sp)
                        Text(it.third, color = Color.White)
                    }
                }
            }
        }
    }
}


@Composable

fun PantallaPrincipal() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF72EAFF),
                        Color(0xFF72C2FF),
                        Color(0xFF003888)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(700.dp)
                .padding(35.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "El Salvador",
                fontSize = 25.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "25°C",
                fontSize = 60.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "\uD83E\uDDED",
                fontSize = 85.sp
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.2f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "HUM",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "65%",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "VIENTO",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "12 km/h",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "LLUVIA",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "10%",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),
                modifier = Modifier.padding(bottom = 30.dp)
            ) {
                Text(
                    text = "ACTUALIZAR",
                    color = Color(0xFF003888),
                    fontWeight = FontWeight.Bold
                )
            }
        }

    }
}

@Composable
@Preview
fun visualizar() {
    PantallaPrincipal()
    //PantallaClima()
}