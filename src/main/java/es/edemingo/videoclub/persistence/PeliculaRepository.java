package es.edemingo.videoclub.persistence;

import es.edemingo.videoclub.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {

    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);

    List<Pelicula> findByGeneroIdGenero(int idGenero);

    List<Pelicula> findByTituloContainingIgnoreCaseAndGeneroIdGenero(String titulo, int idGenero);

}