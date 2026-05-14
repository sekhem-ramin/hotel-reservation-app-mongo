package com.victory.hotel.app.service.impl;

import com.victory.hotel.app.dto.ReservationDto;
import com.victory.hotel.app.entity.Reservation;
import com.victory.hotel.app.repository.ReservationRepo;
import com.victory.hotel.app.service.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Transactional
@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    private final ReservationRepo reservationRepo;

    @Override
    public List<ReservationDto> getReservations() {
        return reservationRepo.findAll()
                .stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Override
    public ReservationDto findReservation(String id) {
        try {
            return convertToDto(reservationRepo.findReservationById(id));
        } catch (RuntimeException e) {
            throw new RuntimeException(String.format("Cannot find reservation with Id: %s", id));
        }
    }

    @Override
    public void createReservation(ReservationDto reservationDto) {
        try {
            Reservation reservation = new Reservation();
            BeanUtils.copyProperties(reservationDto, reservation);
            reservation.set_id(reservationDto.id());
            reservationRepo.save(reservation);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deleteReservation(String reservationId) {
        try {
           reservationRepo.deleteById(reservationId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public ReservationDto updateReservation(ReservationDto updatedReservation) {
        try {
            Reservation reservation = reservationRepo.findReservationById(updatedReservation.id());
            BeanUtils.copyProperties(updatedReservation, reservation);
            reservationRepo.save(reservation);
            return convertToDto(reservation);
        } catch (
                RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    private ReservationDto convertToDto(Reservation reservation){
        return new ReservationDto(reservation.get_id(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                reservation.getGuestName(),
                reservation.getGuestEmail(),
                reservation.getRoomNumber());
    }
}
