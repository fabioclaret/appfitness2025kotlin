package android.fabio.appfitness2025kotlin

import android.content.DialogInterface
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class IcmActivity : AppCompatActivity() {
    private lateinit var editWeight:EditText
    private lateinit var editHeight:EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_icm)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        editWeight = findViewById(R.id.edit_imc_weight)
        editHeight = findViewById(R.id.edit_imc_height)
        val btnSend:Button = findViewById(R.id.btn_imc_send)

        btnSend.setOnClickListener {
            if(!validate()){
                Toast.makeText(this, R.string.fields_message,Toast.LENGTH_LONG).show();
                return@setOnClickListener
            }
            var weight = editWeight.text.toString().toInt()
            var height = editHeight.text.toString().toInt()

            val result = calculate(weight,height)
            Log.d("teste", "onCreate: Resultado $result: ")

            val imcResponseId = imcResponse( result )
            var dialog = AlertDialog.Builder(this)
            .setTitle(getString(R.string.imc_response, result))
            .setMessage(imcResponseId)
            .setPositiveButton(android.R.string.ok
            ) { dialog, witch -> }
            .create().show()
        }

    }

    @StringRes
    private fun imcResponse(imc: Double): Int {
        return when{
            imc < 15.0 ->R.string.imc_severely_low_weight
            imc < 16.0 ->R.string.imc_very_low_weight
            imc < 18.5 ->R.string.imc_low_weight
            imc < 25.0 ->R.string.normal
            imc < 30.0 ->R.string.imc_high_weight
            imc < 35.0 ->R.string.imc_so_high_weight
            imc < 40.0 ->R.string.imc_severely_high_weight
            else -> R.string.imc_extreme_weight
        }


    }

    private fun validate(): Boolean {
        if (editWeight.text.toString().isNotEmpty()
            && editHeight.text.toString().isNotEmpty()
            && !editWeight.text.toString().startsWith("0")
            && !editHeight.text.toString().startsWith("0")
        ) {
            return true
        } else {
            return false
        }
    }

    private fun calculate(weight:Int, height:Int):Double{
        //imc = peso/(altura * altura)
        return weight/(( height/100.0 ) * ( height/100.0 ))
    }
}