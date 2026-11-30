package threads;

import com.github.javafaker.Faker;
import processing.Clothing;
import processing.Electronics;
import processing.Order;
import processing.OrderException;
import processing.OrderProcessor;
import processing.Product;
import storage.OrderStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Faker faker = new Faker(Locale.of("uk"));
        List<Order<? extends Product>> orders = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            Electronics electronics = Electronics.builder()
                    .name(faker.options().option("Ноутбук", "Смартфон", "Навушники", "Планшет"))
                    .price(faker.number().numberBetween(2000, 50000))
                    .brand(faker.options().option("Samsung", "Apple", "Lenovo", "Xiaomi"))
                    .build();
            orders.add(new Order<>(i, electronics, faker.number().numberBetween(1, 4), faker.name().fullName()));
        }

        for (int i = 6; i <= 10; i++) {
            Clothing clothing = Clothing.builder()
                    .name(faker.options().option("Футболка", "Куртка", "Джинси", "Светр"))
                    .price(faker.number().numberBetween(300, 5000))
                    .size(faker.options().option("S", "M", "L", "XL"))
                    .build();
            orders.add(new Order<>(i, clothing, faker.number().numberBetween(1, 4), faker.name().fullName()));
        }

        Clothing socks = Clothing.builder().name("Шкарпетки").price(50).size("M").build();
        orders.add(new Order<>(11, socks, 0, "Тестовий покупець"));

        System.out.println("Усі замовлення:");
        orders.forEach(System.out::println);

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(Electronics.class);
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(Clothing.class);
        OrderStorage<Electronics> electronicsStorage = new OrderStorage<>();
        OrderStorage<Clothing> clothingStorage = new OrderStorage<>();

        System.out.println("\nОбробка електроніки:");
        processAll(electronicsProcessor.filter(orders), electronicsProcessor, electronicsStorage);
        System.out.println("\nОбробка одягу:");
        processAll(clothingProcessor.filter(orders), clothingProcessor, clothingStorage);

        System.out.println("\nВиручка за електроніку: " + electronicsStorage.getTotalRevenue() + " грн");
        System.out.println("Виручка за одяг: " + clothingStorage.getTotalRevenue() + " грн");

        System.out.println("\nСпроба передати одяг у процесор електроніки:");
        try {
            electronicsProcessor.check(orders.get(5));
        } catch (OrderException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static <T extends Product> void processAll(List<Order<T>> orders, OrderProcessor<T> processor,
                                                       OrderStorage<T> storage) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (Order<T> order : orders) {
            executor.submit(() -> {
                try {
                    processor.process(order);
                } catch (OrderException e) {
                    order.setStatus("Помилка");
                    System.out.println("Помилка: " + e.getMessage());
                }
                storage.save(order);
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}
