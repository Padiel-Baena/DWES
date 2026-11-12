package org.example.plantillabasica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.example.plantillabasica.modelo.Pelicula;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;

@Controller
public class PeliculaController {
    private static ArrayList<Pelicula> ListadoPelis = new ArrayList<>();

    @GetMapping("/inicializar")
    public String Inicializar() {
        ListadoPelis.clear();

            Pelicula pelicula1 = new Pelicula(
                    "Inception",
                    "Ciencia Ficción",
                    8.8,
                    "https://www.imdb.com/title/tt1375666/",
                    "https://image.tmdb.org/t/p/w500/9gk7adHYeDvHkCSEqAvQNLV5Uge.jpg",
                    "2010-07-16"
            );

            Pelicula pelicula2 = new Pelicula(
                    "El Señor de los Anillos: La Comunidad del Anillo",
                    "Fantasía / Aventura",
                    8.9,
                    "https://www.imdb.com/title/tt0120737/",
                    "https://image.tmdb.org/t/p/w500/6oom5WQFT2yKi8PvyfEP0fWbMmo.jpg",
                    "2001-12-19"
            );

        Pelicula pelicula3 = new Pelicula(
                "Matrix",
                "Ciencia Ficción / Acción",
                8.7,
                "https://www.imdb.com/title/tt0133093/",
                "https://image.tmdb.org/t/p/w500/f89U3ADr1oiB1s9GkdPOEpXUk5H.jpg",
                "1999-03-31"
        );

            ListadoPelis.add(pelicula1);
            ListadoPelis.add(pelicula2);
            ListadoPelis.add(pelicula3);

        return "redirect:/peliculas";
        }


    @GetMapping("/peliculas")
    public String ListarPelis(Model model){
    model.addAttribute("Peliculas", ListadoPelis);
        return "Peliculas";
    }

    @GetMapping("/pelicula/{posicion}")
    public String PeliEspecifica(@PathVariable int posicion, Model model){
       Pelicula encontrada =  ListadoPelis.get(posicion);
        int anio = Integer.parseInt(encontrada.getFechaEstreno().substring(0, 4));
        boolean esClasico = anio < 2000;

        model.addAttribute("esClasico", esClasico);
        model.addAttribute("miPelicula", encontrada);
        return "PeliEspecifica";
    }

    @GetMapping("/")
    public String home(){
        return "Home";
    }
}
