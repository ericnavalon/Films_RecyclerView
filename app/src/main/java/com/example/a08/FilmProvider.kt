package com.example.a08

//Classe que ens servirà per definir tots els objectes Film i que ens retornarà el llistat dins la variable filmList
class FilmProvider {
    companion object{
        val filmList = listOf<Film>(
            Film("Enavalon", "Campalans", "Èric Navalón Gelada", "https://agora.xtec.cat/iesrafaelcampalans/wp-content/uploads/usu1643/2017/09/logo_ribet_trans.png"),
            Film("Cinema Paradiso", "Drama / Romance", "Giuseppe Tornatore", "https://a.ltrbxd.com/resized/alternative-poster/4/5/4/9/3/p/aabXqJIleiFoS3VTrnmzQjXzM72-0-2000-0-3000-crop.jpg?v=9da801342c"),
            Film("One Flew Over the Cuckoo's Nest", "Drama", "Milos Forman", "https://a.ltrbxd.com/resized/sm/upload/lf/ry/hy/2e/RHteRHXqym9f0gI4cmChbFOxD-0-2000-0-3000-crop.jpg?v=1e6a37509a"),
            Film("Requiem for a Dream", "Drama", "Darren Aronofsky", "https://a.ltrbxd.com/resized/alternative-poster/5/1/4/8/3/p/nOd6vjEmzCT0k4VYqsA2hwyi87C-0-2000-0-3000-crop.jpg?v=be481767fa"),
            Film("2001: A Space Odyssey", "Adventure / Sci-Fi", "Stanley Kubrick", "https://a.ltrbxd.com/resized/alternative-poster/5/1/9/8/7/p/zmmYdPa8Lxx999Af9vnVP4XQ1V6-0-2000-0-3000-crop.jpg?v=d94b61ce7e"))
    }
}