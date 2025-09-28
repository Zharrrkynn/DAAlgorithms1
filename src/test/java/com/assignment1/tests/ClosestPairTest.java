package com.assignment1.tests;

import com.assignment1.geometry.ClosestPair;
import com.assignment1.geometry.Point;
import com.assignment1.util.Metrics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

public class ClosestPairTest {

    private final Random rand = new Random();

    @Test
    public void testClosestPairSmallRandom() {
        int n = 10;
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(rand.nextDouble() * 100, rand.nextDouble() * 100);
        }

        Metrics.reset();
        double result = ClosestPair.closestPair(points);
        assertTrue(result >= 0.0, "Distance must be non-negative");
        assertTrue(Metrics.getComparisons() > 0, "Comparisons should be counted");
    }

    @Test
    public void testClosestPairSinglePoint() {
        Point[] points = { new Point(0,0) };
        double result = ClosestPair.closestPair(points);
        assertEquals(0.0, result, "Single point should return distance 0");
    }

    @Test
    public void testClosestPairTwoPoints() {
        Point[] points = { new Point(0,0), new Point(3,4) };
        double result = ClosestPair.closestPair(points);
        assertEquals(5.0, result, "Distance between (0,0) and (3,4) is 5");
    }

    @Test
    public void testClosestPairBruteForceMatch() {
        int n = 20;
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(rand.nextDouble() * 50, rand.nextDouble() * 50);
        }

        double bruteForceMin = bruteForce(points);
        double dcMin = ClosestPair.closestPair(points);
        assertEquals(bruteForceMin, dcMin, 1e-6, "Divide-and-conquer must match brute-force");
    }

    // --- вспомогательный метод для проверки ---
    private double bruteForce(Point[] points) {
        double min = Double.MAX_VALUE;
        int n = points.length;
        if (n < 2) return 0.0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dist = points[i].distance(points[j]);
                if (dist < min) min = dist;
            }
        }
        return min;
    }
}
