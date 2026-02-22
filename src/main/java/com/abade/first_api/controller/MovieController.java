package com.abade.first_api.controller;

import com.abade.first_api.entity.Movie;
import com.abade.first_api.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    //Injeção de dependência do MovieService
    private final MovieService movieService;

    public MovieController(MovieService movieService){
        this.movieService = movieService;
    }

    @PostMapping
    @Operation(description = "Cria um novo Movie no banco")
    public List<Movie> create(@RequestBody Movie movie){ //@RequestBody says that the param is comming from the body of requisition
        return movieService.create(movie);
    }

    @GetMapping
    @Operation(description = "Lista todos os Movies no banco")
    public List<Movie> list(){
        return movieService.list();
    }

    @PutMapping
    @Operation(description = "Atualiza um Movie específico no banco")
    public List<Movie> update(@RequestBody Movie movie){
        return movieService.update(movie);
    }

    @DeleteMapping("{id}") //Diz que o id vai ser passado pela URL para a API, pois ja se sabe o que quer procurar especificamente
    @Operation(description = "Deleta um Movie específico no banco")
    public List<Movie> delete(@PathVariable("id") Long id){
        return movieService.delete(id);
    }

}
