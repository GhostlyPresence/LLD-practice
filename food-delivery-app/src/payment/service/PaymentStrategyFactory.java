package payment.service;

import enums.PaymentMode;

public class PaymentStrategyFactory {
    public PaymentStrategy getPaymentStrategy(PaymentMode paymentMode) {
        switch (paymentMode) {
            case UPI -> {
                return new UPIPaymentStrategy();
            }
            case CARD -> {
                return new CardPaymentStrategy();
            }
        }
        return new CardPaymentStrategy();
    }
}
