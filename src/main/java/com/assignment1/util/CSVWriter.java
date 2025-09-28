package com.assignment1.util;

import java.io.FileWriter;
import java.io.IOException;

public class CSVWriter {
    private FileWriter writer;

    public CSVWriter(String filename) throws IOException {
        writer = new FileWriter(filename);
        writer.append("algorithm,n,time_ns,max_depth,comparisons,allocations\n");
    }

    public void write(String algorithm, int n) throws IOException {
        writer.append(String.format("%s,%d,%d,%d,%d,%d\n",
                algorithm,
                n,
                Metrics.getElapsedTime(),
                Metrics.getMaxDepth(),
                Metrics.getComparisons(),
                Metrics.getAllocations()));
    }

    public void close() throws IOException {
        writer.flush();
        writer.close();
    }
}
