package leetcode.stacks_queues.lc_3542_minimum_operations_to_convert_all_elements_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3}.
 * Problem: Minimum Operations to Convert All Elements to Zero - https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3Test {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,2]
        // Output: 1
        int[] nums = new int[]{0, 2};
        int expected = 1;

        int actual = Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,2,1]
        // Output: 3
        int[] nums = new int[]{3, 1, 2, 1};
        int expected = 3;

        int actual = Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,1,2,1,2]
        // Output: 4
        int[] nums = new int[]{1, 2, 1, 2, 1, 2};
        int expected = 4;

        int actual = Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.minOperations(nums);

        assertEquals(expected, actual);
    }
}
