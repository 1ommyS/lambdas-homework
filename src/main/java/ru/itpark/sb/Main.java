package ru.itpark.sb;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
//        //  1. Чётные числа, квадраты, фильтрация и сортировка
//        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 11);
//        List<Integer> result = numbers.stream()
//                .filter(x -> x % 2 == 0)
//                .map(x -> x * x)
//                .filter(x -> x > 10)
//                .sorted((x, y) -> y - x)
//                .collect(Collectors.toList());
//        //   2. Уникальные слова в нижнем регистре с сортировкой по длине
//
//        List<String> words = List.of("Привет", "Пока", "Как дела", "Новый год", "киноман", "Привет", "1");
//        List<String> result1 = words.stream()
//                .map(String::toLowerCase)
//                .distinct()
//                .sorted(Comparator.comparingInt(String::length)
//                        .thenComparing(x -> x))
//                .collect(Collectors.toList());
//

//        3. Имена совершеннолетних людей
//
//        List<Person> people = List.of(
//                new Person("Игорь", 22),
//                new Person("Владимир", 40),
//                new Person("Виктор", 57),
//                new Person("Сергей", 18),
//                new Person("Владимир", 16)
//        );
//        List<String> name = people.stream()
//                .filter(person -> person.age() >= 18)
//                .map(person -> person.name())
//                .sorted()
//                .collect(Collectors.toList());


//        4. Средний возраст людей
//        List<Person> people = List.of(
//                new Person("Игорь", 22),
//                new Person("Владимир", 40),
//                new Person("Виктор", 57),
//                new Person("Сергей", 18),
//                new Person("Владимир", 16)
//        );
//
//        double agers = people.stream()
//                .mapToInt(p -> p.age())
//                .average()
//                .orElse(0.0);

//        5. Группировка продуктов по категории
//        List<Product> products = List.of(
//                new Product("Bread", 55, "Еда"),
//                new Product("Milk", 88, "Еда"),
//                new Product("IPhone", 170000, "Электроника"),
//                new Product("Наушники", 25000, "Электроника"),
//                new Product("Доместос", 189, "Химия"));
//        Map<String, List<Product>> category = products.stream().collect(Collectors.groupingBy(Product::category));
//        System.out.println(category);
//
//        6. Проверка условий для списка продуктов
//        Условие: Дан List<Product> products. Нужно:
//
//        List<Product> products = List.of(
//                new Product("Bread", 55, "Еда"),
//                new Product("Milk", 88, "Еда"),
//                new Product("IPhone", 170000, "Электроника"),
//                new Product("Наушники", 25000, "Электроника"),
//                new Product("Доместос", 189, "Химия"));
//
//        boolean prod = products.stream()
//                .allMatch(product -> product.price() > 0);
//        boolean prod2 = products.stream().anyMatch(product -> product.price() < 100);
//        boolean prod3 = products.stream().noneMatch(product -> product.price() <= 0);

//        7. Разбиение предложений на слова (flatMap)
//        List<String> sentences = List.of("Портал Стихи.ру предоставляет авторам возможность свободной публикации своих литературных произведений в сети Интернет на основании пользовательского договора.", "Все авторские права на произведения принадлежат авторам и охраняются законом.");
//        List<String> result = sentences.stream()
//                .map(string -> string.replaceAll("[.,!?;:]", " ").trim())
//                .flatMap(string -> Arrays.stream(string.split(" ")))
//                .filter(word -> !word.isEmpty())
//                .distinct().sorted().toList();
//
//        8. Разделение людей на взрослых и детей
//        List<Person> people = List.of(
//               new Person("Игорь", 22),
//                new Person("Владимир", 40),
//               new Person("Виктор", 57),
//                new Person("Сергей", 18),
//               new Person("Владимир", 16)
//        );
//
//        Map<Boolean, List<Person>> partitioned = people.stream()
//                .collect(Collectors.partitioningBy(person -> person.age() >= 18));


//        9. Суммарная стоимость продуктов по категориям
//        List<Product> products = List.of(
//                new Product("Bread", 55, "Еда"),
//                new Product("Milk", 88, "Еда"),
//                new Product("IPhone", 170000, "Электроника"),
//                new Product("Наушники", 25000, "Электроника"),
//                new Product("Доместос", 189, "Химия"));
//
//        Map<String, Double> result = products.stream()
//                .collect(Collectors.groupingBy(
//                        Product::category,
//                        Collectors.summingDouble(Product::price)
//                ));
//

//        10. Топ-3 самых дешёвых продукта одной строкой
//
//        List<Product> products = List.of(
//                new Product("Bread", 55, "Еда"),
//                new Product("Milk", 88, "Еда"),
//                new Product("IPhone", 170000, "Электроника"),
//                new Product("Наушники", 25000, "Электроника"),
//                new Product("Доместос", 189, "Химия"));
//
//        String product = products.stream()
//                .sorted(Comparator.comparingDouble(Product::price))
//                .limit(3)
//                .map(Product::name)
//                .collect(Collectors.joining(","));
//        System.out.println(product);

//        Файлы лежат в src/main/resources
//        Классы необходимо описать самим
//
//        JSON-задача 1: Средний возраст по городам
//        InputStream is = Main.class.getClassLoader()
//                .getResourceAsStream("users.json");
//        ObjectMapper objectMapper = JacksonConfiguration.initJackson();
//        List<Users> users = objectMapper.readValue(
//                is,
//                objectMapper.getTypeFactory().constructCollectionType(List.class, Users.class)
//        );
//        Map<String, Double> result = users.stream()
//                .collect(Collectors.groupingBy(Users::getCity, Collectors.averagingInt(Users::getAge)));
//        System.out.println(result);


//        Условие: Считать orders.json в List<Order> и посчитать общую сумму всех заказов по полю sum.

//        InputStream is = Main.class.getClassLoader().getResourceAsStream("products.json");
//        ObjectMapper mapper = JacksonConfiguration.initJackson();
//        List<Order> orders = mapper.readValue(is, mapper.getTypeFactory().constructCollectionType(List.class, Order.class));
//        double sum = orders.stream()
//                .mapToDouble(Order::getSum)
//                .sum();


    }
}