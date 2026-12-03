package fr.fms.meeting_planning;

import fr.fms.meeting_planning.dao.MeetingRoomRepository;
import fr.fms.meeting_planning.dao.ReservationRepository;
import fr.fms.meeting_planning.entities.MeetingRoom;
import fr.fms.meeting_planning.entities.Reservation;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.LocalTime;

@SpringBootApplication
public class MeetingPlanningApplication implements CommandLineRunner {
    private final MeetingRoomRepository meetingRoomRepository;
    private final ReservationRepository reservationRepository;

    public MeetingPlanningApplication(MeetingRoomRepository meetingRoomRepository, ReservationRepository reservationRepository) {
        this.meetingRoomRepository = meetingRoomRepository;
        this.reservationRepository = reservationRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(MeetingPlanningApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        MeetingRoom firstRoom = new MeetingRoom("A02", 6);
        meetingRoomRepository.save(firstRoom);
        reservationRepository.save(new Reservation(firstRoom,
                LocalDate.of(2026, 12, 3),
                LocalTime.of(9, 0, 0, 0),
                LocalTime.of(10, 0, 0, 0)));
    }
}
