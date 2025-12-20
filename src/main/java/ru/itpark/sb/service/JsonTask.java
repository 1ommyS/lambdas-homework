package ru.itpark.sb.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.itpark.sb.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JsonTask {
    private final Path storage;
    private final ObjectMapper mapper;

    public JsonTask() {
        this.storage = Paths.get("C:\\Users\\Динар\\IdeaProjects\\lambdas-homework\\src\\main\\resources");
        this.mapper = JacksonConfiguration.initJackson();
    }

    public void averagingUsers() {
        Path dataFile = storage.resolve("users.json");
        try {
            String fileJson = Files.readString(dataFile);
            List<User> users = mapper.readValue(fileJson, new TypeReference<List<User>>() {
            });
            Map<String, Double> averageUsersCity = users
                    .stream()
                    .collect(Collectors.groupingBy(
                            User::getCity,
                            Collectors.averagingInt(User::getAge)
                    ));
            averageUsersCity.forEach((city, avgAge) ->
                    System.out.println("Город: " + city + " Средний возраст: " + avgAge));

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла" + e.getMessage());
        }
    }

    public void calculateTotalPrice() {
        Path dataFile = storage.resolve("products.json");
        try {
            String fileJson = Files.readString(dataFile);
            List<Order> orders = mapper.readValue(fileJson, new TypeReference<List<Order>>() {
            });

            Double totalPrice = orders
                    .stream()
                    .mapToDouble(Order::getSum)
                    .sum();
            System.out.println(totalPrice + " руб - Общая сумма");

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла" + e.getMessage());
        }
    }

    public void calculatingMaxProfit() {
        Path dataFile = storage.resolve("products.json");
        try {
            String fileJson = Files.readString(dataFile);
            List<Order> orders = mapper.readValue(fileJson, new TypeReference<List<Order>>() {
            });

            Map<String, Double> mapPrice = orders
                    .stream()
                    .flatMap(order -> order.getItems().stream())
                    .collect(Collectors.groupingBy(Items::getProduct, Collectors.summingDouble(item -> item.getPrice() * item.getQty())));

            mapPrice.entrySet()
                    .stream()
                    .max(Map.Entry.comparingByValue())
                    .ifPresent(entry -> System.out.printf(
                            "Продукт с максимальной выручкой: %s, выручка %.2f",
                            entry.getKey(), entry.getValue()
                    ));
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла " + e.getMessage());
        }


    }

    public void countingOrdersForOneUser() {
        Path orderFile = storage.resolve("products.json");
        Path userFile = storage.resolve("users.json");
        try {
            String orderJson = Files.readString(orderFile);
            String userJson = Files.readString(userFile);
            List<Order> orders = mapper.readValue(orderJson, new TypeReference<List<Order>>() {
            });
            List<User> users = mapper.readValue(userJson, new TypeReference<List<User>>() {
            });

            Map<String, User> userMap = users
                    .stream()
                    .collect(Collectors.toMap(User::getId, user -> user));

            Map<String, Long> countOrder = orders
                    .stream()
                    .collect(Collectors.groupingBy(order -> userMap.get(order.getUserId()).getName(), Collectors.counting()));

            countOrder.forEach((name , count) -> System.out.println(
                    "Имя пользователя " + name + ", Количество заказов " + count
            ));
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла " + e.getMessage());
        }
    }
}
