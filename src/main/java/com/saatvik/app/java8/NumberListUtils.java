package com.saatvik.app.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NumberListUtils {
    public static void main(String[] args) {
//        getAllEvenNumber();
//        getNumberWhichStartsWithOne();
//        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
//        findDuplicateElementsGivenList(myList);
//        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
//        findTheFirstElementsOfList(myList);
        String input = "Java articles are Awesome";
        findFirstNonRepeatedChar(input);
        int[] arr = {1,2,3};
        boolean isDuplicate = containsDuplicate(arr);
        System.out.println(!isDuplicate);
    }

    /**
     * This method checks whether the given array contains duplicate elements or not.
     * @param arr - integer array
     * @return true if the array contains duplicate elements, false otherwise.
     */

    public static boolean containsDuplicate(int[] arr) {
        return IntStream.of(arr)
                .distinct()
                .count() == arr.length;
    }


    /**
     * This method finds the first non-repeated character in a given string.
      * @param input
     */
        private static void findFirstNonRepeatedChar(String input) {
        input.chars()
                .mapToObj(c->(char)c)
                .map(Character::toUpperCase)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream().filter(entry -> entry.getValue()==1)

                .findFirst().ifPresent(System.out::println);
    }

    private static void findTheFirstElementsOfList(List<Integer> myList) {
         myList.stream()
                 .findFirst()
                 .ifPresent(System.out::println);
    }

    private static void findDuplicateElementsGivenList(List<Integer> list ) {
        list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue()>1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
    }

    private static void getNumberWhichStartsWithOne() {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,32);
        myList.stream().filter(i -> i>9 && i<20 )
                .toList().forEach(System.out::println);
    }

    private static void getAllEvenNumber() {
        List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);

        List<Integer> evenList = list.stream()
                .filter(i -> i % 2 == 0)
                .toList();

        evenList.forEach(System.out::println);
    }
}
