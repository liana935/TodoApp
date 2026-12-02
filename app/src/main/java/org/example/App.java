package org.example;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Buy milk");
        tasks.add("Learn Java");
        tasks.add("Finish the practical work");

        System.out.println("--- My Todo List ---");
        for (String task : tasks) {
            System.out.println("- " + task);
        }
    }
}