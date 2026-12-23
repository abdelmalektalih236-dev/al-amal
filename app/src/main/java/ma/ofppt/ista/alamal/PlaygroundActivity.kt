package ma.ofppt.ista.alamal

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.s15_Theme_AlAmalS15_SansBarre)
        setContentView(R.layout.activity_playground)

        val onglets = findViewById<TabLayout>(R.id.onglets)
        val pages = findViewById<ViewPager2>(R.id.pages)
        pages.adapter = ViewerAdapter(activite = this)

        // Correction : passage direct de 'pages' sans étiquette
        TabLayoutMediator(onglets, pages) { tab, position ->
            when (position) {
                0 -> tab.text = "Accueil"
                1 -> tab.text = "Historique"
                else -> tab.text = "Params"
            }
        }.attach()
    }
}

class ViewerAdapter(activite: FragmentActivity) : FragmentStateAdapter(activite) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> AccueilFragement()
            1 -> HistoriqueFragement()
            else -> ParametresFragement()
        }
    }
}

// Déclaration des fragments associés à vos layouts XML
class AccueilFragement : Fragment(R.layout.s08_fragment_accueil)
class HistoriqueFragement : Fragment(R.layout.s08_fragment_historique)
class ParametresFragement : Fragment(R.layout.s08_fragment_parametres)