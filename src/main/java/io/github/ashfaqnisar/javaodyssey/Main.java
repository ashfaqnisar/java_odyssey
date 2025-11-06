package io.github.ashfaqnisar.javaodyssey;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.ashfaqnisar.javaodyssey.common.Collections;

import org.springframework.boot.SpringApplication;

@SpringBootApplication()
public class Main {

    public static int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println("Welcome Back to Java Odyssey!!!");
        System.out.println(add(1, 2));
        System.out.println("\n");
        Collections.lists();
        System.out.println("\n");
        Collections.sets();
        System.out.println("\n");
        Collections.maps();
        System.out.println("\n");
        Collections.queues();
        System.out.println("\n");

        SpringApplication.run(Main.class, args);
    }
}