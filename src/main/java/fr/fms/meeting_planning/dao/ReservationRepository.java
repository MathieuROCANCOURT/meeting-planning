package fr.fms.meeting_planning.dao;

import fr.fms.meeting_planning.entities.MeetingRoom;
import fr.fms.meeting_planning.entities.Reservation;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    Reservation getReservationById(long id);

    List<Reservation> findByRoom_Name(String room);

    @Transactional
    @Modifying
    @Query("UPDATE Reservation R " +
            "SET R.date=:date, R.startHour=:startHour, R.endHour=:endHour, R.room=:room " +
            "WHERE R.id=:id AND :startHour < :endHour " +
            "AND (R.room!=:room OR :endHour <= R.startHour OR R.endHour <= :startHour)")
    void updateCategoryById(@Param("id") Long id,
                            @Param("date") LocalDate date,
                            @Param("startHour") LocalTime startHour,
                            @Param("endHour") LocalTime endHour,
                            @Param("room") MeetingRoom room);

    void deleteById(long id);

    int countAllBy();
}
