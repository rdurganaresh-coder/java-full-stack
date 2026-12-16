package leetcode.dp.lc_1218_longest_arithmetic_subsequence_of_given_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1218_LongestArithmeticSubsequenceOfGivenDifference}.
 * Problem: Longest Arithmetic Subsequence of Given Difference - https://leetcode.com/problems/longest-arithmetic-subsequence-of-given-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1218_LongestArithmeticSubsequenceOfGivenDifferenceTest {

    private final Solution1218_LongestArithmeticSubsequenceOfGivenDifference solution = new Solution1218_LongestArithmeticSubsequenceOfGivenDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,4], difference = 1
        // Output: 4
        int[] arr = new int[]{1, 2, 3, 4};
        int difference = 1;
        int expected = 4;

        int actual = solution.longestSubsequence(arr, difference);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,3,5,7], difference = 1
        // Output: 1
        int[] arr = new int[]{1, 3, 5, 7};
        int difference = 1;
        int expected = 1;

        int actual = solution.longestSubsequence(arr, difference);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,5,7,8,5,3,4,2,1], difference = -2
        // Output: 4
        int[] arr = new int[]{1, 5, 7, 8, 5, 3, 4, 2, 1};
        int difference = -2;
        int expected = 4;

        int actual = solution.longestSubsequence(arr, difference);

        assertEquals(expected, actual);
    }
}
