package models;

import enums.PaymentMode;
import enums.Status;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Order {
    private final String orderId;
    private final User user;
    private final List<MenuItem> items;
    private final Restaurant restaurant;
    private final double totalPrice;
    private final PaymentMode paymentMode;
    private Status status;
    private final boolean scheduled;
    private final long scheduleTime;

}
