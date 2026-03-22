package com.dungnh.cinema_booking.service;

import com.dungnh.cinema_booking.dto.BookSeatRequest;
import com.dungnh.cinema_booking.entity.ShowtimeSeat;
import com.dungnh.cinema_booking.repository.ShowtimeSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final ShowtimeSeatRepository seatRepository;

    @Transactional
    public String bookSeat(BookSeatRequest request) {

        // Bước 1: Tìm ghế trong database
        ShowtimeSeat seat = seatRepository.findByShowtimeIdAndSeatNumber(
                request.getShowtimeId(), request.getSeatNumber()
        ).orElseThrow(() -> new RuntimeException("Seat not found for the given showtime!"));

        // Bước 2: Kiểm tra trạng thái ghế
        if (seat.isBooked()) {
            throw new RuntimeException("This seat is already booked. Please choose another seat!");
        }

        // Bước 3: Đánh dấu ghế đã được đặt
        seat.setBooked(true);

        // Bước 4: Lưu xuống Database và xử lý tranh chấp (Concurrency)
        try {
            seatRepository.save(seat);
            return "Success! You have successfully booked seat " + request.getSeatNumber() + ".";
        } catch (ObjectOptimisticLockingFailureException e) {
            // Xử lý Optimistic Locking
            throw new RuntimeException("Conflict: The seat was just booked by another user. Please try again with a different seat.");
        }
    }
}