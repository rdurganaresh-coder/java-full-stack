package leetcode.math_bits.lc_2275_largest_combination_with_bitwise_and_greater_than_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1}.
 * Problem: Largest Combination With Bitwise AND Greater Than Zero - https://leetcode.com/problems/largest-combination-with-bitwise-and-greater-than-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1Test {

    private final Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1 solution = new Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candidates = [16,17,71,62,12,24,14]
        // Output: 4
        int[] candidates = new int[]{16, 17, 71, 62, 12, 24, 14};
        int expected = 4;

        int actual = solution.largestCombination(candidates);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candidates = [8,8]
        // Output: 2
        int[] candidates = new int[]{8, 8};
        int expected = 2;

        int actual = solution.largestCombination(candidates);

        assertEquals(expected, actual);
    }
}
