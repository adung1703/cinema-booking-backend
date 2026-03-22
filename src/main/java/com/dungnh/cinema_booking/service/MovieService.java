package com.dungnh.cinema_booking.service;

import com.dungnh.cinema_booking.dto.MovieResponse;
import com.dungnh.cinema_booking.dto.ShowtimeResponse;
import com.dungnh.cinema_booking.repository.MovieRepository;
import com.dungnh.cinema_booking.repository.ShowtimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository; // Inject thêm repository này

    // API Public: Lấy phim ĐANG chiếu KÈM THEO suất chiếu trong tương lai
    public List<MovieResponse> getShowingMovies() {
        LocalDateTime now = LocalDateTime.now();

        return movieRepository.findMoviesCurrentlyShowing().stream()
                .map(movie -> {
                    // 1. Lấy danh sách suất chiếu của phim này (chỉ lấy suất chưa kết thúc)
                    List<ShowtimeResponse> activeShowtimes = showtimeRepository
                            .findByMovieIdAndEndTimeAfter(movie.getId(), now).stream()
                            .map(st -> ShowtimeResponse.builder()
                                    .id(st.getId())
                                    .startTime(st.getStartTime())
                                    .endTime(st.getEndTime())
                                    .build())
                            .collect(Collectors.toList());

                    // 2. Đóng gói cả thông tin Phim và Suất chiếu vào DTO trả về
                    return MovieResponse.builder()
                            .id(movie.getId())
                            .title(movie.getTitle())
                            .description(movie.getDescription())
                            .durationInMinutes(movie.getDurationInMinutes())
                            .showtimes(activeShowtimes) // Nhét danh sách suất chiếu vào đây
                            .build();
                })
                .collect(Collectors.toList());
    }

    // API Private: Lấy lịch sử phim (Tạm thời không hiển thị suất chiếu để query nhẹ hơn)
    public List<MovieResponse> getAllMoviesHistory() {
        return movieRepository.findAll().stream()
                .map(movie -> MovieResponse.builder()
                        .id(movie.getId())
                        .title(movie.getTitle())
                        .description(movie.getDescription())
                        .durationInMinutes(movie.getDurationInMinutes())
                        // API lịch sử không cần list suất chiếu, có thể để null hoặc empty list
                        .showtimes(List.of())
                        .build())
                .collect(Collectors.toList());
    }
}