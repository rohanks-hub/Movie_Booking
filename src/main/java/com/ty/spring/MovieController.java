package com.ty.spring;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@Validated
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    
    // 1. Show Login Page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    
    // 2. Main Movie List (With Role Detection Fix)
    @GetMapping({"/movies", "/"})
    public String listMovies(@RequestParam(defaultValue = "0") int page, Model model) {
        // Fetch Movies
        Page<Movie> movies = movieService.listMovies(page, 5);
        model.addAttribute("movies", movies);

        // --- SECURITY ROLE CHECK ---
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String role = "normal"; // Default

        if (auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            role = "admin";
        }
        
        // Pass role to HTML so it knows to show "Add Movie" or "Book"
        model.addAttribute("role", role);
        // ---------------------------

        return "movie-list";
    }

    // 3. Show Booking Form
    @GetMapping("/book/{movieId}")
    public String bookingForm(@PathVariable Long movieId, Model model) {
        Movie movie = movieService.findMovieById(movieId)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        
        Booking booking = new Booking();
        booking.setMovie(movie);
        
        model.addAttribute("movie", movie);
        model.addAttribute("booking", booking);
        return "booking-form";
    }

    // 4. Submit Booking
    @PostMapping("/book")
    public String submitBooking(@RequestParam Long movieId,
                                @RequestParam String userEmail,
                                @RequestParam int noOfSeats,
                                Model model) {
        try {
            Booking booking = movieService.bookSeats(movieId, userEmail, noOfSeats);
            model.addAttribute("message", "Booking successful! Ticket ID: " + booking.getId());
            model.addAttribute("movie", booking.getMovie());
            return "booking-success";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            // Reload movie for the error page
            Movie movie = movieService.findMovieById(movieId).orElse(null);
            model.addAttribute("movie", movie);
            return "booking-fail";
        }
    }

    // 5. Admin: Show Add Movie Page
    @GetMapping("/admin/movie/new")
    public String newMovieForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }

    // 6. Admin: Save New Movie
    @PostMapping("/admin/movie")
    public String saveMovie(@ModelAttribute Movie movie) {
        movie.setBookedSeats(0); // Initialize new movie
        movieService.saveMovie(movie);
        return "redirect:/movies";
    }
}