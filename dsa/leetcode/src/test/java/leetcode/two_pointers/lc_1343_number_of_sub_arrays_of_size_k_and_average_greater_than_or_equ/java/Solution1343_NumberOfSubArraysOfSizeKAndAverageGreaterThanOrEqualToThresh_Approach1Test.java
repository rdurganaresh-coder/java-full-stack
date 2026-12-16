package leetcode.two_pointers.lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1}.
 * Problem: Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold - https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1Test {

    private final Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1 solution = new Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,2,2,2,5,5,5,8], k = 3, threshold = 4
        // Output: 3
        int[] arr = new int[]{2, 2, 2, 2, 5, 5, 5, 8};
        int k = 3;
        int threshold = 4;
        int expected = 3;

        int actual = solution.numOfSubarrays(arr, k, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [11,13,17,23,29,31,7,5,2,3], k = 3, threshold = 5
        // Output: 6
        int[] arr = new int[]{11, 13, 17, 23, 29, 31, 7, 5, 2, 3};
        int k = 3;
        int threshold = 5;
        int expected = 6;

        int actual = solution.numOfSubarrays(arr, k, threshold);

        assertEquals(expected, actual);
    }
}
