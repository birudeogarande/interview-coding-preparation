package com.saatvik.app.java17;

import java.util.random.RandomGenerator;

public class RandomGeneratorDemo {
    public static void main(String[] args) {
        RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");
        System.out.println(rng.nextLong());
        System.out.println(RandomGenerator.getDefault().nextLong());
    }
}
