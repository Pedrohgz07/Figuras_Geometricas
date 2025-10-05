package com.example.triangulo4a.Vistas
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4a.Contratos.ContratoCirculo
import com.example.triangulo4a.Presentador.CirculoPresenter
import com.example.triangulo4a.R

class  MainActivityCirculo : AppCompatActivity(), ContratoCirculo.Vista {
    private lateinit var txvResultado: TextView
    private lateinit var presentador: ContratoCirculo.Presentador

    fun setPresentador(presentador: ContratoCirculo.Presentador) {
        this.presentador = presentador
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.circulo_main)

        val txtRadio: EditText = findViewById(R.id.edtRadio)
        val btnArea: Button = findViewById(R.id.btnAreaC)
        val btnPerimetro: Button = findViewById(R.id.btnPerimetroC)
        val btnDiametro: Button = findViewById(R.id.btnDiametro)
        txvResultado = findViewById(R.id.txvResC)

        presentador = CirculoPresenter(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val radio = txtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentador.area(radio)
            else showError("Ingresa un valor válido para el radio")
        }

        btnPerimetro.setOnClickListener {
            val radio = txtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentador.perimetro(radio)
            else showError("Ingresa un valor válido para el radio")
        }

        btnDiametro.setOnClickListener {
            val radio = txtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentador.diametro(radio)
            else showError("Ingresa un valor válido para el radio")
        }
    }

    override fun showArea(area: Float) {
        txvResultado.text = "El área del círculo es: $area"
    }

    override fun showPerimetro(perimetro: Float) {
        txvResultado.text = "El perímetro (circunferencia) es: $perimetro"
    }

    override fun showDiametro(diametro: Float) {
        txvResultado.text = "El diámetro es: $diametro"
    }

    override fun showError(msg: String) {
        txvResultado.text = msg
    }
}