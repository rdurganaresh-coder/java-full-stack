package leetcode.dp.lc_0132_palindrome_partitioning_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0132_PalindromePartitioningIi}.
 * Problem: Palindrome Partitioning II - https://leetcode.com/problems/palindrome-partitioning-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0132_PalindromePartitioningIiTest {

    private final Solution0132_PalindromePartitioningIi solution = new Solution0132_PalindromePartitioningIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aab"
        // Output: 1
        String s = "aab";
        int expected = 1;

        int actual = solution.minCut(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a"
        // Output: 0
        String s = "a";
        int expected = 0;

        int actual = solution.minCut(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "ab"
        // Output: 1
        String s = "ab";
        int expected = 1;

        int actual = solution.minCut(s);

        assertEquals(expected, actual);
    }
}
