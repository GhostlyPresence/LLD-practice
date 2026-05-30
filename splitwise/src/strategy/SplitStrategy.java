package strategy;

import dto.Group;
import dto.Split;
import dto.User;
import enums.SplitType;

import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    List<Split> getSplits(User paidBy, double amount, List<User> participants, Map<User,Double> metadata);
}
