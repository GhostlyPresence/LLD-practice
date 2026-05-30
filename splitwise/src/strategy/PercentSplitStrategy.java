package strategy;

import dto.Split;
import dto.User;

import java.util.List;
import java.util.Map;

public class PercentSplitStrategy implements SplitStrategy{
    @Override
    public List<Split> getSplits(User paidBy, double amount, List<User> participants, Map<User, Double> metadata) {
        return List.of();
    }
}
