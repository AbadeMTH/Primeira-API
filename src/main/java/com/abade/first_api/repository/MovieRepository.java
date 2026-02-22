package com.abade.first_api.repository;

import com.abade.first_api.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

//Interface que extend o Jpa, passando a entidade e o tipo do ID como generics
public interface MovieRepository extends JpaRepository<Movie, Long> {
}
