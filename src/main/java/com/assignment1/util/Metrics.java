package com.assignment1.util;

public class Metrics {
    private static long comparisons = 0;
    private static long allocations = 0;
    private static int currentDepth = 0;
    private static int maxDepth = 0;
    private static long startTime = 0;
    private static long elapsedTime = 0;

    public static void incComparisons() { comparisons++; }
    public static void incComparisons(long c) { comparisons += c; }
    public static void incAllocations() { allocations++; }

    public static void enterRecursion() {
        currentDepth++;
        if (currentDepth > maxDepth) maxDepth = currentDepth;
    }
    public static void exitRecursion() { currentDepth--; }

    public static void startTimer() { startTime = System.nanoTime(); }
    public static void stopTimer() { elapsedTime = System.nanoTime() - startTime; }

    public static void reset() {
        comparisons = 0;
        allocations = 0;
        currentDepth = 0;
        maxDepth = 0;
        elapsedTime = 0;
    }

    public static long getComparisons() { return comparisons; }
    public static long getAllocations() { return allocations; }
    public static int getMaxDepth() { return maxDepth; }
    public static long getElapsedTime() { return elapsedTime; }

    public static String report() {
        return String.format("time=%d ns, depth=%d, comparisons=%d, allocations=%d",
                elapsedTime, maxDepth, comparisons, allocations);
    }
}
