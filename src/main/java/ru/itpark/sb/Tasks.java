package ru.itpark.sb;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Tasks {

    public void task1() {
        List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .filter(x -> x % 2 == 0)
                .map(x -> {
                    return x * x;
                })
                .filter(x -> x > 10)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList())
                .forEach(System.out::println);
    }

    public void task2() {
        List.of("aaaa", "AAAA", "aaAAAaa", "bbbbbbb")
                .stream()
                .map(word -> word.toLowerCase())
                .distinct()
                .sorted(Comparator.comparing(String::length).reversed())
                .collect(Collectors.toList())
                .forEach(System.out::println);
    }

    public void task3() {
        Predicate<Integer> predicate = x -> x >= 18;
        List.of(new Person(18, "Ivan"),
                        new Person(15, "dinar"),
                        new Person(20, "Secereg"),
                        new Person(25, "ali"))
                .stream()
                .filter(x -> x.getAge() >= 18)
                .map(Person::getName)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList())
                .forEach(System.out::println);

    }

    public double task4() {
        List<Person> people = List.of(new Person(18, "Ivan"),
                new Person(15, "dinar"),
                new Person(20, "Secereg"),
                new Person(25, "ali"));
        //if (people == null && people.isEmpty()) throw new ....
        return people.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0);


    }

    public Map<String, List<Product>> task5() {
        List<Product> products = List.of(new Product("Телефон", "Электронника", 12),
                new Product("Планшет", "Электронника", 12),
                new Product("Футболка", "Одежда", 1214),
                new Product("Куртка", "Одежда", 1));

        return products
                .stream()
                .collect(Collectors.groupingBy(Product::getCategory));

    }

    public boolean task6() {
        List<Product> products = List.of(new Product("Телефон", "Электронника", 12123),
                new Product("Планшет", "Электронника", 12213),
                new Product("Футболка", "Одежда", 1214),
                new Product("Куртка", "Одежда", 1123));

        return products
                .stream()
                .noneMatch(x -> x.getSalary() == 0);
        //.anyMatch(x -> x.getSalary()<100);
        //.allMatch(x -> x.getSalary() > 0);
    }

    public List<String> task7() {
        List<String> sentences = List.of("I recently had, the opportunity, to visit a theater for the first time.",
                "As I waited for, the show to begin",
                "Overall, my visit, to the theater",
                "",
                "When the curtain finally rose,",
                "With tall columns and beautiful, architectural details.");

        return sentences
                .stream()
                .flatMap(s -> Arrays.stream(s.split("\\P{L}+")))
                .filter(s -> !s.isEmpty())
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Map<Boolean, List<Person>> task8() {
        List<Person> people = List.of(new Person(18, "Ivan"),
                new Person(15, "dinar"),
                new Person(20, "Secereg"),
                new Person(10, "ali"),
                new Person(25, "ilya"),
                new Person(17, "azat"),
                new Person(84, "murad"));

        return people
                .stream()
                .collect(Collectors.partitioningBy(x-> x.getAge() >=18));
    }

    public Map<String, Double> task9() {
        List<Product> products = List.of(new Product("Телефон", "Электронника", 12123),
                new Product("Планшет", "Электронника", 12213),
                new Product("Футболка", "Одежда", 1214),
                new Product("Куртка", "Одежда", 1123));

        return products
                .stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.summingDouble(Product::getSalary)));

    }

    public String task10() {
        List<Product> products = List.of(new Product("Телефон", "Электронника", 10),
                new Product("Планшет", "Электронника", 20),
                new Product("Футболка", "Одежда", 30),
                new Product("Куртка", "Одежда", 40));
         return products
                 .stream()
                 .limit(3)
                 .map(Product::getName)
                 .sorted()
                 .collect(Collectors.joining(","));
    }


}

