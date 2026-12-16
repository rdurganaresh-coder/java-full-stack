package leetcode.arrays.lc_2256_minimum_average_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2256_MinimumAverageDifference_Approach3}.
 * Problem: Minimum Average Difference - https://leetcode.com/problems/minimum-average-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2256_MinimumAverageDifference_Approach3Test {

    private final Solution2256_MinimumAverageDifference_Approach3 solution = new Solution2256_MinimumAverageDifference_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,3,9,5,3]
        // Output: 3
        int[] nums = new int[]{2, 5, 3, 9, 5, 3};
        int expected = 3;

        int actual = solution.minimumAverageDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0]
        // Output: 0
        int[] nums = new int[]{0};
        int expected = 0;

        int actual = solution.minimumAverageDifference(nums);

        assertEquals(expected, actual);
    }
}
