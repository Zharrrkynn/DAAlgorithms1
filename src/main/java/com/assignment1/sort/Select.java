package com.assignment1.sort;

import com.assignment1.util.Metrics;
import com.assignment1.util.Partition;
import com.assignment1.util.Swap;

public class Select {
    public static int select(int[] arr, int k) {
        Metrics.reset();
        Metrics.startTimer();
        int result = select(arr, 0, arr.length - 1, k);
        Metrics.stopTimer();
        return result;
    }

    private static int select(int[] arr, int left, int right, int k) {
        while (true) {
            if (left == right) return arr[left];
            int pivotIndex = medianOfMedians(arr, left, right);
            int pivotNew = Partition.partition(arr, left, right, pivotIndex);
            if (k == pivotNew) return arr[k];
            else if (k < pivotNew) right = pivotNew - 1;
            else left = pivotNew + 1;
        }
    }

    private static int medianOfMedians(int[] arr, int left, int right) {
        int n = right - left + 1;
        if (n < 5) return partition5(arr, left, right);

        int numMedians = (int) Math.ceil((double) n / 5);
        for (int i = 0; i < numMedians; i++) {
            int subLeft = left + i * 5;
            int subRight = Math.min(subLeft + 4, right);
            int median5 = partition5(arr, subLeft, subRight);
            Swap.swap(arr, left + i, median5);
        }

        // ⚡ ВОЗВРАЩАЕМ ИНДЕКС, а не значение!
        int mid = left + numMedians / 2;
        return selectIndex(arr, left, left + numMedians - 1, mid);
    }

    // Вспомогательная версия select, которая возвращает индекс
    private static int selectIndex(int[] arr, int left, int right, int k) {
        while (true) {
            if (left == right) return left;
            int pivotIndex = partition5(arr, left, right);
            int pivotNew = Partition.partition(arr, left, right, pivotIndex);
            if (k == pivotNew) return k;
            else if (k < pivotNew) right = pivotNew - 1;
            else left = pivotNew + 1;
        }
    }

    private static int partition5(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return (left + right) / 2;
    }
}
