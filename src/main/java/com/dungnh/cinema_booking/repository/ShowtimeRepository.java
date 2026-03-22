package com.dungnh.cinema_booking.repository;

import com.dungnh.cinema_booking.entity.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {

    // Tìm suất chiếu theo ID phim
    List<Showtime> findByMovieId(Long movieId);

    // MỚI: Tìm suất chiếu theo ID phim và phải lớn hơn một mốc thời gian (hiện tại)
    List<Showtime> findByMovieIdAndEndTimeAfter(Long movieId, LocalDateTime time);
}