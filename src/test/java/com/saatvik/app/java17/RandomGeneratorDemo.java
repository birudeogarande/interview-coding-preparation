package com.saatvik.app.java17;

import java.util.random.RandomGenerator;

/**
 * This class demonstrates the use of the RandomGenerator introduced in Java 17.
 * It generates random long values using a specific random generator and the default one.
 */

public class RandomGeneratorDemo {
    public static void main(String[] args) {
        RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");
        System.out.println(rng.nextLong());
        System.out.println(RandomGenerator.getDefault().nextLong());
    }

}
