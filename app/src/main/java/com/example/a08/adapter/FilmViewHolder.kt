package com.example.a08.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.a08.Film
import com.bumptech.glide.Glide
import com.example.a08.databinding.ItemFilmBinding


class FilmViewHolder(view: View) :RecyclerView.ViewHolder(view){

    val binding = ItemFilmBinding.bind(view)

    //Aquesta funció pot tenir qualsevol nom i es cridarà per cada item de la llista autmaticament
    fun render(filmModel:Film, onClickListener:(Film)->Unit)
    {
        binding.tvFilmName.text = filmModel.film
        binding.tvRealName.text = filmModel.director
        binding.tvRealPublisher.text = filmModel.genre

        //Fem servir la llibreria Glide per importar fotos a partir d'una URL
        Glide.with(binding.ivFilm).load(filmModel.photo).into(binding.ivFilm)
        //itemView fa referènia a tota la superficie de l'item
        itemView.setOnClickListener{onClickListener(filmModel)}
    }
}