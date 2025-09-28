package com.assignment1.util;

public class Partition {
    /**
     * Разделение массива вокруг pivotIndex.
     * Возвращает новый индекс пивота.
     */
    public static int partition(int[] arr, int left, int right, int pivotIndex) {
        int pivotValue = arr[pivotIndex];

        // перемещаем pivot в конец
        Swap.swap(arr, pivotIndex, right);
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            if (arr[i] < pivotValue) {
                Swap.swap(arr, storeIndex, i);
                storeIndex++;
            }
        }

        // перемещаем pivot на место
        Swap.swap(arr, storeIndex, right);
        return storeIndex;
    }
}
