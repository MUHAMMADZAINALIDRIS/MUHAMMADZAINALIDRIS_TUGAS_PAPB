package com.example.siakad

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class JadwalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_jadwal)

        val recycler = findViewById<RecyclerView>(R.id.recyclerJadwal)

        val listJadwal = listOf(

            JadwalHarian(
                hari = "Senin",
                listMatkul = listOf(
                    Matkul("Libur", null, null)
                )
            ),

            JadwalHarian(
                hari = "Selasa",
                listMatkul = listOf(
                    Matkul("Libur", null, null)
                )
            ),

            JadwalHarian(
                hari = "Rabu",
                listMatkul = listOf(
                    Matkul("Etika Profesi Teknologi Informasi", "08:00 - 09:40", "R.102"),
                    Matkul("Sistem Pendukung Keputusan", "10:30 - 13:00", "R.103")
                )
            ),

            JadwalHarian(
                hari = "Kamis",
                listMatkul = listOf(
                    Matkul("Rekayasa Perangkat Lunak", "08:00 - 10:30", "R.103"),
                    Matkul("Pemrograman Aplikasi Perangkat Bergerak", "10:30 - 13:00", "Lab Multimedia")
                )
            ),

            JadwalHarian(
                hari = "Jumat",
                listMatkul = listOf(
                    Matkul("Sistem Forensik Digital", "08:00 - 10:30", "R.103"),
                    Matkul("Pemrograman Berorientasi Objek 1", "13:00 - 15:30", "Lab Multimedia")
                )
            ),

            JadwalHarian(
                hari = "Sabtu",
                listMatkul = listOf(
                    Matkul("Kriptografi", "08:00 - 10:30", "R.103"),
                )
            )
        )

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = JadwalAdapter(listJadwal)
    }
}