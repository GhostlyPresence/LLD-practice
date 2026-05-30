package services;

import dto.BalanceSheet;
import dto.Group;
import dto.User;
import enums.SplitType;
import repository.GroupRepository;
import repository.InMemoryGroupRepository;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class GroupService {
    private final GroupRepository groupRepository = new InMemoryGroupRepository();
    private final ExpenseService expenseService = new ExpenseService();
    private final SimplifyExpenseService simplifyExpenseService = new SimplifyExpenseService();

    public GroupService(){

    }

    public String createGroup(String groupName, List<User> members){
        String groupId = UUID.randomUUID().toString();
        Group group = new Group(groupId,groupName,members);
        if(groupRepository.save(group)) return groupId;
        return null;
    }

    private Group get(String groupId) throws Exception {
        Group group = groupRepository.findById(groupId);
        if(Objects.nonNull(group)) return group;
        else throw new Exception("Group does not exist");
    }

    public void addMember(String groupId, User user) throws Exception {
        get(groupId).addMember(user);
    }

    public void addExpense(String groupId, User paidBy, String desc, double amount, SplitType splitType, List<User> members, Map<User,Double> metadata) throws Exception {
        expenseService.addExpense(get(groupId),paidBy,desc,amount,splitType,members,metadata);
    }

    public void printBalanceSheet(String groupId) throws Exception {
        Group group = get(groupId);

        for (Map.Entry<User, BalanceSheet> entry
                : group.getBalanceSheet().entrySet()) {

            User currentUser = entry.getKey();
            BalanceSheet balanceSheet = entry.getValue();

            System.out.println("\n================================");
            System.out.println("User: " + currentUser.getUserName());

            System.out.println("Total Paid: " + balanceSheet.getTotalPaid());

             System.out.println("\n--- Owes ---");

            boolean owesAnyone = false;

            for (Map.Entry<User, Double> balanceEntry
                    : balanceSheet.getBalances().entrySet()) {

                User otherUser = balanceEntry.getKey();
                double amount = balanceEntry.getValue();

                if (amount < 0) {
                    owesAnyone = true;

                    System.out.println(
                            currentUser.getUserName()
                                    + " owes "
                                    + otherUser.getUserName()
                                    + " : "
                                    + (-amount)
                    );
                }
            }

            if (!owesAnyone) {
                System.out.println("No dues");
            }

            System.out.println("\n--- Gets Back ---");

            boolean getsBack = false;

            for (Map.Entry<User, Double> balanceEntry
                    : balanceSheet.getBalances().entrySet()) {

                User otherUser = balanceEntry.getKey();
                double amount = balanceEntry.getValue();

                if (amount > 0) {

                    getsBack = true;

                    System.out.println(
                            otherUser.getUserName()
                                    + " owes "
                                    + currentUser.getUserName()
                                    + " : "
                                    + amount
                    );
                }
            }

            if (!getsBack) {
                System.out.println("Nothing receivable");
            }
        }
    }

}
