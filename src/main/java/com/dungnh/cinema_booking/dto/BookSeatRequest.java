package com.dungnh.cinema_booking.dto;

import lombok.Data;

@Data
public class BookSeatRequest {
    // ID của suất chiếu mà người dùng chọn
    private Long showtimeId;

    // Tên ghế người dùng muốn đặt (Ví dụ: "A1")
    private String seatNumber;
}