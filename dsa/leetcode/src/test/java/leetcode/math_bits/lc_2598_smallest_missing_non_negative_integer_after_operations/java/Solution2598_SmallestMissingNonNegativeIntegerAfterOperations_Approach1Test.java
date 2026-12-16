package leetcode.math_bits.lc_2598_smallest_missing_non_negative_integer_after_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1}.
 * Problem: Smallest Missing Non-negative Integer After Operations - https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1Test {

    private final Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1 solution = new Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-10,7,13,6,8], value = 5
        // Output: 4
        int[] nums = new int[]{1, -10, 7, 13, 6, 8};
        int value = 5;
        int expected = 4;

        int actual = solution.findSmallestInteger(nums, value);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-10,7,13,6,8], value = 7
        // Output: 2
        int[] nums = new int[]{1, -10, 7, 13, 6, 8};
        int value = 7;
        int expected = 2;

        int actual = solution.findSmallestInteger(nums, value);

        assertEquals(expected, actual);
    }
}
