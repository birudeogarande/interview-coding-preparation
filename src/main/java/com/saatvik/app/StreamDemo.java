package com.saatvik.app;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        Supplier<String> supplier = ()-> "Hello Stream";
        Consumer<String> consumer= System.out::println;
        Function<Integer, String> function = String::valueOf;
        Predicate<Integer> predicate = number-> number%2==0;
        Stream.generate(supplier)
                .limit(1)
                .forEach(System.out::println);

        Stream.of(1,2,3,4,5,6,7,8,9)
                .filter(predicate)
                .map(function)
                .forEach(consumer);
    }
}
