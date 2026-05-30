package factory;

import enums.SplitType;
import strategy.EqualSplitStrategy;
import strategy.PercentSplitStrategy;
import strategy.SplitStrategy;

public class SplitStrategyFactory {

    public SplitStrategy getSplitStrategy(SplitType splitType){
        switch (splitType){
            case EQUAL -> {
                return new EqualSplitStrategy();
            }
            case PERCENTAGE -> {
                return new PercentSplitStrategy();
            }
        }
        return new EqualSplitStrategy();
    }
}
