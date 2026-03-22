package com.dungnh.cinema_booking.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ShowtimeResponse {
    private Long id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}