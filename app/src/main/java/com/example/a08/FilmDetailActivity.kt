package com.example.a08

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.a08.databinding.ActivityFilmDetailBinding

class FilmDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFilmDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFilmDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val filmTitle = intent.getStringExtra("FILM_TITLE")
        val filmDirector = intent.getStringExtra("FILM_DIRECTOR")
        val filmGenre = intent.getStringExtra("FILM_GENRE")
        val filmPhoto = intent.getStringExtra("FILM_PHOTO")

        binding.tvFilmDetailTitle.text = filmTitle
        binding.tvFilmDetailDirector.text = "Director: $filmDirector"
        binding.tvFilmDetailGenre.text = "Género: $filmGenre"

        Glide.with(this)
            .load(filmPhoto)
            .into(binding.ivFilmDetail)
    }
}