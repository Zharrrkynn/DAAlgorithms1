package com.assignment1.geometry;

import com.assignment1.util.Metrics;

import java.util.Arrays;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class ClosestPair {

    // --- Публичный метод ---
    public static double closestPair(Point[] points) {
        if (points == null || points.length < 2) return 0.0;

        Point[] px = points.clone();
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));
        Point[] py = px.clone();
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y));

        return closestPairRecursive(px, py);
    }

    // --- Рекурсивный метод с безопасной глубиной ---
    private static double closestPairRecursive(Point[] px, Point[] py) {
        Metrics.enterRecursion(); // начинаем рекурсию
        int n = px.length;

        if (n <= 3) {
            double result = bruteForce(px);
            Metrics.exitRecursion(); // заканчиваем рекурсию
            return result;
        }

        int mid = n / 2;
        Point midPoint = px[mid];

        Point[] Qx = Arrays.copyOfRange(px, 0, mid);
        Point[] Rx = Arrays.copyOfRange(px, mid, n);

        // Разделяем py на Qy и Ry
        List<Point> QyList = new ArrayList<>();
        List<Point> RyList = new ArrayList<>();
        double midX = midPoint.x;
        for (Point p : py) {
            if (p.x <= midX) QyList.add(p);
            else RyList.add(p);
        }
        Point[] Qy = QyList.toArray(new Point[0]);
        Point[] Ry = RyList.toArray(new Point[0]);

        double dLeft = closestPairRecursive(Qx, Qy);
        double dRight = closestPairRecursive(Rx, Ry);

        double d = Math.min(dLeft, dRight);

        // Проверка полосы
        Point[] strip = Arrays.stream(py)
                .filter(p -> Math.abs(p.x - midX) < d)
                .toArray(Point[]::new);

        double result = Math.min(d, stripClosest(strip, d));
        Metrics.exitRecursion(); // заканчиваем рекурсию
        return result;
    }

    // --- Проверка полосы ---
    private static double stripClosest(Point[] strip, double d) {
        double min = d;
        int n = strip.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n && (strip[j].y - strip[i].y) < min; j++) {
                double dist = strip[i].distance(strip[j]);
                Metrics.incComparisons();
                if (dist < min) {
                    min = dist;
                }
            }
        }
        return min;
    }

    // --- Brute-force ---
    private static double bruteForce(Point[] points) {
        double min = Double.MAX_VALUE;
        int n = points.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dist = points[i].distance(points[j]);
                Metrics.incComparisons();
                if (dist < min) {
                    min = dist;
                }
            }
        }
        return min;
    }
}
