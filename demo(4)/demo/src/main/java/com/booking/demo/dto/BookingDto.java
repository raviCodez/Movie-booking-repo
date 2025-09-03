package com.booking.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class BookingDto {
    private Integer numberOfSeats;
    private LocalDateTime bookingTime;
    private Double price;
    private List<String> seatNumbers;
    private Long userId;
    private Long showId;
}
