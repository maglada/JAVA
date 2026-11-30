package processing;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Order<T extends Product> {
    private final int id;
    private final T product;
    private final int quantity;
    private final String customer;
    @Setter
    private String status = "Нове";

    public Order(int id, T product, int quantity, String customer) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.customer = customer;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "Замовлення №" + id + " (" + customer + "): " + product.getName()
                + " x" + quantity + ", сума: " + getTotal() + ", статус: " + status;
    }
}
