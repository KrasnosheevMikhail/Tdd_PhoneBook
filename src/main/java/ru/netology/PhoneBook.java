package ru.netology;

import java.util.HashMap;
import java.util.Map;

public class PhoneBook {

    Map<String, Integer> phoneBook = new HashMap<>();

    public int add(String name, int number) {
        if (!phoneBook.containsKey(name)) phoneBook.put(name, number);
        return phoneBook.size();
    }

    public String findByNumber(int number) {

        return phoneBook.entrySet()
                .stream()
                .filter(v -> v.getValue().equals(number))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }
}
