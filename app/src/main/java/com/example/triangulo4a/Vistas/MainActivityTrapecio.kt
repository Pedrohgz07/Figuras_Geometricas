package com.example.triangulo4a.Vistas
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4a.Contratos.ContratoTrapecio
import com.example.triangulo4a.Presentador.TrapecioPresentador

class MainActivityTrapecio : AppCompatActivity(), ContratoTrapecio.Visit{
    private lateinit var presentador: ContratoTrapecio.Presentador

    private lateinit var etBaseMayor: EditText
    private lateinit var etBaseMenor: EditText
    private lateinit var etAltura: EditText
    private lateinit var etLado1: EditText
    private lateinit var etLado2: EditText
    private lateinit var tvResultado: TextView
    private lateinit var btnArea: Button
    private lateinit var btnPerimetro: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trapecio)

        // Vincular componentes
        etBaseMayor = findViewById(R.id.etBaseMayor)
        etBaseMenor = findViewById(R.id.etBaseMenor)
        etAltura = findViewById(R.id.etAltura)
        etLado1 = findViewById(R.id.etLado1)
        etLado2 = findViewById(R.id.etLado2)
        tvResultado = findViewById(R.id.tvResultado)
        btnArea = findViewById(R.id.btnArea)
        btnPerimetro = findViewById(R.id.btnPerimetro)

        presentador = PresentadorTrapecio(this)

        btnArea.setOnClickListener {
            val baseMayor = etBaseMayor.text.toString().toFloatOrNull() ?: 0f
            val baseMenor = etBaseMenor.text.toString().toFloatOrNull() ?: 0f
            val altura = etAltura.text.toString().toFloatOrNull() ?: 0f
            presentador.calcularArea(baseMayor, baseMenor, altura)
        }

        btnPerimetro.setOnClickListener {
            val baseMayor = etBaseMayor.text.toString().toFloatOrNull() ?: 0f
            val baseMenor = etBaseMenor.text.toString().toFloatOrNull() ?: 0f
            val lado1 = etLado1.text.toString().toFloatOrNull() ?: 0f
            val lado2 = etLado2.text.toString().toFloatOrNull() ?: 0f
            presentador.calcularPerimetro(baseMayor, baseMenor, lado1, lado2)
        }
    }

    override fun showArea(area: Float) {
        tvResultado.text = "Área del trapecio: %.2f".format(area)
    }

    override fun showPerimetro(perimetro: Float) {
        tvResultado.text = "Perímetro del trapecio: %.2f".format(perimetro)
    }

    override fun showError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}