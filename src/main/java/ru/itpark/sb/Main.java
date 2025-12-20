package ru.itpark.sb;

import ru.itpark.sb.service.JsonTask;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tasks tasks = new Tasks();
        JsonTask jsonTask = new JsonTask();

        //tasks.task1();
        //tasks.task2();
        //tasks.task3();
        //System.out.println(tasks.task4());
        //System.out.println(tasks.task5());
        //System.out.println(tasks.task6());
        //System.out.println(tasks.task7());
        //System.out.println(tasks.task8());
        //System.out.println(tasks.task9());
        //System.out.println(tasks.task10());
        //jsonTask.averagingUsers();
        //jsonTask.calculateTotalPrice();
        //jsonTask.calculatingMaxProfit();
        jsonTask.countingOrdersForOneUser();
    }
}