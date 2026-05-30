import model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DataSetup {

    public Show runDataSetUp(){
        return createNewShow("interstellar",4);
    }

    private Show createNewShow(String title, int numberOfScreens){
        // movie, theater, screen, seats
        Movie movie = createMovie(title);
        List<Screen> screens = createScreens(numberOfScreens);
        Theatre theatre = new Theatre(UUID.randomUUID().toString(),screens);

        return new Show(UUID.randomUUID().toString(),movie,theatre,screens.get(0), LocalDate.now());
    }
    private List<Seat> createSeats(){
        Seat seat1 = new RegularSeat("a01",200);
        Seat seat2 = new RegularSeat("a02",200);
        Seat seat3 = new PremiumSeat("b01",500);
        Seat seat4 = new PremiumSeat("b02",500);

        return List.of(seat1,seat2,seat3,seat4);
    }

    private Movie createMovie(String title){
        return new Movie(UUID.randomUUID().toString(),120, title);
    }

    private List<Screen> createScreens(int numberOfScreens){
        List<Screen> screens = new ArrayList<>();
        for(int i=0;i<numberOfScreens;++i){
            Screen screen = new Screen(UUID.randomUUID().toString(),createSeats());
            screens.add(screen);
        }
        return screens;
    }
}
