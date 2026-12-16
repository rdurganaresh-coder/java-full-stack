package leetcode.binary_search.lc_1508_range_sum_of_sorted_subarray_sums.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1508_RangeSumOfSortedSubarraySums_Approach3}.
 * Problem: Range Sum of Sorted Subarray Sums - https://leetcode.com/problems/range-sum-of-sorted-subarray-sums/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1508_RangeSumOfSortedSubarraySums_Approach3Test {

    private final Solution1508_RangeSumOfSortedSubarraySums_Approach3 solution = new Solution1508_RangeSumOfSortedSubarraySums_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4], n = 4, left = 1, right = 5
        // Output: 13
        int[] nums = new int[]{1, 2, 3, 4};
        int n = 4;
        int left = 1;
        int right = 5;
        int expected = 13;

        int actual = solution.rangeSum(nums, n, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4], n = 4, left = 3, right = 4
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 4};
        int n = 4;
        int left = 3;
        int right = 4;
        int expected = 6;

        int actual = solution.rangeSum(nums, n, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4], n = 4, left = 1, right = 10
        // Output: 50
        int[] nums = new int[]{1, 2, 3, 4};
        int n = 4;
        int left = 1;
        int right = 10;
        int expected = 50;

        int actual = solution.rangeSum(nums, n, left, right);

        assertEquals(expected, actual);
    }
}
