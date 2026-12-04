package fr.fms.meeting_planning;

import fr.fms.meeting_planning.dao.MeetingRoomRepository;
import fr.fms.meeting_planning.dao.ReservationRepository;
import fr.fms.meeting_planning.entities.MeetingRoom;
import fr.fms.meeting_planning.entities.Reservation;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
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
        menu.put(2, "Afficher toutes les réservations avec pagination");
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

    private void paginationMenu() {
        Map<String, String> menu = new HashMap<>() {
        };
        menu.put("EXIT", "pour sortir de la pagination.");
        menu.put("PREV", "pour afficher la page précédente.");
        menu.put("NEXT", "pour afficher la page suivant.");
        menu.put("PAGE", "puis 7 pour afficher 7 articles par page (par défaut, c'est 5).");

        for (Map.Entry<String, String> entry : menu.entrySet()) {
            System.out.println(entry.getKey() + "\t" + entry.getValue());
        }
        System.out.println();
    }

    private void displayPage(int actualPage, int pageSize) {
        int totalPage = (this.reservationRepository.countAllBy() - 1) / pageSize;

        System.out.print("  PREV [");
        for (int index = 0; index <= totalPage; index++) {
            if (actualPage == index) {
                System.out.print(" {" + index + "}");
            } else {
                System.out.print("  " + index);
            }
        }
        System.out.print(" ] NEXT\n");
    }

    private void paginationDisplay(Scanner scanner) {
        int nbPage = 0;
        int pageSize = 5;
        String inputUser = "";

        this.paginationMenu();

        while (!inputUser.equalsIgnoreCase("EXIT")) {
            if (inputUser.equalsIgnoreCase("MENU")) {
                this.paginationMenu();
            } else {
                Reservation.displayList(this.reservationRepository.findAll(PageRequest.of(nbPage, pageSize)).getContent());
                this.displayPage(nbPage, pageSize);
            }

            System.out.print("Tapez MENU pour Afficher le menu de pagination.");
            inputUser = scanner.nextLine();

            int[] afterCommand = actionAfterInputUser(inputUser, nbPage, pageSize);
            nbPage = afterCommand[0];
            pageSize = afterCommand[1];
        }
    }

    private int[] actionAfterInputUser(String inputUser, int nbPage, int pageSize) {
        if (inputUser.equalsIgnoreCase("NEXT") && nbPage < (reservationRepository.countAllBy() - 1) / pageSize) {
            nbPage++;
        } else if (inputUser.equalsIgnoreCase("PREV") && nbPage != 0) {
            nbPage--;
        } else if (inputUser.toUpperCase().startsWith("PAGE")) {
            if (inputUser.split(" ").length == 2) {
                int numberUser = Integer.parseInt(Arrays.stream(inputUser.split(" ")).toArray()[1].toString());
                if (numberUser > 0) {
                    pageSize = numberUser;
                    if (pageSize * nbPage >= reservationRepository.countAllBy() - 1) {
                        nbPage = (reservationRepository.countAllBy() - 1) / pageSize;
                    }
                }
            } else {
                System.err.println("Erreur saisie utilisateur.");
            }
        }

        return new int[]{nbPage, pageSize};
    }

    @Override
    public void run(String @NonNull ... args) {
        System.out.print("Bienvenue dans l'application de gestion des salles de réunion !!!\nQue souhaitez-vous faire ?\n");
        Scanner scannerUser = new Scanner(System.in);

        int choose;
        do {
            displayMenu();
            System.out.print("Faites votre choix en tapant le nombre correspondant:");

            choose = scannerUser.nextInt();
            scannerUser.nextLine();

            switch (choose) {
                case 1:
                    Reservation.displayList(this.reservationRepository.findAll());
                    break;
                case 2:
                    paginationDisplay(scannerUser);
                    break;
                case 3:{
                    Reservation reservation = new Reservation();
                    System.out.print("Quelle est la date de la réservation ? (JJ/MM/YYYY):");
                    reservation.setDate(LocalDate.parse(scannerUser.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                    System.out.print("Quelle est l'heure du début de réservation ? (HH:mm):");
                    reservation.setStartHour(LocalTime.parse(scannerUser.nextLine()));
                    System.out.print("Quelle est l'heure de fin de la réservation ? (HH:mm):");
                    reservation.setEndHour(LocalTime.parse(scannerUser.nextLine()));

                    System.out.print("Voici la liste des salles disponibles.\n");
                    MeetingRoom.displayList(this.meetingRoomRepository.findAll());
                    System.out.print("Quelle salle choisissez-vous ? (Saisir l'IDENTIFIANT)");
                    long idRoom = scannerUser.nextLong();
                    scannerUser.nextLine();

                    reservation.setRoom(meetingRoomRepository.getMeetingRoomById(idRoom));
                    reservationRepository.save(reservation);
                    break;
                }
                case 4:
                    System.out.print("Saisissez l'identifiant de la réservation:");
                    System.out.print(this.reservationRepository.getReservationById(scannerUser.nextLong()) + "\n");
                    scannerUser.nextLine();
                    break;
                case 5:
                    System.out.print("Saisissez l'identifiant de la réservation que vous voulez supprimer:");
                    this.reservationRepository.deleteById(scannerUser.nextLong());
                    scannerUser.nextLine();
                    break;
                case 6: {
                    System.out.print("Saisissez l'identifiant de la réservation que vous souhaitez modifier:");
                    Reservation reservation = this.reservationRepository.getReservationById(scannerUser.nextLong());
                    System.out.print("Voici la réservation choisie:\n" + reservation + "\n");
                    System.out.print("Quelle est la nouvelle date de la réservation (JJ/MM/YYYY)?");
                    reservation.setDate(LocalDate.parse(scannerUser.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));

                    System.out.print("Quelle est la nouvelle heure du début de réservation ? (HH:mm):");
                    reservation.setStartHour(LocalTime.parse(scannerUser.nextLine()));
                    System.out.print("Quelle est la nouvelle heure de fin de la réservation ? (HH:mm):");
                    reservation.setEndHour(LocalTime.parse(scannerUser.nextLine()));

                    System.out.print("Voici la liste des salles disponibles.\n");
                    MeetingRoom.displayList(this.meetingRoomRepository.findAll());
                    System.out.print("Quelle est la nouvelle salle ? (Saisir l'IDENTIFIANT)");
                    long idRoom = scannerUser.nextLong();
                    scannerUser.nextLine();

                    reservation.setRoom(meetingRoomRepository.getMeetingRoomById(idRoom));
                    this.reservationRepository.updateCategoryById(
                            reservation.getId(),
                            reservation.getDate(),
                            reservation.getStartHour(),
                            reservation.getEndHour(),
                            reservation.getRoom()
                            );
                    break;
                }
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                default:
                    System.err.println("Votre saisie n'est pas valide.");
            }
        } while (choose != 12);

        System.out.print("En revoir !!");
        System.exit(0);
    }
}
