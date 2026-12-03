package fr.fms.meeting_planning.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Collection;

@Entity
public class MeetingRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique=true)
    @NotBlank(message = "Name is required.")
    private String name;
    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private int capacity;

    @OneToMany(mappedBy = "room")
    private Collection<Reservation> reservations;

    public MeetingRoom() {

    }

    public MeetingRoom(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}
