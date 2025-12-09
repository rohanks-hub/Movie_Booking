package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public Page<Movie> listMovies(int page, int size) {
        return movieRepository.findAll(PageRequest.of(page, size));
    }

    public Optional<Movie> findMovieById(Long id) {
        return movieRepository.findById(id);
    }

    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Transactional
    public Booking bookSeats(Long movieId, String userEmail, int noOfSeats) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found"));

        // Logic: Calculate available seats
        int availableSeats = movie.getTotalSeats() - movie.getBookedSeats();

        if (noOfSeats > availableSeats) {
            throw new IllegalStateException("House Full! Only " + availableSeats + " seats left.");
        }

        // Update Movie
        movie.setBookedSeats(movie.getBookedSeats() + noOfSeats);
        movieRepository.save(movie);

        // Save Booking
        Booking booking = new Booking();
        booking.setMovie(movie);
        booking.setUserEmail(userEmail);
        booking.setNoOfSeats(noOfSeats);

        return bookingRepository.save(booking);
    }
}