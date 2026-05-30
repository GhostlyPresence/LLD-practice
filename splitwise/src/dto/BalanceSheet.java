package dto;

import java.util.HashMap;
import java.util.Map;

public class BalanceSheet {
    private double totalPaid = 0;
    private double totalShare = 0;
    private Map<User,Double> balances = new HashMap<>();


    public double getTotalShare() {
        return totalShare;
    }

    public void setTotalShare(double totalShare) {
        this.totalShare = totalShare;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(double totalPaid) {
        this.totalPaid = totalPaid;
    }

    public Map<User, Double> getBalances() {
        return balances;
    }

    public void setBalances(Map<User, Double> balances) {
        this.balances = balances;
    }


    public void addTotalPaid(double amount){ totalPaid += amount; }

    public void addTotalShare(double share){ totalShare += share; }


}
