package com.victory.hotel.app.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Getter
@Setter
@Document("reservation")
public class Reservation {
    @Id
    private String _id;
    private @DateTimeFormat(pattern = "yyyy.MM.dd") LocalDate checkInDate;
    private @DateTimeFormat(pattern = "yyyy.MM.dd") LocalDate checkOutDate;
    private String guestName;
    @Indexed(unique = true)
    private String guestEmail;
    private Integer roomNumber;
}
