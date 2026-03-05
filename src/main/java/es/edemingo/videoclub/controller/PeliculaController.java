package es.edemingo.videoclub.controller;

import es.edemingo.videoclub.model.Pelicula;
import es.edemingo.videoclub.persistence.GeneroRepository;
import es.edemingo.videoclub.persistence.PeliculaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @Autowired
    private GeneroRepository generoRepository;

    // LISTADO + BUSQUEDA
    @GetMapping
    public String listarPeliculas(@RequestParam(required = false) String titulo,@RequestParam(required = false) Integer genero, Model model){

        List<Pelicula> peliculas;

        if(titulo != null && !titulo.isEmpty() && genero != null){
            peliculas = peliculaRepository.findByTituloContainingIgnoreCaseAndGeneroIdGenero(titulo, genero);

        } else if(titulo != null && !titulo.isEmpty()){
            peliculas = peliculaRepository.findByTituloContainingIgnoreCase(titulo);

        } else if(genero != null){
            peliculas = peliculaRepository.findByGeneroIdGenero(genero);

        } else{
            peliculas = peliculaRepository.findAll();
        }

        model.addAttribute("peliculas", peliculas);
        model.addAttribute("generos", generoRepository.findAll());

        return "peliculas";
    }


    // DETALLE PELICULA
    @GetMapping("/{id}")
    public String verDetalle(@PathVariable int id, Model model){

        Pelicula pelicula = peliculaRepository.findById(id).orElse(null);

        if(pelicula == null){
            return "error-404";
        }

        model.addAttribute("pelicula", pelicula);

        return "detalle-pelicula";
    }


    // FORMULARIO NUEVA PELICULA
    @GetMapping("/nueva")
    public String nuevaPelicula(Model model){

        model.addAttribute("pelicula", new Pelicula());
        model.addAttribute("generos", generoRepository.findAll());

        return "nueva-pelicula";
    }


    // GUARDAR PELICULA
    @PostMapping("/guardar")
    public String guardarPelicula(@ModelAttribute Pelicula pelicula){

        peliculaRepository.save(pelicula);

        return "redirect:/peliculas";
    }

}