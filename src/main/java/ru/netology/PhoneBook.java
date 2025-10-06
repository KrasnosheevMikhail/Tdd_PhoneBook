package ru.netology;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {

    Map<String, Integer> phoneBook = new TreeMap<>();

    public int add(String name, Integer number) {
        if (!phoneBook.containsKey(name)) phoneBook.put(name, number);
        return phoneBook.size();
    }

    public String findByNumber(Integer number) {

        return phoneBook.entrySet()
                .stream()
                .filter(v -> v.getValue().equals(number))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public Integer findByName(String name) {

        return phoneBook.get(name);
    }

    public List<String> printAllNames() {

        return new ArrayList<>(phoneBook.keySet());
    }
}
