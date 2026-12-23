package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.disklrucache.DiskLruCache
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.concurrent.thread


// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.s15_Theme_AlAmalS15_SansBarre)
        setContentView(R.layout.activity_playground)


//        val chargement = findViewById<View>(R.id.chargement)
//        val txtPostes = findViewById<TextView>(R.id.txtPostes)
//        val btnCompteur = findViewById<Button>(R.id.btnCompteur)
//        val btnCharger = findViewById<Button>(R.id.btnCharger)
//        val txtCompteur = findViewById<TextView>(R.id.txtCompteur)
//
//        var click = 0
//        btnCompteur.setOnClickListener {
//            click += 1
//            txtCompteur.text = "Clics : $click"
//        }
//        btnCharger.setOnClickListener {
//            chargement.visibility = View.VISIBLE
//            btnCharger.isEnabled = false
//
//
//
//            lifecycleScope.launch{
//                txtPostes.text = chargerPostes()
//                chargement.visibility = View.GONE
//                btnCharger.isEnabled = true
//            }
//        }
        // Étape 4 — Dispatchers.Default : un CALCUL long sans bloquer l'écran
        val btnCalculer = findViewById<Button>(R.id.btnCalculer)
        val txtCalcul = findViewById<TextView>(R.id.txtCalcul)
        btnCalculer.setOnClickListener {
            txtCalcul.text = "Calcul en cours…"
            btnCalculer.isEnabled = false
            // launch démarre sur Dispatchers.Main
            lifecycleScope.launch {
                val resultat = compterPremiers(3000000)  // le calcul tourne ailleurs ; « +1 » répond toujours
                btnCalculer.isEnabled = true
                // NOUVEAU Thread.currentThread().name : le nom du thread qui exécute CETTE ligne
                txtCalcul.text = resultat + "\nAffiché sur : " + Thread.currentThread().name


            }

        }
    }

    //suspend fun chargerPostes(): String {
//    return withContext(Dispatchers.IO)
//    {
//        delay(5000)
//        "Poste01\nPoste02\nPoste03\nPoste04\nPoste05\nPoste06\nPoste07\n"
//    }
//}
    suspend fun compterPremiers(max: Int): String {
        return withContext(Dispatchers.Default) {


            var nb = 0
            for (n in 2..max) {
                // n est premier s'il n'a aucun diviseur d entre 2 et la racine de n
                var premier = true
                var d = 2
                while (d * d <= n && premier) {
                    if (n % d == 0) {
                        premier = false
                    }
                    d = d + 1
                }
                if (premier) {
                    nb = nb + 1
                }
            }

            "Nombres premiers jusqu'à " + max + " : " + nb + "\nCalculé sur : " + Thread.currentThread().name
        }
    }
}