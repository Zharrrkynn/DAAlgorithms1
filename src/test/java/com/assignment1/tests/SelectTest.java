package com.assignment1.tests;

import com.assignment1.sort.Select;
import com.assignment1.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SelectTest {

    private final Random rand = new Random();

    @Test
    void testSelectRandomTrials() {
        for (int trial = 0; trial < 100; trial++) {
            int n = rand.nextInt(50) + 1;
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = rand.nextInt(100);

            int k = rand.nextInt(n);
            int[] sorted = arr.clone();
            Arrays.sort(sorted);

            Metrics.reset();
            int result = Select.select(arr, k);
            assertEquals(sorted[k], result);
        }
    }
}
