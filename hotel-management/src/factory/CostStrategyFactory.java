package factory;

import enums.PaymentType;
import enums.RoomType;
import strategy.cost.CostStrategy;
import strategy.cost.DeluxeCostStrategy;
import strategy.cost.RegularCostStrategy;

public class CostStrategyFactory {
    public CostStrategy createCostStrategy(RoomType roomType) {
        switch (roomType) {
            case REGULAR ->  new RegularCostStrategy();
            case DELUXE ->   new DeluxeCostStrategy();
        }
        return new RegularCostStrategy();
    }
}
