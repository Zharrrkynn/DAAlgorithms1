package com.assignment1.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class MetricsCSV {

    private static final String FILE_NAME = "metrics.csv";
    private static boolean headerWritten = false;

    // --- Инициализация CSV с заголовком ---
    public static void initCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            pw.println("Algorithm,Size,Time_ns,RecursionDepth,Comparisons,Allocations");
            headerWritten = true;
        } catch (IOException e) {
            System.err.println("Error initializing CSV: " + e.getMessage());
        }
    }

    // --- Запись одной строки в CSV ---
    public static void write(String algorithm, int size) {
        if (!headerWritten) {
            initCSV();
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            pw.printf("%s,%d,%d,%d,%d,%d%n",
                    algorithm,
                    size,
                    Metrics.getElapsedTime(),
                    Metrics.getMaxDepth(),
                    Metrics.getComparisons(),
                    Metrics.getAllocations());
        } catch (IOException e) {
            System.err.println("Error writing to CSV: " + e.getMessage());
        }
    }
}
