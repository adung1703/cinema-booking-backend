package com.dungnh.cinema_booking.controller;

import com.dungnh.cinema_booking.dto.SeatResponse;
import com.dungnh.cinema_booking.dto.ShowtimeResponse;
import com.dungnh.cinema_booking.service.ShowtimeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/showtimes")
@RequiredArgsConstructor
public class ShowtimeController {

    private final ShowtimeService showtimeService;

    // URL ví dụ: GET /api/showtimes/movie/1
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowtimeResponse>> getShowtimesByMovie(@PathVariable Long movieId) {
        return ResponseEntity.ok(showtimeService.getShowtimesByMovie(movieId));
    }

    // URL ví dụ: GET /api/showtimes/1/seats
    @GetMapping("/{showtimeId}/seats")
    public ResponseEntity<List<SeatResponse>> getSeatsByShowtime(@PathVariable Long showtimeId) {
        return ResponseEntity.ok(showtimeService.getSeatsByShowtime(showtimeId));
    }
}