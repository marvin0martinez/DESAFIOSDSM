package com.example.desafio1_mg231425

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var etMontoTotal: EditText? = null
    private var etNumPersonas: EditText? = null
    private var etPropinaPersonalizada: EditText? = null
    private var rgPropina: RadioGroup? = null
    private var swIncluirIVA: Switch? = null
    private var tvResultado: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        etMontoTotal = findViewById(R.id.etMontoTotal)
        etNumPersonas = findViewById(R.id.etNumPersonas)
        etPropinaPersonalizada = findViewById(R.id.etPropinaPersonalizada)
        rgPropina = findViewById(R.id.rgPropina)
        swIncluirIVA = findViewById(R.id.swIncluirIVA)
        tvResultado = findViewById(R.id.tvResultado)
    }

    fun calcular(view: View?) {
        // Validate inputs
        val montoStr = etMontoTotal!!.text.toString().trim { it <= ' ' }
        val personasStr = etNumPersonas!!.text.toString().trim { it <= ' ' }

        if (montoStr.isEmpty() || personasStr.isEmpty()) {
            Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val montoTotal = montoStr.toDouble()
        val numPersonas = personasStr.toInt()

        if (numPersonas <= 0) {
            Toast.makeText(this, "El número de personas debe ser mayor a 0", Toast.LENGTH_SHORT)
                .show()
            return
        }

        // Get propina percentage
        val selectedId = rgPropina!!.checkedRadioButtonId
        val selectedRadio = findViewById<RadioButton>(selectedId)
        var porcentajePropina = 0.0
        if (selectedRadio != null && selectedRadio.id == R.id.rbOtro) {
            val propinaPersonalizadaStr =
                etPropinaPersonalizada!!.text.toString().trim { it <= ' ' }
            if (propinaPersonalizadaStr.isEmpty()) {
                Toast.makeText(this, "Ingresa un porcentaje personalizado", Toast.LENGTH_SHORT)
                    .show()
                return
            }
            porcentajePropina = propinaPersonalizadaStr.toDouble()
        } else if (selectedRadio != null) {
            porcentajePropina = selectedRadio.tag.toString().toDouble()
        }

        // Calculate
        val propina = montoTotal * porcentajePropina / 100
        val iva = if (swIncluirIVA!!.isChecked) montoTotal * 0.16 else 0.0
        val total = montoTotal + iva + propina
        val montoPorPersona = total / numPersonas

        // Display results
        tvResultado!!.text = String.format( "Propina Total: %.2f\nTotal a Pagar: %.2f\nPor Persona: %.2f", propina, total, montoPorPersona)
    }

    fun limpiar(view: View?) {
        etMontoTotal!!.setText("")
        etNumPersonas!!.setText("")
        etPropinaPersonalizada!!.setText("")
        rgPropina!!.clearCheck()
        swIncluirIVA!!.isChecked = false
        tvResultado!!.text = ""
    }
}