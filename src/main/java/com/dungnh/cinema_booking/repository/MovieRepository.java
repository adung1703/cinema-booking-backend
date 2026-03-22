package com.dungnh.cinema_booking.repository;

import com.dungnh.cinema_booking.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    // Spring Data JPA tự động tạo hàm kiểm tra phim đã tồn tại chưa bằng tên phim
    boolean existsByTitle(String title);

    // Dùng JPQL để lấy các phim có suất chiếu chưa kết thúc (endTime > thời gian hiện tại)
    @Query("SELECT DISTINCT m FROM Movie m JOIN Showtime s ON m.id = s.movie.id WHERE s.endTime > CURRENT_TIMESTAMP")
    List<Movie> findMoviesCurrentlyShowing();
}