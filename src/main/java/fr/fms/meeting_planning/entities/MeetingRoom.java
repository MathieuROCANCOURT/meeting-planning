package fr.fms.meeting_planning.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Collection;
import java.util.List;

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

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public static void displayList(List<MeetingRoom> meetingRoomList) {
        System.out.format("|%-11.11s|%-10.10s|%-8.8s|%n", "IDENTIFIANT", "NOM", "CAPACITÉ");
        for (MeetingRoom meetingRoom : meetingRoomList) {
            System.out.format("|%-11d|%-10.10s|%8d|%n",
                    meetingRoom.getId(),
                    meetingRoom.getName(),
                    meetingRoom.getCapacity());
        }
    }
}
