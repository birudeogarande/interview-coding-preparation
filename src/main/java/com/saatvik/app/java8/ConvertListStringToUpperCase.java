package com.saatvik.app.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ConvertListStringToUpperCase {

    public static void main(String[] args) {

        List<String> names = List.of("saatvik", "sagar", "siddharth", "saurabh");
        List<String> upperCaseNames = names.stream()
                .map(String::toUpperCase)
//                .map(name -> name.toUpperCase())
//                .filter(name -> name.startsWith("S"))
                .toList();
        System.out.println(upperCaseNames);
        // Count names with length greater than 5
        // Using Stream API to filter names with length greater than 5 and count them
      long count = names.stream()
              .filter(name -> name.length()> 5)
                .count();

      // Grouping names by their value and counting occurrences
        System.out.println("Names with length greater than 5:");

        // Using Collectors.groupingBy to group names and count occurrences
      names.stream().filter(name -> name.length() > 5)
               .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .forEach((name, cnt) -> System.out.println(STR."\{name} : \{cnt}"));


        System.out.println(STR."Count of names with length greater than 5: \{count}");

        removeDuplicates(Arrays.asList(
                "saatvik", "sagar", "siddharth", "saurabh", "saatvik", "sagar"
        ));
    }

    public static void removeDuplicates(List<String> names) {
        System.out.println("Removing duplicates from the list of names:");
        System.out.println(STR."Original names: \{names}");
        List<String> uniqueNames = names.stream()
                .distinct()
                .toList();
        System.out.println(STR."Unique names: \{uniqueNames}");

// Example usage of getTheListOfStringHavingParticularWord method
        getTheListOfStringHavingParticularWord(uniqueNames, "sa");
    }

    static void getTheListOfStringHavingParticularWord(List<String> names, String word) {
        System.out.println(STR."Finding names containing the word: \{word}");
        List<String> filteredNames = names.stream()
                .filter(name -> name.contains(word))
                .toList();
        System.out.println(STR."Names containing '\{word}': \{filteredNames}");

        sortListOfStringBasedOnLength(filteredNames);
    }

    public static void sortListOfStringBasedOnLength(List<String> names) {
        System.out.println("Sorting names based on their length:");
        List<String> sortedNames = names.stream()
                .sorted((s1, s2) -> Integer.compare(s1.length(), s2.length()))
                .toList();
        System.out.println(STR."Sorted names: \{sortedNames}");
    }
}
