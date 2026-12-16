package leetcode.math_bits.lc_3326_minimum_division_operations_to_make_array_non_decreasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing}.
 * Problem: Minimum Division Operations to Make Array Non Decreasing - https://leetcode.com/problems/minimum-division-operations-to-make-array-non-decreasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasingTest {

    private final Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing solution = new Solution3326_MinimumDivisionOperationsToMakeArrayNonDecreasing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [25,7]
        // Output: 1
        int[] nums = new int[]{25, 7};
        int expected = 1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,7,6]
        // Output: -1
        int[] nums = new int[]{7, 7, 6};
        int expected = -1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1, 1};
        int expected = 0;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
