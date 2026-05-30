package services;

import dto.*;

public class BalanceSheetService {
    public void updateBalanceSheets(Group group, Expense expense){
        User paidBy = expense.getPaidBy();
        BalanceSheet balanceSheetOfPayer = group.getBalanceSheet().get(paidBy);
        balanceSheetOfPayer.addTotalPaid(expense.getAmount());

        for(Split split : expense.getSplits()){
            User payee = split.getUser();
            if (payee.equals(paidBy)) {
                continue;
            }
            double currentBalanceOfPayeeToPayer = balanceSheetOfPayer.getBalances().getOrDefault(payee,0.0);
            balanceSheetOfPayer.getBalances().put(payee,currentBalanceOfPayeeToPayer + split.getAmount());

            BalanceSheet balanceSheetOfPayee = group.getBalanceSheet().get(payee);
            double currentBalanceOfPayerToPayee = balanceSheetOfPayee.getBalances().getOrDefault(paidBy,0.0);
            balanceSheetOfPayee.getBalances().put(paidBy, currentBalanceOfPayerToPayee - split.getAmount());
        }
    }
}
