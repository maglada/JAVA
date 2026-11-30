package processing;

import lombok.RequiredArgsConstructor;
import processing.internal.OrderValidator;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderProcessor<T extends Product> {
    private final Class<T> type;

    public void process(Order<T> order) throws OrderException {
        OrderValidator.validate(order);
        System.out.println(Thread.currentThread().getName() + " обробляє: " + order);
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new OrderException("Обробку перервано");
        }
        order.setStatus("Виконане");
    }

    @SuppressWarnings("unchecked")
    public Order<T> check(Order<? extends Product> order) throws OrderException {
        if (!type.isInstance(order.getProduct())) {
            throw new OrderException("Процесор для " + type.getSimpleName()
                    + " не приймає " + order.getProduct().getClass().getSimpleName());
        }
        return (Order<T>) order;
    }

    @SuppressWarnings("unchecked")
    public List<Order<T>> filter(List<Order<? extends Product>> orders) {
        return orders.stream()
                .filter(order -> type.isInstance(order.getProduct()))
                .map(order -> (Order<T>) order)
                .collect(Collectors.toList());
    }
}
