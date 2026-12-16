package leetcode.arrays.lc_1122_relative_sort_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1122_RelativeSortArray_Approach3}.
 * Problem: Relative Sort Array - https://leetcode.com/problems/relative-sort-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1122_RelativeSortArray_Approach3Test {

    private final Solution1122_RelativeSortArray_Approach3 solution = new Solution1122_RelativeSortArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
        // Output: [2,2,2,1,4,3,3,9,6,7,19]
        int[] arr1 = new int[]{2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19};
        int[] arr2 = new int[]{2, 1, 4, 3, 9, 6};
        int[] expected = new int[]{2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19};

        int[] actual = solution.relativeSortArray(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
        // Output: [22,28,8,6,17,44]
        int[] arr1 = new int[]{28, 6, 22, 8, 44, 17};
        int[] arr2 = new int[]{22, 28, 8, 6};
        int[] expected = new int[]{22, 28, 8, 6, 17, 44};

        int[] actual = solution.relativeSortArray(arr1, arr2);

        assertArrayEquals(expected, actual);
    }
}
