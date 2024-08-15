package com.saatvik.app.sorting;

import junit.framework.TestCase;
import junit.framework.TestResult;

import java.util.*;

public class SelectionSortDemoTest extends TestCase {


    @Override
    protected void runTest() throws Throwable {
        super.runTest();
        SelectionSortDemo sortDemo = new SelectionSortDemo();
        int[] sortedArray = sortDemo.sortUsingOneLoop(1, 3, 4, 6, 7, 8, 9, 1, 4, 6);
        System.out.println(Arrays.toString(sortedArray));
    }

    @Override
    public TestResult run() {
        return super.run();
    }

    public void testList(){
        List<String> peekResult = new ArrayList<>();
        TreeSet<String> treeSet = new TreeSet<>(Arrays.asList("CCC", "BBB", "AAA", "DDD", "KKK"));

        Optional<String> s = treeSet.stream()
                .peek(peekResult::add)
                .sorted()
                .findFirst();

        System.out.println(s);
        assertEquals(List.of("AAA"), peekResult);
    }
}