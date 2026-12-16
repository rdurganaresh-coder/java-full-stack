package leetcode.dp.lc_3192_minimum_operations_to_make_binary_array_elements_equal_to_one.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_Approach1}.
 * Problem: Minimum Operations to Make Binary Array Elements Equal to One II - https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_Approach1Test {

    private final Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_Approach1 solution = new Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,1,0,1]
        // Output: 4
        int[] nums = new int[]{0, 1, 1, 0, 1};
        int expected = 4;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0,0,0]
        // Output: 1
        int[] nums = new int[]{1, 0, 0, 0};
        int expected = 1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
