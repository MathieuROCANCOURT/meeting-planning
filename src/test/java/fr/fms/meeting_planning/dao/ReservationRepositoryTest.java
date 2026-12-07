package fr.fms.meeting_planning.dao;

import fr.fms.meeting_planning.entities.MeetingRoom;
import fr.fms.meeting_planning.entities.Reservation;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private EntityManager entityManager;

    private MeetingRoom roomA;
    private MeetingRoom roomB;

    private Reservation reservation1;
    private Reservation reservation2;
    private Reservation reservation3;

    private MeetingRoom createMeetingRoom(String name, int capacity) {
        MeetingRoom room = new MeetingRoom();

        room.setName(name);
        room.setCapacity(capacity);

        entityManager.persist(room);
        entityManager.flush();

        return room;
    }

    private Reservation createReservation(MeetingRoom room, LocalDate date, LocalTime start, LocalTime end) {

        Reservation reservation = new Reservation();

        reservation.setRoom(room);
        reservation.setDate(date);
        reservation.setStartHour(start);
        reservation.setEndHour(end);

        entityManager.persist(reservation);
        entityManager.flush();

        return reservation;
    }

    @BeforeEach
    void setUp() {

        roomA = createMeetingRoom("Salle A", 30);
        roomB = createMeetingRoom("Salle B", 50);

        reservation1 = createReservation(roomA, LocalDate.of(2026, 12, 9), LocalTime.of(9, 0), LocalTime.of(10, 0));

        reservation2 = createReservation(roomA, LocalDate.of(2026, 12, 9), LocalTime.of(10, 0), LocalTime.of(12, 0));

        reservation3 = createReservation(roomB, LocalDate.of(2026, 12, 10), LocalTime.of(9, 0), LocalTime.of(14, 0));

        entityManager.clear();
    }

    @Test
    void shouldFindReservationsByMeetingRoomName() {

        List<Reservation> results = reservationRepository.findByRoom_Name("Salle A");

        assertThat(results)
                .hasSize(2)
                .extracting(Reservation::getId)
                .containsExactlyInAnyOrder(
                        reservation1.getId(),
                        reservation2.getId());

        assertThat(results)
                .hasSize(1)
                .extracting(Reservation::getId)
                .containsExactlyInAnyOrder(
                        reservation3.getId());
    }
}