package io.github.ashfaqnisar.javaodyssey.common;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.Queue;
import java.util.LinkedList;

public class Collections {
    public static void lists() {
        System.out.println("--------------------------------");
        System.out.println("Lists");
        List<String> list = new ArrayList<>();
        list.add("Hello");
        list.add("World");
        list.add("Java");
        list.add("Collections");
        list.add("Lists");
        list.add("Arrays");
        list.add("Maps");
        list.add("Sets");
        list.add("Java");

        for (String item : list) {
            System.out.println(item);
        }
        System.out.println("--------------------------------");
    }

    public static void sets() {
        System.out.println("--------------------------------");
        System.out.println("Sets");
        Set<String> set = new HashSet<>();
        set.add("Hello");
        set.add("World");
        set.add("Java");
        set.add("Collections");
        set.add("Sets");
        set.add("Java");
        for (String item : set) {
            System.out.println(item);
        }
        System.out.println("--------------------------------");
    }

    public static void maps() {
        System.out.println("--------------------------------");
        System.out.println("Maps");
        Map<String, String> map = new HashMap<>();
        map.put("Hello", "World");
        map.put("Java", "Collections");
        map.put("Sets", "Maps");
        map.put("Java", "Maps");
        for (String item : map.keySet()) {
            System.out.println(item + " : " + map.get(item));
        }
        System.out.println("--------------------------------");
    }   

    public static void queues() {
        System.out.println("--------------------------------");
        System.out.println("Queues");
        Queue<String> queue = new LinkedList<>();
        queue.add("Hello");
        queue.add("World");
        queue.add("Java");
        queue.add("Collections");
        for (String item : queue) {
            System.out.println(item);
        }
        System.out.println("\n");
        System.out.println(queue.poll());
        System.out.println(queue.peek());
        System.out.println(queue.size());
        System.out.println(queue.isEmpty());
        System.out.println(queue.contains("Java"));
        System.out.println(queue.toArray());
        System.out.println(queue.toString());
        System.out.println(queue.hashCode());
        System.out.println(queue.equals(queue));
        System.out.println("--------------------------------");
    }
    
}
