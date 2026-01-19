package main;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Optional_Demo {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("Hash", "XRojn", "Don");

        Optional<String> name=names.stream()     // Optional is for handling Null Pointer Exception
//                .filter(str-> str.contains("X"))

                .filter(str-> str.contains("X"))
                .map(String::toUpperCase)                // Method Reference
                .findFirst();
        System.out.println(name.orElse("Not Found pattern"));
//        String name=names
//                .stream()
//                .filter(str-> str.contains("X"))
//                .findFirst().orElse("Not Found");
//        System.out.println(name);
    }
}
