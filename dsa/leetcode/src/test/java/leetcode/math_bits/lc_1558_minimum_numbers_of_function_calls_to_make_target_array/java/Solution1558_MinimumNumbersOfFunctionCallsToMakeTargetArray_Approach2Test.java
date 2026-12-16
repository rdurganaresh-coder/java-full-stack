package leetcode.math_bits.lc_1558_minimum_numbers_of_function_calls_to_make_target_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2}.
 * Problem: Minimum Numbers of Function Calls to Make Target Array - https://leetcode.com/problems/minimum-numbers-of-function-calls-to-make-target-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2Test {

    private final Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2 solution = new Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5]
        // Output: 5
        int[] nums = new int[]{1, 5};
        int expected = 5;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2]
        // Output: 3
        int[] nums = new int[]{2, 2};
        int expected = 3;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,2,5]
        // Output: 6
        int[] nums = new int[]{4, 2, 5};
        int expected = 6;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
