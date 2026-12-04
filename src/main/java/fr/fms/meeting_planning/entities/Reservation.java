package fr.fms.meeting_planning.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotNull(message = "Meeting room is required")
    @ManyToOne
    @JoinColumn(name = "meeting_room_id")
    private MeetingRoom room;
    @NotNull(message = "Date is required.")
    private LocalDate date;
    @NotNull(message = "Start hour is required.")
    private LocalTime startHour;
    @NotNull(message = "End hour is required.")
    private LocalTime endHour;

    public Reservation() {

    }

    public Reservation(MeetingRoom room, LocalDate date, LocalTime startHour, LocalTime endHour) {
        this.room = room;
        this.date = date;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public static void displayList(List<Reservation> reservationList) {
        System.out.format("|%-11.11s|%-15.15s|%-10.10s|%-14.14s|%-12.12s|%-8.8s|%n", "IDENTIFIANT", "NOM DE LA SALLE", "DATE", "HEURE DE DÉBUT", "HEURE DE FIN", "CAPACITÉ");
        for (Reservation reservation : reservationList) {
            System.out.format("|%-11d|%-15.15s|%-10.10s|%-14.14s|%-12.12s|%8d|%n",
                    reservation.getId(),
                    reservation.getRoom().getName(),
                    reservation.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    reservation.getStartHour().toString(),
                    reservation.getEndHour().toString(),
                    reservation.getRoom().getCapacity());
        }
    }

    public static boolean checkStartBeforeEndHour(LocalTime startHour, LocalTime endHour) {
        return startHour.isBefore(endHour);
    }

    public long getId() {
        return id;
    }

    public MeetingRoom getRoom() {
        return room;
    }

    public void setRoom(MeetingRoom room) {
        this.room = room;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        if (startHour.getHour() >= 8 && startHour.getHour() < 18) {
            this.startHour = startHour;
        } else {
            System.err.println("L'heure de démarrage doit être entre 8h00 et 17h59");
        }
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public void setEndHour(LocalTime endHour) {
        if ((endHour.getHour() >= 8 && endHour.getHour() < 18)
                || (endHour.getHour() != 8 || endHour.getMinute() != 0)
                || (endHour.getHour() == 18 && endHour.getMinute() == 0)) {
            this.endHour = endHour;
        } else {
            System.err.println("L'heure de fin doit être entre 8h01 et 18h00");
        }
    }

    @Override
    public String toString() {
        return "Reservation " +
                "n°" + id +
                ", salle " + room +
                ", le" + date +
                ", de" + startHour +
                ", à" + endHour +
                '}';
    }
}
