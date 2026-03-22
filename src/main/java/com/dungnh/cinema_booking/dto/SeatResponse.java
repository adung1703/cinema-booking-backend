package com.dungnh.cinema_booking.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SeatResponse {
    private Long id;
    private String seatNumber;
    private boolean isBooked; // Frontend sẽ dùng cờ này để tô màu ghế (đỏ: đã đặt, xanh: còn trống)
}