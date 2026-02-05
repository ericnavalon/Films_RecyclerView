package com.example.a08

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.FilmAdapter
import com.example.a08.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initRecyclerView()
    }
    //Mètode encaregat de inflar el recyclerview amb els elements de la llista i el layout de item específic
    fun initRecyclerView()
    {
        binding.recyclerFilm.layoutManager=LinearLayoutManager(this)
        binding.recyclerFilm.adapter= FilmAdapter(
            FilmProvider.filmList,
            { film -> onItemSelected(film) })

    }
    //Creem la funció lambda que ens servirà per assignar a cada item del recyclerView una funció específica.
    fun onItemSelected(film: Film)
    {
        val intent = Intent(this, FilmDetailActivity::class.java)
        intent.putExtra("FILM_TITLE", film.film)
        intent.putExtra("FILM_DIRECTOR", film.director)
        intent.putExtra("FILM_GENRE", film.genre)
        intent.putExtra("FILM_PHOTO", film.photo)
        startActivity(intent)
    }
}