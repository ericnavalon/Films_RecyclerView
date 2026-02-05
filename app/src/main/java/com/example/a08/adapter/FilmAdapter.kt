package com.example

import com.example.a08.adapter.FilmViewHolder

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a08.Film
import  com.example.a08.R

//Adjuntem una lambda expressió per poder adjuntar la funció per cada item
class FilmAdapter(private val filmList:List<Film>, private val onClickListener:(Film)->Unit):RecyclerView.Adapter<FilmViewHolder>() {
    //Retornarà un ViewHolder per cada item de la llista filmList
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        //Li assignem el layout definit específicament per cada element
        return FilmViewHolder(layoutInflater.inflate(R.layout.item_film,parent,false))
    }

    //Per cada item el que farà és cridar el mètode render
    override fun onBindViewHolder(holder: FilmViewHolder, position: Int) {
        val item = filmList[position]

        //Cridem el mètode definit al ViewHolder
        holder.render(item,onClickListener)
    }

    override fun getItemCount(): Int = filmList.size

}