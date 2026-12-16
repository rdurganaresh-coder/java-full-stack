package leetcode.two_pointers.lc_3364_minimum_positive_sum_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3364_MinimumPositiveSumSubarray_Approach2}.
 * Problem: Minimum Positive Sum Subarray - https://leetcode.com/problems/minimum-positive-sum-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3364_MinimumPositiveSumSubarray_Approach2Test {

    private final Solution3364_MinimumPositiveSumSubarray_Approach2 solution = new Solution3364_MinimumPositiveSumSubarray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3, -2, 1, 4], l = 2, r = 3
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(3, -2, 1, 4));
        int l = 2;
        int r = 3;
        int expected = 1;

        int actual = solution.minimumSumSubarray(nums, l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-2, 2, -3, 1], l = 2, r = 3
        // Output: -1
        List<Integer> nums = new ArrayList<>(List.of(-2, 2, -3, 1));
        int l = 2;
        int r = 3;
        int expected = -1;

        int actual = solution.minimumSumSubarray(nums, l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1, 2, 3, 4], l = 2, r = 4
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4));
        int l = 2;
        int r = 4;
        int expected = 3;

        int actual = solution.minimumSumSubarray(nums, l, r);

        assertEquals(expected, actual);
    }
}
