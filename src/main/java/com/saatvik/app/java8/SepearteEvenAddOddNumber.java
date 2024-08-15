package com.saatvik.app.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Given a list of integers,
 * write a Java 8 program to separate the odd and even numbers into two separate lists.
 * */
public class SepearteEvenAddOddNumber {
    public static void main(String[] args) {

        List<Integer> list  = Arrays.asList(1,2,3,4,5,6,7,8,9);

        Map<Boolean, List<Integer>> map = list.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println(map);

    }
}
