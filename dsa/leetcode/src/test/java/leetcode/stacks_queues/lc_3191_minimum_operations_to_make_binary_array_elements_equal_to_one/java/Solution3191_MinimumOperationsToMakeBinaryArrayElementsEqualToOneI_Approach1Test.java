package leetcode.stacks_queues.lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1}.
 * Problem: Minimum Operations to Make Binary Array Elements Equal to One I - https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1Test {

    private final Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1 solution = new Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,1,1,0,0]
        // Output: 3
        int[] nums = new int[]{0, 1, 1, 1, 0, 0};
        int expected = 3;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,1,1]
        // Output: -1
        int[] nums = new int[]{0, 1, 1, 1};
        int expected = -1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
