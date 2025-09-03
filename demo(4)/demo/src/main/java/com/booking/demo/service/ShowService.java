package com.booking.demo.service;

import com.booking.demo.dto.ShowDto;
import com.booking.demo.entity.Movie;
import com.booking.demo.entity.Show;
import com.booking.demo.entity.Theater;
import com.booking.demo.repository.MovieRepository;
import com.booking.demo.repository.ShowRepository;
import com.booking.demo.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    // Create Show
    public Show createShow(ShowDto showDto) {
        Movie movie = movieRepository.findById(showDto.getMovieId())
                .orElseThrow(() -> new RuntimeException("No movie found for id: " + showDto.getMovieId()));

        Theater theater = theaterRepository.findById(showDto.getTheaterId())
                .orElseThrow(() -> new RuntimeException("No theater found for id: " + showDto.getTheaterId()));

        Show show = new Show();
        show.setShowTime(showDto.getShowTime());
        show.setPrice(showDto.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepository.save(show);
    }

    // Get all shows
    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    // Get shows by movie
    public List<Show> getShowsByMovie(Long movieId) {
        return showRepository.findByMovieId(movieId)
                .orElseThrow(() -> new RuntimeException("No shows available for movie id: " + movieId));
    }

    // Get shows by theater
    public List<Show> getShowsByTheater(Long theaterId) {
        return showRepository.findByTheaterId(theaterId)
                .orElseThrow(() -> new RuntimeException("No shows available for theater id: " + theaterId));
    }

    // Update show
    public Show updateShow(Long id, ShowDto showDto) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No show found for id: " + id));

        Movie movie = movieRepository.findById(showDto.getMovieId())
                .orElseThrow(() -> new RuntimeException("No movie found for id: " + showDto.getMovieId()));

        Theater theater = theaterRepository.findById(showDto.getTheaterId())
                .orElseThrow(() -> new RuntimeException("No theater found for id: " + showDto.getTheaterId()));

        show.setShowTime(showDto.getShowTime());
        show.setPrice(showDto.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepository.save(show);
    }

    // Delete show
    public void deleteShow(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No show found for id: " + id));

        if (show.getBookings() != null && !show.getBookings().isEmpty()) {
            throw new RuntimeException("Can't delete show with existing bookings");
        }

        showRepository.deleteById(id);
    }
}
