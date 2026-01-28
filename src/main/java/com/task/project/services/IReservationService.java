package com.task.project.services;

import com.task.project.dtos.ReservationDTO;
import com.task.project.models.Reservation;

import java.util.List;

public interface IReservationService {
    Reservation getReservationById(long id);
    List<Reservation> findAllReservations();
    Reservation createReservation(ReservationDTO dto);
    Reservation update(Long id, ReservationDTO dto);
    Reservation approveReservation(Long id);
    void cancel(Long id);
}
