package dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Group {
    private final String groupId;
    private final String groupName;
    private final List<User> members = new ArrayList<>();
    private final List<Expense> expenses = new ArrayList<>();
    private final Map<User,BalanceSheet> balanceSheet = new HashMap<>();

    public Group(String groupId, String groupName, List<User> members) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.members.addAll(members);
        addNewBalanceSheets(members);
    }

    private void addNewBalanceSheets(List<User> members){
        for(User member : members){
            addNewBalanceSheet(member);
        }
    }

    private void addNewBalanceSheet(User member){
        balanceSheet.put(member, new BalanceSheet());
    }


    public String getGroupName() {
        return groupName;
    }

    public String getGroupId() {
        return groupId;
    }

    public List<User> getMembers() {
        return members;
    }

    public void addMember(User member){
        members.add(member);
        addNewBalanceSheet(member);
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public Map<User, BalanceSheet> getBalanceSheet() {
        return balanceSheet;
    }


}
