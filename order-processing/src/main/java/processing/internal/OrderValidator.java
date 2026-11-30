package processing.internal;

import processing.Order;
import processing.OrderException;

public class OrderValidator {

    public static void validate(Order<?> order) throws OrderException {
        if (order.getQuantity() <= 0) {
            throw new OrderException("Замовлення №" + order.getId() + ": кількість має бути більше 0");
        }
    }
}
