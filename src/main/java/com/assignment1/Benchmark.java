package com.assignment1;

import com.assignment1.sort.MergeSort;
import com.assignment1.sort.QuickSort;
import com.assignment1.sort.Select;
import com.assignment1.geometry.ClosestPair;
import com.assignment1.geometry.Point;
import com.assignment1.util.Metrics;
import com.assignment1.util.MetricsCSV;

import java.util.Random;

public class Benchmark {

    private static final Random rand = new Random();

    public static void main(String[] args) {
        // Создать CSV с заголовком
        MetricsCSV.initCSV();

        // Размеры тестовых входов
        int[] sizes = {10, 50, 100, 500, 1000, 2000, 5000};

        for (int n : sizes) {
            benchmarkMergeSort(n);
            benchmarkQuickSort(n);
            benchmarkSelect(n);
            benchmarkClosestPair(n);
        }

        System.out.println("Benchmark finished. Check metrics.csv");
    }

    private static void benchmarkMergeSort(int n) {
        int[] arr = randIntArray(n, 0, 10000);

        Metrics.reset();
        Metrics.startTimer();
        MergeSort.sort(arr);
        Metrics.stopTimer();

        MetricsCSV.write("MergeSort", n);
    }

    private static void benchmarkQuickSort(int n) {
        int[] arr = randIntArray(n, 0, 10000);

        Metrics.reset();
        Metrics.startTimer();
        QuickSort.sort(arr);
        Metrics.stopTimer();

        MetricsCSV.write("QuickSort", n);
    }

    private static void benchmarkSelect(int n) {
        int[] arr = randIntArray(n, 0, 10000);
        int k = n / 2;

        Metrics.reset();
        Metrics.startTimer();
        Select.select(arr, k);
        Metrics.stopTimer();

        MetricsCSV.write("Select", n);
    }

    private static void benchmarkClosestPair(int n) {
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(rand.nextDouble() * 10000, rand.nextDouble() * 10000);
        }

        Metrics.reset();
        Metrics.startTimer();
        ClosestPair.closestPair(points);
        Metrics.stopTimer();

        MetricsCSV.write("ClosestPair", n);
    }

    private static int[] randIntArray(int n, int min, int max) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(max - min + 1) + min;
        }
        return arr;
    }
}
