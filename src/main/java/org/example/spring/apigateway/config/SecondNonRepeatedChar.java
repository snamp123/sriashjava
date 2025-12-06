package org.example.spring.apigateway.config;


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondNonRepeatedChar {

    public static void main(String[] args) {
        String input = "swiss";

        Optional<Character> result = input.chars() // IntStream of character codes
                .mapToObj(c -> (char) c) // Convert int to Character
                .collect(Collectors.groupingBy(
                        Function.identity(), // character itself as key
                        LinkedHashMap::new,  // preserve insertion order
                        Collectors.counting() // count occurrences
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1) // only non-repeated
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println("Second non-repeated character: " + result.orElse(null));
    }
}
