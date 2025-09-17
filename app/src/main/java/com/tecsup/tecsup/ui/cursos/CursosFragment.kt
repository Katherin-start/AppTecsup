package com.tecsup.tecsup.ui.cursos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tecsup.tecsup.R

class CursosFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_cursos, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerCursos)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)

        val listaCursos = listOf(
            Curso("Android", "5to Ciclo", R.drawable.android),
            Curso("iOS", "6to Ciclo", R.drawable.ios),
            Curso("Java", "2do Ciclo", R.drawable.java),
            Curso("Android", "5to Ciclo", R.drawable.android),
            Curso("iOS", "4to Ciclo", R.drawable.ios),
            Curso("Java", "3er Ciclo", R.drawable.java)
        )

        val adapter = CursosAdapter(listaCursos)
        recyclerView.adapter = adapter

        return view
    }
}
