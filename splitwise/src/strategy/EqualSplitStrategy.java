package strategy;

import dto.Split;
import dto.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy{
    @Override
    public List<Split> getSplits(User paidBy, double amount, List<User> participants, Map<User, Double> metadata) {
        double perPersonShare = amount/ participants.size();
        List<Split> splits = new ArrayList<>();

        for(User participant : participants){
            if(participant.equals(paidBy)) continue; // Do not add the payer in the splits
            Split split = new Split(participant,perPersonShare);
            splits.add(split);
        }
        return splits;
    }
}
