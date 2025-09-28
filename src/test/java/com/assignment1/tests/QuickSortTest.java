package com.assignment1.tests;

import com.assignment1.sort.QuickSort;
import com.assignment1.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class QuickSortTest {

    @Test
    void testQuickSortRandomAndEdgeCases() {
        int[][] testCases = {
                {}, {5}, {3,3,3,3}, {1,2,3,4}, {4,3,2,1},
                {12, 33, 15, 7, 9, 46, 51, 58, 92, 96, 51, 95, 0, 79, 74, 3, 33, 17, 25, 26}
        };

        for (int[] arr : testCases) {
            int[] expected = arr.clone();
            Arrays.sort(expected);

            Metrics.reset();
            QuickSort.sort(arr);

            assertArrayEquals(expected, arr);
            if (arr.length > 1) {
                assertTrue(Metrics.getMaxDepth() >= 1);
            }
        }
    }
}



