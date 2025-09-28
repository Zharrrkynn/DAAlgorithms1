package com.assignment1.util;

public class Swap {
    /**
     * Меняет местами два элемента массива.
     */
    public static void swap(int[] arr, int i, int j) {
        if (i != j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
