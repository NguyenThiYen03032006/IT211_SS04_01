package com.it211_ss04_01;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        // LƯU Ý: Phải có các hàm Getter để thư viện Jackson có thể chuyển đổi thành JSON
        public String getMovieId() { return movieId; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public double getRating() { return rating; }
    }

    @GetMapping("/movies") // 2. Endpoint chuẩn tắc lúc này là: /api/v1/movies
    public List<Movie> getMovies() { // 3. Đổi kiểu trả về từ String thành List<Movie>
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));

        return movies; // 4. Trả về trực tiếp danh sách để tự động chuyển sang JSON
    }
}
