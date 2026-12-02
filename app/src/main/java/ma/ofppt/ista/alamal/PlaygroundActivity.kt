package ma.ofppt.ista.alamal


import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)


//        val chk1 = findViewById<CheckBox>(R.id.chk1)
//        val edittx1 = findViewById<EditText>(R.id.edittx1)
//
//        chk1.setOnCheckedChangeListener { buttonView, isChecked ->
//            if (isChecked) {
//                edittx1.inputType = TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
//            } else {
//                edittx1.inputType = TYPE_CLASS_TEXT  + TYPE_TEXT_VARIATION_PASSWORD
//            }
//        }

        val edtTreatment = findViewById<EditText>(R.id.edtNomFocus)
        val edtTel = findViewById<EditText>(R.id.edtTelFocus)
        val txtFocus = findViewById<TextView>(R.id.txtFocus)
        val insA = abc(txtFocus)
        edtTreatment.onFocusChangeListener = insA
        edtTel.onFocusChangeListener = insA


    }

    class abc(val txtFocus: TextView) : View.OnFocusChangeListener {
        override fun onFocusChange(v: View?, hasFocus: Boolean) {

            if (hasFocus) {
                val champsClick = v as EditText

                txtFocus.text = "Vous avez sélectionné" + v?.hint
                v?.setBackgroundColor(Color.parseColor("#FFF3CD"))
            } else {
                v?.setBackgroundColor(Color.TRANSPARENT)
            }
        }


    }

}