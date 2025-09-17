package com.tecsup.tecsup.ui.noticias

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tecsup.tecsup.R

class NoticiasFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_noticias, container, false)


        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerNoticias)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())


        val listaNoticias = listOf(
            Noticia(
                titulo = "Bienvenidos a TECSUP",
                descripcion = "Conoce todas las novedades de nuestra institución.",
                imagen = R.drawable.tecsup
            ),
            Noticia(
                titulo = "Cursos Virtuales",
                descripcion = "Revisa los cursos disponibles para este semestre.",
                imagen = R.drawable.tecsup
            ),
            Noticia(
                titulo = "Eventos 2025",
                descripcion = "Participa en las ferias y charlas programadas.",
                imagen = R.drawable.tecsup
            )
        )

        recyclerView.adapter = NoticiasAdapter(listaNoticias)

        return view
    }
}
