package leetcode.dp.lc_1745_palindrome_partitioning_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1745_PalindromePartitioningIv}.
 * Problem: Palindrome Partitioning IV - https://leetcode.com/problems/palindrome-partitioning-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1745_PalindromePartitioningIvTest {

    private final Solution1745_PalindromePartitioningIv solution = new Solution1745_PalindromePartitioningIv();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcbdd"
        // Output: true
        String s = "abcbdd";
        boolean expected = true;

        boolean actual = solution.checkPartitioning(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bcbddxy"
        // Output: false
        String s = "bcbddxy";
        boolean expected = false;

        boolean actual = solution.checkPartitioning(s);

        assertEquals(expected, actual);
    }
}
