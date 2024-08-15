package com.saatvik.app.java8;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FibonacciSeries {
    public static void main(String[] args) {

//        Stream.iterate(new int[]{0, 1}, t-> new int[]{t[1],t[0]+t[1]})
//                .limit(10)
//                .mapToInt(i->i[0])
//                .forEach(System.out::print);

        String collect = Stream.iterate(new int[]{0, 1}, t -> new int[]{t[1], t[0] + t[1]})
                .limit(10)
                .map(Arrays::toString)
//                .map(str -> STR."\{str.charAt(1)}")
                .collect(Collectors.joining(","));
        System.out.println(collect);


    }
}
