import dto.Group;
import dto.User;
import enums.SplitType;
import services.GroupService;

import java.util.HashMap;
import java.util.List;

public class Simulation {
    public static void main(String[] args) throws Exception {
        GroupService groupService = new GroupService();

        User neil = new User("u-1","Neil");
        User buzz = new User("u-2","Buzz");
        User mike = new User("u-3","Mike");

        String apollo11GroupId = groupService.createGroup("Apollo 11", List.of(neil,buzz));

        groupService.addExpense(apollo11GroupId,neil,"Moon Landing",100.0, SplitType.EQUAL,List.of(neil,buzz),new HashMap<>());

        groupService.addMember(apollo11GroupId,mike);

        groupService.addExpense(apollo11GroupId,mike,"Back To Home",300.0, SplitType.EQUAL,List.of(neil,buzz,mike),new HashMap<>());

        groupService.printBalanceSheet(apollo11GroupId);
    }
}
