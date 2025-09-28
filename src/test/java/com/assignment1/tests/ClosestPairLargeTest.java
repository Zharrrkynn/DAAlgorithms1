package com.assignment1.tests;

import com.assignment1.geometry.ClosestPair;
import com.assignment1.geometry.Point;
import com.assignment1.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ClosestPairLargeTest {

    private final Random rand = new Random();

    @Test
    void testClosestPairLargeArray() {
        int n = 5000;
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(rand.nextInt(10000), rand.nextInt(10000));
        }

        Metrics.reset();
        double closest = ClosestPair.closestPair(points);

        assertTrue(closest >= 0, "ClosestPair distance must be non-negative");
        assertFalse(Double.isNaN(closest), "ClosestPair distance must be a number");

        System.out.println("Large ClosestPair: n=" + n + ", closest=" + closest +
                ", depth=" + Metrics.getMaxDepth() +
                ", comparisons=" + Metrics.getComparisons() +
                ", allocations=" + Metrics.getAllocations());
    }
}
