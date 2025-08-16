package ru.aston.homework;

public class Demo {
    public static void main(String[] args) {
        SimpleHashMap<String, Integer> map = new SimpleHashMap<>();
        map.put("Dima", 1);
        map.put("Nikita", 2);

        System.out.println("Nikita -> " + map.get("Nikita"));
        System.out.println("Dima -> " + map.get("Dima"));

        map.put("Dima", 42);
        System.out.println("Dima (after update) -> " + map.get("Dima"));

        map.remove("Nikita");
        System.out.println("Nikita (after remove) -> " + map.get("Nikita"));

        System.out.println("size = " + map.size());
    }
}