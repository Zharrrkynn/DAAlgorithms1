package com.assignment1.sort;

import com.assignment1.util.Metrics;

public class MergeSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] arr) {
        Metrics.reset();
        Metrics.startTimer();
        Metrics.enterRecursion();

        int[] aux = new int[arr.length];
        sort(arr, aux, 0, arr.length - 1);

        Metrics.exitRecursion();
        Metrics.stopTimer();
    }

    private static void sort(int[] arr, int[] aux, int left, int right) {
        if (right - left < CUTOFF) {
            insertionSort(arr, left, right);
            return;
        }

        int mid = (left + right) / 2;
        sort(arr, aux, left, mid);
        sort(arr, aux, mid + 1, right);
        merge(arr, aux, left, mid, right);
    }

    private static void merge(int[] arr, int[] aux, int left, int mid, int right) {
        Metrics.incAllocations();
        System.arraycopy(arr, left, aux, left, right - left + 1);

        int i = left, j = mid + 1;
        for (int k = left; k <= right; k++) {
            if (i > mid) arr[k] = aux[j++];
            else if (j > right) arr[k] = aux[i++];
            else {
                Metrics.incComparisons();
                if (aux[i] <= aux[j]) arr[k] = aux[i++];
                else arr[k] = aux[j++];
            }
        }
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > key) {
                Metrics.incComparisons();
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
