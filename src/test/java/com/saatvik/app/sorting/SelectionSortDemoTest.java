package com.saatvik.app.sorting;

import junit.framework.TestCase;

public class SelectionSortDemoTest extends TestCase {


    @Override
    protected void runTest() throws Throwable {
        super.runTest();
        SelectionSortDemo sortDemo = new SelectionSortDemo();
        int[] sortedArray = sortDemo.sortUsingOneLoop(1, 3, 4, 6, 7, 8, 9, 1, 4, 6);
        System.out.println(sortedArray);
    }
}