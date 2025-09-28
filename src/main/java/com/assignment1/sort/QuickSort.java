package com.assignment1.sort;

import com.assignment1.util.Metrics;
import com.assignment1.util.Partition;
import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

    public static void sort(int[] arr) {
        Metrics.reset();
        Metrics.startTimer();
        sort(arr, 0, arr.length - 1);
        Metrics.stopTimer();
    }

    private static void sort(int[] arr, int left, int right) {
        while (left < right) {
            Metrics.enterRecursion();
            int pivotIndex = left + rand.nextInt(right - left + 1);
            int newPivot = Partition.partition(arr, left, right, pivotIndex);

            if (newPivot - left < right - newPivot) {
                sort(arr, left, newPivot - 1);
                left = newPivot + 1;
            } else {
                sort(arr, newPivot + 1, right);
                right = newPivot - 1;
            }
            Metrics.exitRecursion();
        }
    }
}
