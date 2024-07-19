package com.saatvik.app.sorting;

import java.util.Arrays;

public class SelectionSortDemo {
    public static void main(String[] args) {

        int[] arr = {1,4,10,5,7,8,9};
        SelectionSortDemo obj = new SelectionSortDemo();
        int[] sortedArray = obj.sortUsingOneLoop(arr);

        System.out.println(Arrays.toString(sortedArray));

        sortUsingTwoLoop(arr);
        System.out.println(Arrays.toString(arr));
    }



    /**
     * This method will sort given int array
     * will not return anything
     * @param  arr - integer array which will sort by asc
     * @return arr - sorted array
     * **/
    public  int[] sortUsingOneLoop(int... arr) {
        int count=0;
        int start=0;
        int end= arr.length-1;
        // checking whether start position is less than end position.
        while (start<end){
            //start position element is greater than end position element
            if (arr[start]> arr[end]){
                // if true just swap between start and end position elements.
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                // decrement the end position
                end--;
                // reset start position so that it will compare again with latest end position element.
                start=0;
            }
            // increment start counter
            start++;
            // this count is just for loop counting.
            count++;
        }
        //printing loop count here.
        System.out.println(count);
        return arr;
    }

    private static void sortUsingTwoLoop(int[] arr) {
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i]> arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
                count++;
            }
        }
        System.out.println(count);
    }
}
