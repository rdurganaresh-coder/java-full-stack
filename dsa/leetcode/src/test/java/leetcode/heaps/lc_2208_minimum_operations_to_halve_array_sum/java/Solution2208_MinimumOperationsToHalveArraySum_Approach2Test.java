package leetcode.heaps.lc_2208_minimum_operations_to_halve_array_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2208_MinimumOperationsToHalveArraySum_Approach2}.
 * Problem: Minimum Operations to Halve Array Sum - https://leetcode.com/problems/minimum-operations-to-halve-array-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2208_MinimumOperationsToHalveArraySum_Approach2Test {

    private final Solution2208_MinimumOperationsToHalveArraySum_Approach2 solution = new Solution2208_MinimumOperationsToHalveArraySum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,19,8,1]
        // Output: 3
        int[] nums = new int[]{5, 19, 8, 1};
        int expected = 3;

        int actual = solution.halveArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,8,20]
        // Output: 3
        int[] nums = new int[]{3, 8, 20};
        int expected = 3;

        int actual = solution.halveArray(nums);

        assertEquals(expected, actual);
    }
}
