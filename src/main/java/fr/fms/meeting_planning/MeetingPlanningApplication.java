package fr.fms.meeting_planning;

import fr.fms.meeting_planning.dao.MeetingRoomRepository;
import fr.fms.meeting_planning.dao.ReservationRepository;
import fr.fms.meeting_planning.entities.MeetingRoom;
import fr.fms.meeting_planning.entities.Reservation;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

}
