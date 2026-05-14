package com.victory.hotel.app.controller;

import com.victory.hotel.app.dto.ReservationDto;
import com.victory.hotel.app.service.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/v1/reservation")
@RequiredArgsConstructor
public class ReservationController {

    @Autowired
    private final IReservationService reservationService;

    @GetMapping
    public ResponseEntity<List<ReservationDto>> getReservations(){
        List<ReservationDto> reservations = reservationService.getReservations();
        return ResponseEntity.ok().body(reservations);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<ReservationDto> getReservationById(@PathVariable String id){
        ReservationDto reservation = reservationService.findReservation(id);
        return ResponseEntity.ok().body(reservation);
    }

    @PutMapping("/update")
    public ResponseEntity<ReservationDto> updateReservation(@RequestBody ReservationDto reservationDto){
        return ResponseEntity.ok().body(reservationService.updateReservation(reservationDto));
    }

    @PostMapping("/new")
    public ResponseEntity<String> createReservation(@RequestBody ReservationDto requestDto) {
        try {
            reservationService.createReservation(requestDto);
            return ResponseEntity.ok("Reservation created successfully.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return ResponseEntity.badRequest().body("Error during save!");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteReservation(@PathVariable String id) {
        try {
            reservationService.deleteReservation(id);
            return ResponseEntity.ok("Reservation deleted.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return ResponseEntity.badRequest().body("Error during deletion!");
    }


}
