package com.victory.hotel.app.dto;

import java.time.LocalDate;

public record ReservationDto(String id, LocalDate checkInDate, LocalDate checkOutDate, String guestName, String guestEmail, int roomNumber) {
}
