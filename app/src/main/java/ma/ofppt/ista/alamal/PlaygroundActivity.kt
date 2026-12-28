package ma.ofppt.ista.alamal

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.animation.BounceInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeCompilerApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.fromColorLong
import androidx.compose.ui.tooling.preview.Preview
import ma.ofppt.ista.alamal.tp.s32.ui.theme.AlAmalTheme
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            AlAmalTheme {
                EcranEtape("Etape 01"){
                    E6LstPosteLoop()
                }
            }
        }
    }
}
@Composable
fun Etape01(){
    Column {
        var poste by remember { mutableStateOf(0) }
        Text(
            text = "Poste occupee : $poste",
            fontSize = 22.sp
        )
        Button(
            onClick = { poste += 1 }
        ){
            Text("Un Client est arrivee")
        }
    }
}

@Composable
fun EcranEtape(titre: String, contenu: @Composable  () -> Unit) {
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Text(
            text = titre,
            fontSize = 22.sp,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .statusBarsPadding()
                .padding(10.dp)
        )
        Box(Modifier.fillMaxSize().padding(10.dp)
            .statusBarsPadding()
        )
        {
            contenu()
        }
    }
}

@Composable
fun Bienvenue(nom: String) {
    Text(text = "Bonjour $nom, bienvenue chez Al Amal !")
}

@Preview(showBackground = true)
@Composable
fun BienvenuePreview() {
    AlAmalTheme {
        Bienvenue(nom = "Hayat")
    }
}


@Composable
fun LigneDePoste(name: String, poste: Int){
    Text(text = "$name - $poste")
}

@Composable
fun E5LstPoste(){
    Column {
        LigneDePoste("Hayat", 1)
        LigneDePoste("ahmed", 2)
        LigneDePoste("Mhamed", 3)
    }
}

@Composable
fun E6LstPosteLoop(){
    val clients = listOf("Client 01","Client 02","Client 02","Client 04")
    Column {
        Text(text = "Le nombre des cliens : ${clients.size}", fontSize = 24.sp)
        for (i in clients){
            Text(text = "- $i")
        }

    }
}
