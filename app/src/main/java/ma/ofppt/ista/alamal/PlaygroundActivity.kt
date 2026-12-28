package ma.ofppt.ista.alamal

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.s15_Theme_AlAmalS15_SansBarre)
        setContentView(R.layout.activity_playground)
    val barre = findViewById<MaterialToolbar>(R.id.barre)
    setSupportActionBar(barre)
    val tiroir = findViewById<DrawerLayout>(R.id.tiroir)
    val button  = ActionBarDrawerToggle(this,tiroir,barre , R.string.s19_ouvrir_tiroir,R.string.s19_fermer_tiroir)
    tiroir.addDrawerListener(button)
    button.syncState()
    val navView = findViewById<NavigationView>(R.id.navView)
    val txt = findViewById<TextView>(R.id.txt)
    navView.setNavigationItemSelectedListener{item->
        txt.text = "vous avez choisir :" +item.title
        tiroir.closeDrawer(GravityCompat.START)
        true
    }
    }
}
