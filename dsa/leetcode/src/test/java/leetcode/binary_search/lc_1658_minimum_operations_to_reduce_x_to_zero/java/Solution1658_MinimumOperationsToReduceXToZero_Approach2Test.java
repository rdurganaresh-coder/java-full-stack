package leetcode.binary_search.lc_1658_minimum_operations_to_reduce_x_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1658_MinimumOperationsToReduceXToZero_Approach2}.
 * Problem: Minimum Operations to Reduce X to Zero - https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1658_MinimumOperationsToReduceXToZero_Approach2Test {

    private final Solution1658_MinimumOperationsToReduceXToZero_Approach2 solution = new Solution1658_MinimumOperationsToReduceXToZero_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,4,2,3], x = 5
        // Output: 2
        int[] nums = new int[]{1, 1, 4, 2, 3};
        int x = 5;
        int expected = 2;

        int actual = solution.minOperations(nums, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,6,7,8,9], x = 4
        // Output: -1
        int[] nums = new int[]{5, 6, 7, 8, 9};
        int x = 4;
        int expected = -1;

        int actual = solution.minOperations(nums, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,20,1,1,3], x = 10
        // Output: 5
        int[] nums = new int[]{3, 2, 20, 1, 1, 3};
        int x = 10;
        int expected = 5;

        int actual = solution.minOperations(nums, x);

        assertEquals(expected, actual);
    }
}
