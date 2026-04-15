package com.example.siakad

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.graphics.Color
import android.widget.LinearLayout

class JadwalAdapter(private val list: List<JadwalHarian>) :
    RecyclerView.Adapter<JadwalAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val hari: TextView = view.findViewById(R.id.txtHari)
        val container: LinearLayout = view.findViewById(R.id.containerMatkul)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_jadwal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]
        holder.hari.text = data.hari

        holder.container.removeAllViews()

        for (matkul in data.listMatkul) {

            val text = TextView(holder.itemView.context)

            if (matkul.nama == "Libur") {
                text.text = "Libur"
                text.setTextColor(Color.RED)
            } else {
                text.text = "${matkul.nama}\n⏰ ${matkul.jam}\n📍 ${matkul.ruangan}"
                text.setTextColor(Color.DKGRAY)
            }

            text.setPadding(0, 8, 0, 8)

            holder.container.addView(text)
        }
    }

    override fun getItemCount(): Int = list.size
}