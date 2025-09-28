package com.assignment1;

import com.assignment1.sort.*;
import com.assignment1.geometry.*;
import com.assignment1.util.Metrics;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();

        // --- MergeSort ---
        int[] arr1 = rand.ints(20, 0, 100).toArray();
        System.out.println("Original (MergeSort): " + Arrays.toString(arr1));
        MergeSort.sort(arr1);
        System.out.println("Sorted   (MergeSort): " + Arrays.toString(arr1));
        System.out.println("Metrics  (MergeSort): " + Metrics.report() + "\n");

        // --- QuickSort ---
        int[] arr2 = rand.ints(20, 0, 100).toArray();
        System.out.println("Original (QuickSort): " + Arrays.toString(arr2));
        QuickSort.sort(arr2);
        System.out.println("Sorted   (QuickSort): " + Arrays.toString(arr2));
        System.out.println("Metrics  (QuickSort): " + Metrics.report() + "\n");

        // --- Select ---
        int[] arr3 = rand.ints(20, 0, 100).toArray();
        int k = 10;
        System.out.println("Original (Select): " + Arrays.toString(arr3));
        int result = Select.select(arr3, k);
        int[] sorted3 = arr3.clone();
        Arrays.sort(sorted3);
        System.out.println("k = " + k + ", Select result = " + result + ", True = " + sorted3[k]);
        System.out.println("Metrics (Select): " + Metrics.report() + "\n");

        // --- Closest Pair ---
        Point[] pts = new Point[10];
        for (int i = 0; i < pts.length; i++) {
            pts[i] = new Point(rand.nextDouble() * 100, rand.nextDouble() * 100);
        }
        System.out.println("Points (ClosestPair):");
        for (Point p : pts) System.out.print(p + " ");
        System.out.println();
        double minDist = ClosestPair.closestPair(pts);
        System.out.println("Closest distance = " + minDist);
        System.out.println("Metrics (ClosestPair): " + Metrics.report());
    }
}
