package com.task.project.repositories;

import com.task.project.models.ReservationEntity;
import com.task.project.models.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {
    @Query(value = "SELECT * FROM reservations r WHERE r.room_id = :roomId AND r.start_date < :endDate AND r.end_date > :startDate LIMIT 1", nativeQuery = true)
    ReservationEntity findConflictedReservations(
            @Param("roomId") Long roomId,
            @Param("endDate") LocalDate endDate,
            @Param("startDate") LocalDate startDate
    );

    @Modifying
    @Query(value = "UPDATE ReservationEntity r SET r.status = 'CANCELLED' WHERE r.id = :id AND r.status != 'CANCELLED'")
    void cancledReservations(@Param("id")  Long id);

    @Modifying
    @Query(value = "UPDATE ReservationEntity r SET r.status = :reservationStatus WHERE r.id = :id")
    void setStatus(Long id, ReservationStatus reservationStatus);
}
