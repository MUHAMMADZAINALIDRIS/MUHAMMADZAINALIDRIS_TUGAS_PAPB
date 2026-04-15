package com.example.siakad

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class UjianActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ujian)

        val listUjian = listOf(

            UjianHarian(
                "Senin",
                listOf(
                    DetailUjian("Etika Profesi Teknologi Informasi", "08:00 - 09:30", "R.102"),
                    DetailUjian("Sistem Pendukung Keputusan", "10:30 - 12:00", "R.102")
                )
            ),

            UjianHarian(
                "Selasa",
                listOf(
                    DetailUjian("Sistem Forensik Digital", "08:00 - 09:30", "R.102"),
                    DetailUjian("Rekayasa Perangkat Lunak", "10:30 - 12:00", "R.102")
                )
            ),

            UjianHarian(
                "Rabu",
                listOf(
                    DetailUjian("Pemrograman Aplikasi Perangkat Bergerak", "08:00 - 09:30", "R.102"),
                    DetailUjian("Pemrograman Berorientasi Objek 1", "10:30 - 12:00", "R.102")
                )
            ),

            UjianHarian(
                "Kamis",
                listOf(
                    DetailUjian("Kriptografi", "08:00 - 09:30", "R.102")
                )
            )
        )

        val recycler = findViewById<RecyclerView>(R.id.recyclerUjian)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = UjianAdapter(listUjian)
    }
}