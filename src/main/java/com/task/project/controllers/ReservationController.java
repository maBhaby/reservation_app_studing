package com.task.project.controllers;

import com.task.project.dtos.ReservationDTO;
import com.task.project.models.Reservation;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.task.project.services.IReservationService;

import java.util.List;
import java.util.NoSuchElementException;

@RestController()
@RequestMapping("reservation")
public class ReservationController {

    private static final Logger logger = LoggerFactory.getLogger(ReservationController.class);

    private final IReservationService reservationService;

    public ReservationController(IReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Reservation> getReservation(@PathVariable("id") long id) {
            logger.info("Called getReservation with id {}", id);
            return ResponseEntity.ok(reservationService.getReservationById(id));
    }

    @GetMapping()
    public List<Reservation> getReservations(){
        logger.info("Called getReservations");
        return reservationService.findAllReservations();
    }

    @PostMapping()
    public ResponseEntity<Reservation> createReservation(@RequestBody @Valid ReservationDTO reservation) {
        logger.info("Create reservations");
        return ResponseEntity.ok(reservationService.createReservation(reservation));
    }

    @PostMapping(path = "/{id}/approve")
    public ResponseEntity<Reservation> approveReservation(@PathVariable("id") Long id) {
        logger.info("Approve reservations id: {}", id);
        return ResponseEntity.ok(reservationService.approveReservation(id));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Reservation> updateReservation(
            @PathVariable("id") long id,
            @RequestBody @Valid ReservationDTO reservation
    ) {
        logger.info("Update reservations with id {}", id);
        return ResponseEntity.ok(reservationService.update(id, reservation));
    }

    @PostMapping(path = "/{id}/cancel")
    public ResponseEntity deleteReservation(@PathVariable("id") Long id) {
            reservationService.cancel(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
