package leetcode.dp.lc_0873_length_of_longest_fibonacci_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0873_LengthOfLongestFibonacciSubsequence_Approach2}.
 * Problem: Length of Longest Fibonacci Subsequence - https://leetcode.com/problems/length-of-longest-fibonacci-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0873_LengthOfLongestFibonacciSubsequence_Approach2Test {

    private final Solution0873_LengthOfLongestFibonacciSubsequence_Approach2 solution = new Solution0873_LengthOfLongestFibonacciSubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,4,5,6,7,8]
        // Output: 5
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
        int expected = 5;

        int actual = solution.lenLongestFibSubseq(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,3,7,11,12,14,18]
        // Output: 3
        int[] arr = new int[]{1, 3, 7, 11, 12, 14, 18};
        int expected = 3;

        int actual = solution.lenLongestFibSubseq(arr);

        assertEquals(expected, actual);
    }
}
