package com.example.siakad

data class UjianHarian(
    val hari: String,
    val listUjian: List<DetailUjian>
)

data class DetailUjian(
    val matkul: String,
    val jam: String,
    val ruangan: String
)
