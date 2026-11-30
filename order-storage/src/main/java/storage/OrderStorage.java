package storage;

import processing.Order;
import processing.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderStorage<T extends Product> {
    private final List<Order<T>> orders = new ArrayList<>();

    public synchronized void save(Order<T> order) {
        orders.add(order);
    }

    public synchronized List<Order<T>> getAll() {
        return new ArrayList<>(orders);
    }

    public double getTotalRevenue() {
        return getAll().stream()
                .filter(order -> order.getStatus().equals("Виконане"))
                .mapToDouble(Order::getTotal)
                .sum();
    }
}
