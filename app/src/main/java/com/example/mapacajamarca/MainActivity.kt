package com.example.mapacajamarca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnMapa =
            findViewById<Button>(R.id.btnMapa)

        val btnUbicacion =
            findViewById<Button>(R.id.btnUbicacion)

        btnMapa.setOnClickListener {

            val intent =
                Intent(this, MapActivity::class.java)

            intent.putExtra(
                "mi_ubicacion",
                false
            )

            startActivity(intent)
        }

        btnUbicacion.setOnClickListener {

            val intent =
                Intent(this, MapActivity::class.java)

            intent.putExtra(
                "mi_ubicacion",
                true
            )

            startActivity(intent)
        }
    }
}