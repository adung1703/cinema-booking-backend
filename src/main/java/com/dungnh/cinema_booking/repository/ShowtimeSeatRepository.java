package com.dungnh.cinema_booking.repository;

import com.dungnh.cinema_booking.entity.ShowtimeSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShowtimeSeatRepository extends JpaRepository<ShowtimeSeat, Long> {

    // Lấy danh sách toàn bộ ghế của một suất chiếu (để hiển thị cho người dùng chọn)
    List<ShowtimeSeat> findByShowtimeId(Long showtimeId);

    // Tìm một ghế cụ thể trong một suất chiếu cụ thể (dùng khi người dùng bấm đặt ghế)
    Optional<ShowtimeSeat> findByShowtimeIdAndSeatNumber(Long showtimeId, String seatNumber);
}
