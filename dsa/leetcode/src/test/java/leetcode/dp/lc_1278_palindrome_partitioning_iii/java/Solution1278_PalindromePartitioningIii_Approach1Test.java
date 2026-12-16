package leetcode.dp.lc_1278_palindrome_partitioning_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1278_PalindromePartitioningIii_Approach1}.
 * Problem: Palindrome Partitioning III - https://leetcode.com/problems/palindrome-partitioning-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1278_PalindromePartitioningIii_Approach1Test {

    private final Solution1278_PalindromePartitioningIii_Approach1 solution = new Solution1278_PalindromePartitioningIii_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc", k = 2
        // Output: 1
        String s = "abc";
        int k = 2;
        int expected = 1;

        int actual = solution.palindromePartition(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabbc", k = 3
        // Output: 0
        String s = "aabbc";
        int k = 3;
        int expected = 0;

        int actual = solution.palindromePartition(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "leetcode", k = 8
        // Output: 0
        String s = "leetcode";
        int k = 8;
        int expected = 0;

        int actual = solution.palindromePartition(s, k);

        assertEquals(expected, actual);
    }
}
