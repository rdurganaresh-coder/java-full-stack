package leetcode.dp.lc_1027_longest_arithmetic_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1027_LongestArithmeticSubsequence}.
 * Problem: Longest Arithmetic Subsequence - https://leetcode.com/problems/longest-arithmetic-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1027_LongestArithmeticSubsequenceTest {

    private final Solution1027_LongestArithmeticSubsequence solution = new Solution1027_LongestArithmeticSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3, 6, 9, 12]
        // Output: 4
        int[] nums = new int[]{3, 6, 9, 12};
        int expected = 4;

        int actual = solution.longestArithSeqLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9, 4, 7, 2, 10]
        // Output: 3
        int[] nums = new int[]{9, 4, 7, 2, 10};
        int expected = 3;

        int actual = solution.longestArithSeqLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [20, 1, 15, 3, 10, 5, 8]
        // Output: 4
        int[] nums = new int[]{20, 1, 15, 3, 10, 5, 8};
        int expected = 4;

        int actual = solution.longestArithSeqLength(nums);

        assertEquals(expected, actual);
    }
}
