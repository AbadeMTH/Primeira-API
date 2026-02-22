package com.abade.first_api.service;

import com.abade.first_api.entity.Movie;
import com.abade.first_api.repository.MovieRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service //Define que a classe é um Service
public class MovieService {
    //Injeção de dependência do MovieRepository
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    //Métodos

    /**
     * End-point create, cria um Movie
     * @param movie - Movie que será criado
     * @return Lista de Movies
     */
    public List<Movie> create(Movie movie){
        movieRepository.save(movie);
        return list();
    }

    /**
     * End-point list, lista todos Movies
     * @return Lista de Movies, organizada de forma ascendente pelo nome
     */
    public List<Movie> list(){
        return movieRepository.findAll(
                Sort.by("name").ascending()
        );
    }

    /**
     * End-point update, atualiza um Movie
     * @param movie - Movie que será atualizado
     * @return Lista de Movies
     */
    public List<Movie> update(Movie movie){
        movieRepository.save(movie);
        return list();
    }

    /**
     * End-point delete, deleta um Movie pelo ID
     * @param id - Id especifico de um Movie, usado na deleção
     * @return Lista de Movies
     */
    public List<Movie> delete(Long id){
        movieRepository.deleteById(id);
        return list();
    }
}
