package es.edemingo.videoclub.service;

import es.edemingo.videoclub.model.Genero;
import es.edemingo.videoclub.persistence.IGeneroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GeneroService {

    private final IGeneroRepository generoRepository;

    public GeneroService(IGeneroRepository generoRepository){
        this.generoRepository = generoRepository;
    }

    public List<Genero> getAllGeneros(){

        List<Genero> generos = this.generoRepository.findAll();
        return generos;
    }


}
