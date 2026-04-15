package com.example.siakad

data class NilaiSemester(
    val semester: String,
    val listNilai: List<MatkulNilai>,
    val status: String // "selesai", "proses", "kosong"
)

data class MatkulNilai(
    val nama: String,
    val nilai: String
)
