package leetcode.arrays.lc_1800_maximum_ascending_subarray_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1800_MaximumAscendingSubarraySum_Approach3}.
 * Problem: Maximum Ascending Subarray Sum - https://leetcode.com/problems/maximum-ascending-subarray-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1800_MaximumAscendingSubarraySum_Approach3Test {

    private final Solution1800_MaximumAscendingSubarraySum_Approach3 solution = new Solution1800_MaximumAscendingSubarraySum_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,20,30,5,10,50]
        // Output: 65
        int[] nums = new int[]{10, 20, 30, 5, 10, 50};
        int expected = 65;

        int actual = solution.maxAscendingSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,20,30,40,50]
        // Output: 150
        int[] nums = new int[]{10, 20, 30, 40, 50};
        int expected = 150;

        int actual = solution.maxAscendingSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [12,17,15,13,10,11,12]
        // Output: 33
        int[] nums = new int[]{12, 17, 15, 13, 10, 11, 12};
        int expected = 33;

        int actual = solution.maxAscendingSum(nums);

        assertEquals(expected, actual);
    }
}
