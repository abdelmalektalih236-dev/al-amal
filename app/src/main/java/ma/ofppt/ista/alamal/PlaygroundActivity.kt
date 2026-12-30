package ma.ofppt.ista.alamal

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ma.ofppt.ista.alamal.tp.s38.ui.theme.AlAmalTheme


class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AlAmalTestTheme {
                EcranEtape("Etape 07") {
                    Etape08()
                }
            }
        }
    }
}

@Composable
fun AlAmalTestTheme(content: @Composable () -> Unit) {
    AlAmalTheme {
        content()
    }
}

@Composable
fun etape01() {
    var nbr by remember { mutableStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        Text(text = "Le nombre des clients est : $nbr")
        Button(onClick = { nbr += 1 }) {
            Text(text = "Un client est arrivee !")
        }
    }
}

@Composable
fun EcranEtape(titre: String, contenue: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = titre,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(16.dp)
        )
        Box(
            Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            contenue()
        }
    }
}

@Composable
fun Bienvenue(nom: String) {
    Text(text = "Bienvenue: " + nom)
}

@Preview
@Composable
fun BienvenuePreview() {
    Bienvenue("Ahmed")
}

@Composable
fun LigneDePoste(nom: String, poste: Int) {
    Text(text = "Client: $nom, utilise le poste $poste")
}

@Composable
fun Etape04() {
    Column(Modifier.fillMaxSize()) {
        LigneDePoste("Ahmed", 1)
        LigneDePoste("Mhahmed", 2)
        LigneDePoste("Hayat", 3)
        LigneDePoste("Amin", 4)
        LigneDePoste("Amina", 5)
    }
}

@Composable
fun Etape05() {
    val client = listOf("Ahmed", "Mohammed", "Amina", "Hayat")
    Column(Modifier.fillMaxWidth()) {
        Text(text = "Le nombre des clients du jours: ${client.size}")
        for (i in 0 until client.size) {
            Text(text = "Le client ${client[i]} occupe le poste ${i + 1}")
        }
    }
}

@Composable
fun etatDuPoste(numero: Int, libre: Boolean) {
    if (libre) {
        Text(text = "Poste numero $numero : libre", color = Color.Green)
    } else {
        Text(text = "Poste numero $numero : occupé", color = Color.Red)
    }
}

@Composable
fun Etape06() {
    val etatPoste = listOf(true, false, false, true, true, false)
    // Ajout d'un Column pour afficher les éléments un sous l'autre (verticalement)
    Column {
        for (i in 0 until etatPoste.size) {
            etatDuPoste(numero = i + 1, libre = etatPoste[i])
        }
    }
}
@Composable
fun Etape07() {
    Column {
        Image(
            painter = painterResource(id = R.drawable.s32_salle_postes),
            contentDescription = "Image de la salle des postes"
        )
        Text(text = "Cybercafe al Amal : 12 Postes")
    }
}
@Composable
fun Etape08(){
    val horaires = stringArrayResource(R.array.s32_horaires)
    Column() {
        Text(text = stringResource(R.string.s32_slogan), color = Color.Red, fontWeight = FontWeight.Bold)
        for (h in horaires){
            Text(text = h)
        }
    }
}