package repository;

import entites.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class RoomRepository {
    private final ConcurrentHashMap<String, Room> rooms = new ConcurrentHashMap<>();

    public void save(Room room){
        rooms.put(room.getRoomId(), room);
    }

    public void delete(Room room){
        rooms.remove(room.getRoomId());
    }

    public Room findById(String roomId){
        return rooms.get(roomId);
    }

    public List<Room> findAvailableRooms(){
        List<Room> availableRooms = new ArrayList<>();
        for(Room room: rooms.values()){
            if(room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
}
