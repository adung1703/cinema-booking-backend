package com.dungnh.cinema_booking.controller;

import com.dungnh.cinema_booking.dto.BookSeatRequest;
import com.dungnh.cinema_booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    // Tiêm (Inject) Service vào Controller
    private final BookingService bookingService;

    // Định nghĩa đây là phương thức POST để tạo mới một giao dịch đặt vé
    @PostMapping
    public ResponseEntity<String> bookSeat(@RequestBody BookSeatRequest request) {
        try {
            // Gọi tầng Service để xử lý logic
            String resultMessage = bookingService.bookSeat(request);

            // Nếu thành công, trả về HTTP Status 200 (OK) cùng với tin nhắn
            return ResponseEntity.ok(resultMessage);
        } catch (RuntimeException e) {
            // Nếu có lỗi (ghế đã đặt, không tìm thấy ghế...), trả về HTTP Status 400 (Bad Request) cùng thông báo lỗi
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}