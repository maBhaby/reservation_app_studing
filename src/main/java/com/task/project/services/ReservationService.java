package com.task.project.services;

import com.task.project.dtos.ReservationDTO;
import com.task.project.models.Reservation;
import com.task.project.models.ReservationEntity;
import com.task.project.models.ReservationStatus;
import com.task.project.repositories.ReservationRepository;
import jakarta.persistence.EntityNotFoundException;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class ReservationService implements IReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public Reservation getReservationById(long id) {
        ReservationEntity findedReservation = reservationRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found entity with id=" + id));

        return toModel(findedReservation);
    }

    public List<Reservation> findAllReservations() {
        List<ReservationEntity> entities = reservationRepository.findAll();

        return entities.stream().map(this::toModel).toList();
    }

    public Reservation createReservation(ReservationDTO dto) {
        if (dto.status() != null) {
            throw new IllegalArgumentException("Status can't be null!");
        }

        if (checkInvalidDate(dto)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        ReservationEntity entityToSave = new ReservationEntity(
                dto.userId(),
                dto.roomId(),
                dto.startDate(),
                dto.endDate(),
                ReservationStatus.PENDING
                );

        ReservationEntity saved = reservationRepository.save(entityToSave);

        return toModel(saved);
    }

    public Reservation update(Long id, ReservationDTO dto) {
        ReservationEntity reservation = reservationRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found entity with id=" + id));

        if (checkInvalidDate(dto)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        if (reservation.getStatus() == ReservationStatus.PENDING) {
            throw new NoSuchElementException("Reservation status is PENDING");
        }

        ReservationEntity updatedReservation = new ReservationEntity(
                dto.userId(),
                dto.roomId(),
                dto.startDate(),
                dto.endDate(),
                dto.status(),
                reservation.getId()
        );

        reservationRepository.save(updatedReservation);

        return toModel(updatedReservation);
    }

    @Transactional
    @Override
    public void cancel(Long id) {
        ReservationEntity findedEntity = reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found entity with id=" + id));

        if (findedEntity.getStatus().equals(ReservationStatus.APPROVED)) {
            throw new IllegalArgumentException("Reservation status is APPROVED, call to manager");
        }

        if (findedEntity.getStatus().equals(ReservationStatus.CANCELLED)) {
            throw new IllegalArgumentException("Reservation status is CANCELLED, cant do this");
        }

        reservationRepository.setStatus(id, ReservationStatus.CANCELLED);
    }

    @Override
    public Reservation approveReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new NoSuchElementException("Reservation with id " + id + " does not exist");
        }

        ReservationEntity reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found entity with id=" + id));

        if (reservation.getStatus() != ReservationStatus.PENDING) {
            throw new IllegalStateException("Reservation status is not PENDING ");
        }

        if (isReservationConflict(reservation)) {
            throw new IllegalStateException("Reservation status is conflict");
        }

        reservation.setStatus(ReservationStatus.APPROVED);
        reservationRepository.save(reservation);

        return toModel(reservation);
    }

    private boolean isReservationConflict(ReservationEntity reservation) {
        ReservationEntity conflictedReservations = reservationRepository
                .findConflictedReservations(reservation.getRoomId(), reservation.getEndDate(), reservation.getStartDate());

        System.out.println("conflictedReservations: " + conflictedReservations);

        return conflictedReservations != null;
    }

    private Reservation toModel(ReservationEntity entity) {
        return new Reservation(
                entity.getId(),
                entity.getUserId(),
                entity.getRoomId(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getStatus()
        );
    }

    private boolean checkInvalidDate(ReservationDTO dto) {
        return dto.startDate().isAfter(dto.endDate()) || dto.startDate().isBefore(dto.endDate());
    }

}
