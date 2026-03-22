package com.dungnh.cinema_booking.service;

import com.dungnh.cinema_booking.dto.SeatResponse;
import com.dungnh.cinema_booking.dto.ShowtimeResponse;
import com.dungnh.cinema_booking.repository.ShowtimeRepository;
import com.dungnh.cinema_booking.repository.ShowtimeSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShowtimeService {

    private final ShowtimeRepository showtimeRepository;
    private final ShowtimeSeatRepository seatRepository;

    // Lấy các suất chiếu dựa vào ID của bộ phim
    public List<ShowtimeResponse> getShowtimesByMovie(Long movieId) {
        return showtimeRepository.findByMovieId(movieId).stream()
                .map(showtime -> ShowtimeResponse.builder()
                        .id(showtime.getId())
                        .startTime(showtime.getStartTime())
                        .endTime(showtime.getEndTime())
                        .build())
                .collect(Collectors.toList());
    }

    // Lấy danh sách trạng thái ghế của một suất chiếu cụ thể
    public List<SeatResponse> getSeatsByShowtime(Long showtimeId) {
        return seatRepository.findByShowtimeId(showtimeId).stream()
                .map(seat -> SeatResponse.builder()
                        .id(seat.getId())
                        .seatNumber(seat.getSeatNumber())
                        .isBooked(seat.isBooked())
                        .build())
                .collect(Collectors.toList());
    }
}