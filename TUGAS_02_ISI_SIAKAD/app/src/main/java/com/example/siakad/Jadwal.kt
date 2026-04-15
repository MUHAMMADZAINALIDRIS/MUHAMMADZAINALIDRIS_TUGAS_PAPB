package com.example.siakad

data class JadwalHarian(
    val hari: String,
    val listMatkul: List<Matkul>
)

data class Matkul(
    val nama: String,
    val jam: String?,
    val ruangan: String?
)
