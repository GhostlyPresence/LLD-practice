package services;

import entites.Hotel;
import entites.Room;
import enums.RoomStatus;

import java.util.List;

public class AdminService {
    private final Hotel hotel = new  Hotel();

    public void addRooms(List<Room> rooms) {
        for (Room room : rooms) {
            addRoom(room);
        }
    }

    public void addRoom(Room room) {
        hotel.addRoom(room);
    }

    public void markClosed(Room room) throws Exception {
        hotel.getRoom(room.getRoomId()).setRoomStatus(RoomStatus.CLOSED);
    }
}
