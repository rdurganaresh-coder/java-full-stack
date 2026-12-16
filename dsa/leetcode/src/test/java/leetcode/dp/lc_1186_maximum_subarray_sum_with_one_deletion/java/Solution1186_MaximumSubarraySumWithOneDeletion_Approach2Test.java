package leetcode.dp.lc_1186_maximum_subarray_sum_with_one_deletion.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1186_MaximumSubarraySumWithOneDeletion_Approach2}.
 * Problem: Maximum Subarray Sum with One Deletion - https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1186_MaximumSubarraySumWithOneDeletion_Approach2Test {

    private final Solution1186_MaximumSubarraySumWithOneDeletion_Approach2 solution = new Solution1186_MaximumSubarraySumWithOneDeletion_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,-2,0,3]
        // Output: 4
        int[] arr = new int[]{1, -2, 0, 3};
        int expected = 4;

        int actual = solution.maximumSum(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,-2,-2,3]
        // Output: 3
        int[] arr = new int[]{1, -2, -2, 3};
        int expected = 3;

        int actual = solution.maximumSum(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [-1,-1,-1,-1]
        // Output: -1
        int[] arr = new int[]{-1, -1, -1, -1};
        int expected = -1;

        int actual = solution.maximumSum(arr);

        assertEquals(expected, actual);
    }
}
