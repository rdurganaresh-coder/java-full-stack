package leetcode.dp.lc_1524_number_of_sub_arrays_with_odd_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1524_NumberOfSubArraysWithOddSum_Approach1}.
 * Problem: Number of Sub-arrays With Odd Sum - https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1524_NumberOfSubArraysWithOddSum_Approach1Test {

    private final Solution1524_NumberOfSubArraysWithOddSum_Approach1 solution = new Solution1524_NumberOfSubArraysWithOddSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,3,5]
        // Output: 4
        int[] arr = new int[]{1, 3, 5};
        int expected = 4;

        int actual = solution.numOfSubarrays(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,4,6]
        // Output: 0
        int[] arr = new int[]{2, 4, 6};
        int expected = 0;

        int actual = solution.numOfSubarrays(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,3,4,5,6,7]
        // Output: 16
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7};
        int expected = 16;

        int actual = solution.numOfSubarrays(arr);

        assertEquals(expected, actual);
    }
}
