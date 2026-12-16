package leetcode.dp.lc_3444_minimum_increments_for_target_multiples_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3}.
 * Problem: Minimum Increments for Target Multiples in an Array - https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3Test {

    private final Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3 solution = new Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], target = [4]
        // Output: 1
        int[] nums = new int[]{1, 2, 3};
        int[] target = new int[]{4};
        int expected = 1;

        int actual = solution.minimumIncrements(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [8,4], target = [10,5]
        // Output: 2
        int[] nums = new int[]{8, 4};
        int[] target = new int[]{10, 5};
        int expected = 2;

        int actual = solution.minimumIncrements(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,9,10], target = [7]
        // Output: 0
        int[] nums = new int[]{7, 9, 10};
        int[] target = new int[]{7};
        int expected = 0;

        int actual = solution.minimumIncrements(nums, target);

        assertEquals(expected, actual);
    }
}
