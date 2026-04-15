package com.example.siakad

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val menuProfil: CardView = findViewById(R.id.menuProfil)
        val menuJadwal: CardView = findViewById(R.id.menuJadwal)
        val menuPembayaran: CardView = findViewById(R.id.menuPembayaran)
        val menuNilai: CardView = findViewById(R.id.menuNilai)
        val menuUjian: CardView = findViewById(R.id.menuUjian)
        val menuLogout: CardView = findViewById(R.id.menuLogout)

        menuProfil.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        menuJadwal.setOnClickListener {
            startActivity(Intent(this, JadwalActivity::class.java))
        }

        menuPembayaran.setOnClickListener {
            startActivity(Intent(this, PembayaranActivity::class.java))
        }

        menuNilai.setOnClickListener {
            startActivity(Intent(this, NilaiActivity::class.java))
        }

        menuUjian.setOnClickListener {
            startActivity(Intent(this, UjianActivity::class.java))
        }

        menuLogout.setOnClickListener {
            finish()
        }
    }
}