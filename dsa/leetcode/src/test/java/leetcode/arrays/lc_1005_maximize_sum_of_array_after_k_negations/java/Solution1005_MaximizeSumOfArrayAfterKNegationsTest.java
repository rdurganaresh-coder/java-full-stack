package leetcode.arrays.lc_1005_maximize_sum_of_array_after_k_negations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1005_MaximizeSumOfArrayAfterKNegations}.
 * Problem: Maximize Sum Of Array After K Negations - https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1005_MaximizeSumOfArrayAfterKNegationsTest {

    private final Solution1005_MaximizeSumOfArrayAfterKNegations solution = new Solution1005_MaximizeSumOfArrayAfterKNegations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,3], k = 1
        // Output: 5
        int[] nums = new int[]{4, 2, 3};
        int k = 1;
        int expected = 5;

        int actual = solution.largestSumAfterKNegations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,-1,0,2], k = 3
        // Output: 6
        int[] nums = new int[]{3, -1, 0, 2};
        int k = 3;
        int expected = 6;

        int actual = solution.largestSumAfterKNegations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,-3,-1,5,-4], k = 2
        // Output: 13
        int[] nums = new int[]{2, -3, -1, 5, -4};
        int k = 2;
        int expected = 13;

        int actual = solution.largestSumAfterKNegations(nums, k);

        assertEquals(expected, actual);
    }
}
