package fr.fms.meeting_planning;

import fr.fms.meeting_planning.dao.MeetingRoomRepository;
import fr.fms.meeting_planning.dao.ReservationRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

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

    private void displayMenu() {
        Map<Integer, String> menu = new HashMap<>() {
        };
        menu.put(1, "Afficher toutes les réservations sans pagination");
        menu.put(2, "Afficher tous les réservations avec pagination");
        menu.put(3, "Ajouter un réservation");
        menu.put(4, "Afficher un réservation");
        menu.put(5, "Supprimer un réservation");
        menu.put(6, "Modifier un réservation");
        menu.put(7, "Ajouter une salle");
        menu.put(8, "Afficher une salle");
        menu.put(9, "Supprimer une salle");
        menu.put(10, "Mettre à jour une salle");
        menu.put(11, "Afficher tous les réservation d'une salle");
        menu.put(12, "Sortir du programme");

        for (Map.Entry<Integer, String> entry : menu.entrySet()) {
            int key = entry.getKey();
            if (key == 3 || key == 7 || key == 12) {
                System.out.println(String.valueOf('*').repeat(30));
            }
            System.out.println(key + ": " + entry.getValue());
        }
    }

    @Override
    public void run(String... args) throws Exception {
        MeetingRoom firstRoom = new MeetingRoom("A02", 6);
        meetingRoomRepository.save(firstRoom);
        reservationRepository.save(new Reservation(firstRoom,
                LocalDate.of(2026, 12, 3),
                LocalTime.of(9, 0, 0, 0),
                LocalTime.of(10, 0, 0, 0)));*/
    }
}
