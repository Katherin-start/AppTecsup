package com.tecsup.tecsup.ui.cursos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tecsup.tecsup.R

class CursosAdapter(private val listaCursos: List<Curso>) :
    RecyclerView.Adapter<CursosAdapter.CursoViewHolder>() {

    class CursoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.imgCurso)
        val nombre: TextView = itemView.findViewById(R.id.txtNombreCurso)
        val ciclo: TextView = itemView.findViewById(R.id.txtCicloCurso)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CursoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_curso, parent, false)
        return CursoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CursoViewHolder, position: Int) {
        val curso = listaCursos[position]
        holder.imagen.setImageResource(curso.imagen)
        holder.nombre.text = curso.nombre
        holder.ciclo.text = curso.ciclo
    }

    override fun getItemCount(): Int = listaCursos.size
}
