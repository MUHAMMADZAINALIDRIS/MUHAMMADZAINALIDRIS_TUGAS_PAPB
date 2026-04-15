package com.example.siakad

import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.LinearLayout
//import android.graphics.Color

class NilaiAdapter(private val list: List<NilaiSemester>) :
    RecyclerView.Adapter<NilaiAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val semester: TextView = view.findViewById(R.id.txtSemester)
        val container: LinearLayout = view.findViewById(R.id.containerNilai)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_nilai, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]
        holder.semester.text = data.semester

        holder.container.removeAllViews()

        if (data.listNilai.isEmpty()) {
            val text = TextView(holder.itemView.context)

            when (data.status) {
                "proses" -> text.text = "Sedang berjalan..."
                "kosong" -> text.text = "Belum ada nilai"
                else -> text.text = "-"
            }

            text.setPadding(0, 8, 0, 8)
            holder.container.addView(text)

        } else {
            for (item in data.listNilai) {
                val text = TextView(holder.itemView.context)
                text.text = "${item.nama} : ${item.nilai}"
                text.setPadding(0, 8, 0, 8)
                holder.container.addView(text)
            }
        }
    }

    override fun getItemCount(): Int = list.size
}