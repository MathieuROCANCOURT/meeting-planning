package fr.fms.meeting_planning.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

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
}
