package com.example.pilpil

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class MenuAdapter(
    private val listKontak: ArrayList<ItemMenu>
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNamaKontak: TextView = itemView.findViewById(R.id.tvNamaKontak)
        val tvNomorKontak: TextView = itemView.findViewById(R.id.tvNomorKontak)
        val tvMore: TextView = itemView.findViewById(R.id.tvMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = listKontak[position]
        holder.tvNamaKontak.text = item.nama
        holder.tvNomorKontak.text = item.nomor

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailMenuActivity::class.java)
            intent.putExtra("nama", item.nama)
            intent.putExtra("nomor", item.nomor)
            intent.putExtra("alamat", item.alamat)
            holder.itemView.context.startActivity(intent)
        }

        holder.tvMore.setOnClickListener { view ->
            val popupMenu = PopupMenu(holder.itemView.context, view)
            popupMenu.menuInflater.inflate(R.menu.item_contact_menu, popupMenu.menu)

            popupMenu.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.menuEdit -> {
                        val editText = EditText(holder.itemView.context)
                        editText.setText(item.nama)

                        AlertDialog.Builder(holder.itemView.context)
                            .setTitle("Edit Nama Kontak")
                            .setView(editText)
                            .setPositiveButton("Simpan") { _, _ ->
                                item.nama = editText.text.toString()
                                notifyItemChanged(holder.adapterPosition)
                                Toast.makeText(
                                    holder.itemView.context,
                                    "Nama kontak berhasil diubah",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .setNegativeButton("Batal", null)
                            .show()
                        true
                    }

                    R.id.menuShare -> {
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(
                                Intent.EXTRA_TEXT,
                                "Kontak: ${item.nama}\nNomor: ${item.nomor}\nAlamat: ${item.alamat}"
                            )
                        }
                        holder.itemView.context.startActivity(
                            Intent.createChooser(shareIntent, "Bagikan kontak melalui")
                        )
                        true
                    }

                    R.id.menuDelete -> {
                        val currentPosition = holder.adapterPosition
                        if (currentPosition != RecyclerView.NO_POSITION) {
                            listKontak.removeAt(currentPosition)
                            notifyItemRemoved(currentPosition)
                            Toast.makeText(
                                holder.itemView.context,
                                "Kontak dihapus",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        true
                    }

                    else -> false
                }
            }

            popupMenu.show()
        }
    }

    override fun getItemCount(): Int = listKontak.size
}