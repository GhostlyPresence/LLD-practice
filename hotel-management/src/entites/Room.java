package entites;

import enums.RoomStatus;
import enums.RoomType;

public class Room {
    private final String roomId;
    private final RoomType roomType;
    private RoomStatus roomStatus;

    public Room(String roomId, RoomType roomType) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.roomStatus = RoomStatus.FREE;
    }

    public String getRoomId() {
        return roomId;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }

    public boolean isAvailable() {
        return RoomStatus.FREE.equals(roomStatus);
    }

}
