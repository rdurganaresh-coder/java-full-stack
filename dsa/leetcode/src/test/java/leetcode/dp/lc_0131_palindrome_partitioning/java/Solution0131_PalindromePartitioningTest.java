package leetcode.dp.lc_0131_palindrome_partitioning.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0131_PalindromePartitioning}.
 * Problem: Palindrome Partitioning - https://leetcode.com/problems/palindrome-partitioning/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0131_PalindromePartitioningTest {

    private final Solution0131_PalindromePartitioning solution = new Solution0131_PalindromePartitioning();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aab"
        // Output: [["a","a","b"],["aa","b"]]
        String s = "aab";
        List<List<String>> expected = List.of(List.of("a", "a", "b"), List.of("aa", "b"));

        List<List<String>> actual = solution.partition(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a"
        // Output: [["a"]]
        String s = "a";
        List<List<String>> expected = List.of(List.of("a"));

        List<List<String>> actual = solution.partition(s);

        assertEquals(expected, actual);
    }
}
