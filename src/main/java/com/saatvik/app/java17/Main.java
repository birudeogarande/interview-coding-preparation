package com.saatvik.app.java17;

import java.util.random.RandomGeneratorFactory;
import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) {
         String[] algs = {"L128X1024MixRandom",
                        "L128X128MixRandom",
                        "L128X256MixRandom",
                        "L32X64MixRandom",
                        "L64X1024MixRandom",
                        "L64X128MixRandom",
                        "L64X128StarStarRandom",
                        "L64X256MixRandom",
                        "Random",
                        "Xoroshiro128PlusPlus",
                        "Xoshiro256PlusPlus"};

        RandomGeneratorFactory
                .all()
                .peek(rgrg -> System.out.println(rgrg.isDeprecated()))
//                .filter(RandomGeneratorFactory::isDeprecated)

                .map(RandomGeneratorFactory::name)
                        .forEach(System.out::println);

        IntStream intStream = getPseudoInts(RandomGeneratorFactory.getDefault().name(), 100);
        intStream.forEach(System.out::println);

    }

    public static IntStream getPseudoInts(String algorithm, int streamSize) {
        // returns an IntStream with size @streamSize of random numbers generated using the @algorithm
        // where the lower bound is 0 and the upper is 100 (exclusive)
        return RandomGeneratorFactory.of(algorithm)
                .create()
                .ints(streamSize, 0,100);
    }
}
