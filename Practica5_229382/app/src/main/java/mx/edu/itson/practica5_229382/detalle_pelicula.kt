package mx.edu.itson.practica5_229382

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button

class detalle_pelicula : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)

        val iv_pelicula_image: ImageView =findViewById(R.id.iv_pelicula_imagen)
        val  tv_nombre_pelicula: TextView =findViewById(R.id.tv_nombre_pelicula)
        val tv_pelicula_desc: TextView =findViewById(R.id.tv_pelicula_desc)

        val bundle=intent.extras
        if (bundle!=null){
            iv_pelicula_image.setImageResource(bundle.getInt("header"))
            tv_nombre_pelicula.setText(bundle.getString("titulo"))
            tv_pelicula_desc.setText(bundle.getString("sinopsis"))
        }

        // Agregamos los Aciengos
        val seatLeft: TextView = findViewById(R.id.seatLeft)
        seatLeft.text = "20 seats available"

        val buyTickets: Button = findViewById(R.id.buyTickets)
        buyTickets.setOnClickListener {
            val intent = Intent(this, SeatSelection::class.java)

            if (bundle != null) {
                intent.putExtra("name", bundle.getString("titulo"))
            }

            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}