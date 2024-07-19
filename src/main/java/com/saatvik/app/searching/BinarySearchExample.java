package com.saatvik.app.searching;

import java.util.Random;
import java.util.function.IntSupplier;
import java.util.stream.IntStream;

public class BinarySearchExample {
    public static void main(String[] args) {
        BinarySearchExample binarySearchExample = new BinarySearchExample();
        int[] arr = {10, 14, 15, 18, 19, 20};

        IntSupplier supplier = () -> new Random().nextInt(10_000_000);

        int[] array = IntStream.generate(supplier)
                .parallel()
                .limit(10_000_000)
                .sorted()
                .toArray();

        int x = supplier.getAsInt();
        System.out.println(STR."Searching \{x}");
        boolean isAvailable = binarySearchExample.searchElement(x, array);
        System.out.println(isAvailable);
    }

    private boolean searchElement(int x, int[] arr) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            var mid = (low + high) / 2;
            var log = STR."""
                    Mid : \{arr[mid]}
                    Low : \{arr[low]}
                    high : \{arr[high]}
                            """;
            System.out.println(log);
            if (arr[mid] == x) {
                return true;
            }
            if (arr[mid] < x) {
                low = mid + 1;
            }
            if (arr[mid] > x) {
                high = mid - 1;
            }
        }
        return false;
    }
}
