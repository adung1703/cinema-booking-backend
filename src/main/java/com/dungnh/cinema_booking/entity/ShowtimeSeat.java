package com.dungnh.cinema_booking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "showtime_seats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowtimeSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "showtime_id", nullable = false)
    private Showtime showtime;

    @Column(nullable = false)
    private String seatNumber; // Ví dụ: A1, A2, B1...

    @Column(nullable = false)
    private boolean isBooked; // true nếu đã có người đặt, false nếu còn trống

    // ĐIỂM NHẤN CV CỦA BẠN NẰM Ở ĐÂY:
    // Annotation @Version kích hoạt Optimistic Locking của JPA/Hibernate
    @Version
    private Long version;
}