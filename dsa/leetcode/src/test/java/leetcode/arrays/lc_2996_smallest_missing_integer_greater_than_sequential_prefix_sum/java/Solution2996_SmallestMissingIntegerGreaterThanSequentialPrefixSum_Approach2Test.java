package leetcode.arrays.lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2}.
 * Problem: Smallest Missing Integer Greater Than Sequential Prefix Sum - https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2Test {

    private final Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2 solution = new Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,2,5]
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 2, 5};
        int expected = 6;

        int actual = solution.missingInteger(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,5,1,12,14,13]
        // Output: 15
        int[] nums = new int[]{3, 4, 5, 1, 12, 14, 13};
        int expected = 15;

        int actual = solution.missingInteger(nums);

        assertEquals(expected, actual);
    }
}
