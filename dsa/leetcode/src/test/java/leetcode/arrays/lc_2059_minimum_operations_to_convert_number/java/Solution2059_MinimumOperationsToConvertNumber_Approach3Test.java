package leetcode.arrays.lc_2059_minimum_operations_to_convert_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2059_MinimumOperationsToConvertNumber_Approach3}.
 * Problem: Minimum Operations to Convert Number - https://leetcode.com/problems/minimum-operations-to-convert-number/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2059_MinimumOperationsToConvertNumber_Approach3Test {

    private final Solution2059_MinimumOperationsToConvertNumber_Approach3 solution = new Solution2059_MinimumOperationsToConvertNumber_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,12], start = 2, goal = 12
        // Output: 2
        int[] nums = new int[]{2, 4, 12};
        int start = 2;
        int goal = 12;
        int expected = 2;

        int actual = solution.minimumOperations(nums, start, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,5,7], start = 0, goal = -4
        // Output: 2
        int[] nums = new int[]{3, 5, 7};
        int start = 0;
        int goal = -4;
        int expected = 2;

        int actual = solution.minimumOperations(nums, start, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,8,16], start = 0, goal = 1
        // Output: -1
        int[] nums = new int[]{2, 8, 16};
        int start = 0;
        int goal = 1;
        int expected = -1;

        int actual = solution.minimumOperations(nums, start, goal);

        assertEquals(expected, actual);
    }
}
