package fr.fms.meeting_planning.dao;

import fr.fms.meeting_planning.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
