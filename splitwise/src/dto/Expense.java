package dto;

import enums.SplitType;

import java.util.List;

public class Expense {
    private final String desc;
    private final User paidBy;
    private final double amount;
    private final List<Split> splits;
    private final SplitType splitType;

    public Expense(String desc, User paidBy, double amount, List<Split> splits, SplitType splitType) {
        this.desc = desc;
        this.paidBy = paidBy;
        this.amount = amount;
        this.splits = splits;
        this.splitType = splitType;
    }

    public List<Split> getSplits() {
        return splits;
    }

    public String getDesc() {
        return desc;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public SplitType getSplitType() {
        return splitType;
    }

}
