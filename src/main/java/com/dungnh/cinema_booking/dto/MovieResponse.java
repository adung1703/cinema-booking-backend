package com.dungnh.cinema_booking.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MovieResponse {
    private Long id;
    private String title;
    private String description;
    private Integer durationInMinutes;

    // Bổ sung thêm danh sách các suất chiếu lồng bên trong
    private List<ShowtimeResponse> showtimes;
}