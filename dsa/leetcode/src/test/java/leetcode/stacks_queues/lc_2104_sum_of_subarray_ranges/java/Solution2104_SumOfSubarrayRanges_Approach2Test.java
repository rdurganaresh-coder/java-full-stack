package leetcode.stacks_queues.lc_2104_sum_of_subarray_ranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2104_SumOfSubarrayRanges_Approach2}.
 * Problem: Sum of Subarray Ranges - https://leetcode.com/problems/sum-of-subarray-ranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2104_SumOfSubarrayRanges_Approach2Test {

    private final Solution2104_SumOfSubarrayRanges_Approach2 solution = new Solution2104_SumOfSubarrayRanges_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 4
        int[] nums = new int[]{1, 2, 3};
        long expected = 4L;

        long actual = solution.subArrayRanges(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,3]
        // Output: 4
        int[] nums = new int[]{1, 3, 3};
        long expected = 4L;

        long actual = solution.subArrayRanges(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,-2,-3,4,1]
        // Output: 59
        int[] nums = new int[]{4, -2, -3, 4, 1};
        long expected = 59L;

        long actual = solution.subArrayRanges(nums);

        assertEquals(expected, actual);
    }
}
