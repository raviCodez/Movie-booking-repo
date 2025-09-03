package com.booking.demo.repository;

import com.booking.demo.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository  extends JpaRepository<Movie,Long> {

    Optional<List<Movie>> findByGenre(String genre);

    Optional<List<Movie>> findBylanguage(String language);

    Optional<Movie> findByName(String title);
}
