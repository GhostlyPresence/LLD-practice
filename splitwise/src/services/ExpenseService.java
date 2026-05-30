package services;

import dto.Expense;
import dto.Group;
import dto.Split;
import dto.User;
import enums.SplitType;
import factory.SplitStrategyFactory;
import strategy.SplitStrategy;

import java.util.List;
import java.util.Map;

public class ExpenseService {
    private final BalanceSheetService balanceSheetService = new BalanceSheetService();

    public void addExpense(Group group, User paidBy, String desc, double amount, SplitType splitType, List<User> members, Map<User,Double> metadata){
        SplitStrategy splitStrategy = new SplitStrategyFactory().getSplitStrategy(splitType);
        List<Split> splits = splitStrategy.getSplits(paidBy,amount,members,metadata);
        Expense expense = new Expense(desc,paidBy,amount,splits,splitType);
        group.getExpenses().add(expense);
        balanceSheetService.updateBalanceSheets(group,expense);
    }
}
