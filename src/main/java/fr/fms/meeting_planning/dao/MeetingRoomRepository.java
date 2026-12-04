package fr.fms.meeting_planning.dao;

import fr.fms.meeting_planning.entities.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingRoomRepository extends JpaRepository<MeetingRoom, Long> {
    MeetingRoom getMeetingRoomById(long id);
}
