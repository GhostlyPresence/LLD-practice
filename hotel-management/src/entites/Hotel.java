package entites;

import repository.RoomRepository;

import java.util.List;
import java.util.Objects;

public class Hotel {
    private final RoomRepository roomRepository = new  RoomRepository();

    public Hotel() {

    }

    public Hotel(List<Room> rooms){
        for(Room room : rooms){
            addRoom(room);
        }
    }

    public void addRoom(Room room){
        roomRepository.save(room);
    }

    public Room getRoom(String roomId) throws Exception {
        Room room = roomRepository.findById(roomId);

        if(Objects.isNull(room)){
            throw new Exception("Invalid Room");
        }
        return room;
    }

    public List<Room> getAvailableRooms(){
        return roomRepository.findAvailableRooms();
    }
}
