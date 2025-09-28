package  com.assignment1.cli;

import com.assignment1.sort.MergeSort;
import com.assignment1.sort.QuickSort;
import com.assignment1.sort.Select;
import com.assignment1.geometry.ClosestPair;
import com.assignment1.geometry.Point;
import com.assignment1.util.Metrics;

import java.util.Arrays;
import java.util.Random;

public class Runner {
    public static void main(String[] args) {
        Random rnd = new Random();

        // --- MergeSort ---
        int[] arr1 = rnd.ints(20, 0, 100).toArray();
        System.out.println("Original (MergeSort): " + Arrays.toString(arr1));
        Metrics.reset(); Metrics.startTimer();
        MergeSort.sort(arr1);
        Metrics.stopTimer();
        System.out.println("Sorted   (MergeSort): " + Arrays.toString(arr1));
        System.out.println("Metrics  (MergeSort): " + Metrics.report());

        // --- QuickSort ---
        int[] arr2 = rnd.ints(20, 0, 100).toArray();
        System.out.println("\nOriginal (QuickSort): " + Arrays.toString(arr2));
        Metrics.reset(); Metrics.startTimer();
        QuickSort.sort(arr2);
        Metrics.stopTimer();
        System.out.println("Sorted   (QuickSort): " + Arrays.toString(arr2));
        System.out.println("Metrics  (QuickSort): " + Metrics.report());

        // --- Select (median) ---
        int[] arr3 = rnd.ints(20, 0, 100).toArray();
        int k = arr3.length / 2;
        Metrics.reset(); Metrics.startTimer();
        int kth = Select.select(arr3, k);
        Metrics.stopTimer();
        int[] copy = Arrays.copyOf(arr3, arr3.length); Arrays.sort(copy);
        System.out.println("\nOriginal (Select): " + Arrays.toString(arr3));
        System.out.println("k = " + k + ", Select result = " + kth + ", True = " + copy[k]);
        System.out.println("Metrics (Select): " + Metrics.report());

        // --- Closest Pair ---
        Point[] points = new Point[10];
        for (int i = 0; i < points.length; i++) {
            points[i] = new Point(rnd.nextDouble() * 100, rnd.nextDouble() * 100);
        }
        Metrics.reset(); Metrics.startTimer();
        double dist = ClosestPair.closestPair(points);
        Metrics.stopTimer();
        System.out.println("\nPoints (ClosestPair): " + Arrays.toString(points));
        System.out.println("Closest distance = " + dist);
        System.out.println("Metrics (ClosestPair): " + Metrics.report());
    }
}
