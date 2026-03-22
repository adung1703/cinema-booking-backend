package com.dungnh.cinema_booking.controller;

import com.dungnh.cinema_booking.dto.MovieResponse;
import com.dungnh.cinema_booking.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    // API Public: Khách hàng vào trang chủ chỉ thấy phim này
    @GetMapping("/showing")
    public ResponseEntity<List<MovieResponse>> getShowingMovies() {
        return ResponseEntity.ok(movieService.getShowingMovies());
    }

    // API Private: Cần có quyền Admin mới được xem (Sẽ cấu hình Security ở bài sau)
    @GetMapping("/history")
    public ResponseEntity<List<MovieResponse>> getAllMoviesHistory() {
        return ResponseEntity.ok(movieService.getAllMoviesHistory());
    }
}