package factory;

import enums.PaymentType;
import strategy.payment.PaymentStrategy;
import strategy.payment.UPIPaymentStrategy;

import java.util.Objects;

public class PaymentStrategyFactory {

    public PaymentStrategy createPaymentStrategy(PaymentType paymentType) {
        if (Objects.requireNonNull(paymentType) == PaymentType.UPI) {
            return new UPIPaymentStrategy();
        }
        return null;
    }
}
