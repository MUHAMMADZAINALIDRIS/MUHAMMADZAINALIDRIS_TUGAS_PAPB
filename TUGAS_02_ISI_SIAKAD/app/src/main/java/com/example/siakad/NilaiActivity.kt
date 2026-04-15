package com.example.siakad

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class NilaiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_nilai)

        val listNilai = listOf(

            NilaiSemester(
                "Semester 1",
                listOf(
                    MatkulNilai("IT ENGLISH I", "A"),
                    MatkulNilai("PAKET APLIKASI KOMPUTER", "A"),
                    MatkulNilai("PANCASILA", "B"),
                    MatkulNilai("PENDIDIKAN AGAMA", "A"),
                    MatkulNilai("PENGANTAR TEKNIK INFORMASI", "A"),
                    MatkulNilai("FISIKA DASAR", "A"),
                    MatkulNilai("ALGORITMA PEMROGRAMAN 1", "B"),
                    MatkulNilai("LOGIKA INFORMATIKA", "B")
                ),
                "selesai"
            ),

            NilaiSemester(
                "Semester 2",
                listOf(
                    MatkulNilai("IT ENGLISH II", "A"),
                    MatkulNilai("INTERPERSONAL SKILL", "A"),
                    MatkulNilai("KALKULUS", "B"),
                    MatkulNilai("MATEMATIKA DISKRIT", "A"),
                    MatkulNilai("SISTEM BASIS DATA", "A"),
                    MatkulNilai("PENGENALAN HW-SW", "B"),
                    MatkulNilai("ALGORITMA PEMROGRAMAN II", "B"),
                    MatkulNilai("SISTEM DIGITAL", "A")
                ),
                "selesai"
            ),

            NilaiSemester(
                "Semester 3",
                listOf(
                    MatkulNilai("STRUKTUR DATA", "A"),
                    MatkulNilai("ANIMASI GRAFIS", "B"),
                    MatkulNilai("WEB DESAIN", "A"),
                    MatkulNilai("ALJABAR LINEAR & MATRIKS", "A"),
                    MatkulNilai("STATISTIK", "A"),
                    MatkulNilai("DATABASE ADMINISTRATOR", "B"),
                    MatkulNilai("ARSITEKTUR & ORGANISASI KOMPUTER", "A")
                ),
                "selesai"
            ),

            NilaiSemester(
                "Semester 4",
                listOf(
                    MatkulNilai("SISTEM OPERASI", "A"),
                    MatkulNilai("METODE NUMERIK", "A"),
                    MatkulNilai("JARINGAN KOOMPUTER", "A"),
                    MatkulNilai("PEMROGRAMAN WEB", "A"),
                    MatkulNilai("KECERDASAN BUATAN", "A"),
                    MatkulNilai("MICROCONTROLLER", "C"),
                    MatkulNilai("ANALISA DAN PERANCANGAN INFORMASI", "C")
                ),
                "selesai"
            ),

            NilaiSemester(
                "Semester 5",
                listOf(
                    MatkulNilai("MANAJEMEN SAINS", "A"),
                    MatkulNilai("PEMROGRAMAN VISUAL I", "A"),
                    MatkulNilai("PEMODELAN BERORIENTASI OBJEK", "A"),
                    MatkulNilai("JARINGAN NIRCABLE", "A"),
                    MatkulNilai("KEAMANAN INFORMASI DAN JARINGAN", "A"),
                    MatkulNilai("ROBOTIK", "B"),
                    MatkulNilai("DATA WAREHOUSE & DATA MINING", "B")
                ),
                "selesai"
            ),

            NilaiSemester(
                "Semester 6",
                listOf(),
                "proses"
            ),

            NilaiSemester(
                "Semester 7",
                listOf(),
                "kosong"
            ),

            NilaiSemester(
                "Semester 8",
                listOf(),
                "kosong"
            )
        )

        val recycler = findViewById<RecyclerView>(R.id.recyclerNilai)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = NilaiAdapter(listNilai)
    }
}