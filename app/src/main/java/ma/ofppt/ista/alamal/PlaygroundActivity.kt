package ma.ofppt.ista.alamal

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.animation.BounceInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_playground)
        val imgLogo = findViewById<ImageView>(R.id.imgLogo)
        val txt = findViewById<TextView>(R.id.txt)
        val btn = findViewById<Button>(R.id.btn)

        btn.setOnClickListener {
            val tourner = ObjectAnimator.ofFloat(imgLogo, "rotation", 0f, 360f)
            tourner.duration = 1000
            tourner.start()

            val tomber = ObjectAnimator.ofFloat(txt, "translationY", -300f, 0f)
            tomber.duration = 2000
            tomber.interpolator = BounceInterpolator()
            tomber.start()
        }

    }
}
