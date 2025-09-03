package com.booking.demo.service;

import com.booking.demo.dto.MovieDTO;
import com.booking.demo.entity.Movie;
import com.booking.demo.repository.MovieRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class MovieService {

    private MovieRepository movieRepository;
    public Movie addMovie(MovieDTO movieDTO) {
        Movie movie =new Movie();
        movie.setName(movieDTO.getName());
        movie.setDescrption(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setLanguage(movieDTO.getLanguage());
        movie.setDuration(movieDTO.getDuration());

        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovie() {
        return movieRepository.findAll();
    }

    public List<Movie> getMoviesByGenre(String genre) {
        Optional<List<Movie>> listOfMovieBox=movieRepository.findByGenre(genre);

        if(listOfMovieBox.isPresent()){
            return listOfMovieBox.get();
        }
        else throw new RuntimeException("no movies found for genre:" + genre);
    }

    public List<Movie> getMoviesByLang(String language) {
        Optional<List<Movie>> listOfMovieBox=movieRepository.findBylanguage(language);

        if(listOfMovieBox.isPresent()){
            return listOfMovieBox.get();
        }
        else throw new RuntimeException("no movies found for language:" + language);
    }

    public List<Movie> getMoviesByTitle(String title) {
        Optional<Movie> movieBox=movieRepository.findByName(title);

        return Collections.singletonList(movieBox.
                orElseThrow(() -> new RuntimeException("No movie found for title: " + title)));
    }

    public Movie updateMovie(Long id, MovieDTO movieDTO) {
        Movie movie=movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Movie found for the id" +id));

        movie.setName(movieDTO.getName());
        movie.setDescrption(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setLanguage(movieDTO.getLanguage());
        movie.setDuration(movieDTO.getDuration());

        return movieRepository.save(movie);

    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}
