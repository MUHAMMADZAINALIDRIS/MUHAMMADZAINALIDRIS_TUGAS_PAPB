package com.example.siakad

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.widget.LinearLayout
//import android.graphics.Color

class UjianAdapter(private val list: List<UjianHarian>) :
    RecyclerView.Adapter<UjianAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val hari: TextView = view.findViewById(R.id.txtHari)
        val container: LinearLayout = view.findViewById(R.id.containerUjian)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ujian, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]
        holder.hari.text = data.hari

        holder.container.removeAllViews()

        for (item in data.listUjian) {
            val text = TextView(holder.itemView.context)
            text.text = "${item.matkul}\n⏰ ${item.jam}\n📍 ${item.ruangan}"
            text.setPadding(0, 8, 0, 8)
            holder.container.addView(text)
        }
    }

    override fun getItemCount(): Int = list.size
}