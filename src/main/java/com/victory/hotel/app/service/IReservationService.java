package com.victory.hotel.app.service;
import com.victory.hotel.app.dto.ReservationDto;
import java.util.List;

public interface IReservationService {

    List<ReservationDto> getReservations();

    ReservationDto findReservation(String id);

    ReservationDto updateReservation(ReservationDto reservation);

    void createReservation(ReservationDto reservation);

    void deleteReservation(String reservationId);
}
