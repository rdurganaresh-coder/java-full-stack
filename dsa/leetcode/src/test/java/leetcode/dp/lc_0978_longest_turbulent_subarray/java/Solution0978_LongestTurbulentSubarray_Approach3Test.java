package leetcode.dp.lc_0978_longest_turbulent_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0978_LongestTurbulentSubarray_Approach3}.
 * Problem: Longest Turbulent Subarray - https://leetcode.com/problems/longest-turbulent-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0978_LongestTurbulentSubarray_Approach3Test {

    private final Solution0978_LongestTurbulentSubarray_Approach3 solution = new Solution0978_LongestTurbulentSubarray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [9,4,2,10,7,8,8,1,9]
        // Output: 5
        int[] arr = new int[]{9, 4, 2, 10, 7, 8, 8, 1, 9};
        int expected = 5;

        int actual = solution.maxTurbulenceSize(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [4,8,12,16]
        // Output: 2
        int[] arr = new int[]{4, 8, 12, 16};
        int expected = 2;

        int actual = solution.maxTurbulenceSize(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [100]
        // Output: 1
        int[] arr = new int[]{100};
        int expected = 1;

        int actual = solution.maxTurbulenceSize(arr);

        assertEquals(expected, actual);
    }
}
