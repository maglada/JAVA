package processing;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Electronics extends Product {
    private String brand;

    @Builder
    public Electronics(String name, double price, String brand) {
        super(name, price);
        this.brand = brand;
    }
}
