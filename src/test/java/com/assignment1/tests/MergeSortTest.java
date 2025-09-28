package com.assignment1.tests;

import com.assignment1.sort.MergeSort;
import com.assignment1.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {

    @Test
    void testMergeSortRandomAndEdgeCases() {
        int[][] testCases = {
                {}, {5}, {3,3,3,3}, {1,2,3,4}, {4,3,2,1},
                {0, 38, 2, 50, 83, 73, 21, 80, 67, 3, 12, 42, 36, 9, 85, 44, 79, 25, 81, 71}
        };

        for (int[] arr : testCases) {
            int[] expected = arr.clone();
            Arrays.sort(expected);

            Metrics.reset();
            MergeSort.sort(arr);

            assertArrayEquals(expected, arr);
            // Проверяем глубину рекурсии, только если массив не пустой
            if (arr.length > 0) {
                assertTrue(Metrics.getMaxDepth() >= 1);
            }
            // Проверка аллокаций только если длина больше cutoff
            if (arr.length > 16) {
                assertEquals(1, Metrics.getAllocations());
            }
        }
    }
}
