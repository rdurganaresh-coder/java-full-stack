package leetcode.arrays.lc_1090_largest_values_from_labels.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1090_LargestValuesFromLabels_Approach2}.
 * Problem: Largest Values From Labels - https://leetcode.com/problems/largest-values-from-labels/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1090_LargestValuesFromLabels_Approach2Test {

    private final Solution1090_LargestValuesFromLabels_Approach2 solution = new Solution1090_LargestValuesFromLabels_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1
        // Output: 9
        int[] values = new int[]{5, 4, 3, 2, 1};
        int[] labels = new int[]{1, 1, 2, 2, 3};
        int numWanted = 3;
        int useLimit = 1;
        int expected = 9;

        int actual = solution.largestValsFromLabels(values, labels, numWanted, useLimit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  values = [5,4,3,2,1], labels = [1,3,3,3,2], numWanted = 3, useLimit = 2
        // Output: 12
        int[] values = new int[]{5, 4, 3, 2, 1};
        int[] labels = new int[]{1, 3, 3, 3, 2};
        int numWanted = 3;
        int useLimit = 2;
        int expected = 12;

        int actual = solution.largestValsFromLabels(values, labels, numWanted, useLimit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  values = [9,8,8,7,6], labels = [0,0,0,1,1], numWanted = 3, useLimit = 1
        // Output: 16
        int[] values = new int[]{9, 8, 8, 7, 6};
        int[] labels = new int[]{0, 0, 0, 1, 1};
        int numWanted = 3;
        int useLimit = 1;
        int expected = 16;

        int actual = solution.largestValsFromLabels(values, labels, numWanted, useLimit);

        assertEquals(expected, actual);
    }
}
