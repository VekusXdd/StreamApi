package org.example;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Main {
    static void main() {
        ArrayList<String> categories = new ArrayList<>();
        categories.add("java");
        categories.add("stream");
        categories.add("api");

        ArrayList<String> normalizedCategories = categories
                .stream()
                .map(String::toUpperCase)
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println(categories);
        System.out.println(normalizedCategories);
    }
}
