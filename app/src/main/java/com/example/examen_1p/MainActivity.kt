package com.example.examen_1p



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examen_1p.ui.theme.Examen_1PTheme
import androidx.compose.ui.unit.sp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen_1PTheme {
                ExamenParcialPApp()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilledCardExample() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        modifier = Modifier
            .size(width = 300.dp, height = 400.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Científico e inventor visionario y atormentado de la serie Arcane, originario de Zaun (la ciudad subterránea) que crea Hextech junto a Jayce. Su búsqueda de la perfección para la humanidad, influenciada por su enfermedad y una visión radical de eliminar las imperfecciones humanas, lo lleva a una transformación biomecánica que lo convierte en el Heraldo de la Máquina, buscando trascender la carne y los sentimientos. ",
                modifier = Modifier.padding(20.dp),
                textAlign = TextAlign.Center,
                fontSize = 19.sp

            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ExamenParcialPApp() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .wrapContentSize(Alignment.Center)
    ) {
        ExamenWithButtonAndImage()
        FloatingActionButton(
            onClick = {  },

        ) {
            Icon(Icons.Filled.Add, "Floating action button.")
        }
    }



}


@Composable
fun ExamenWithButtonAndImage(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp) //
    ) {
        Image(
            painter = painterResource(id = R.drawable.viktor_skin),
            contentDescription = "Logo de la app",
            modifier = Modifier
                .size(300.dp)

        )

        Text(text = "VIKTOR")



        FilledCardExample()


    }
}


