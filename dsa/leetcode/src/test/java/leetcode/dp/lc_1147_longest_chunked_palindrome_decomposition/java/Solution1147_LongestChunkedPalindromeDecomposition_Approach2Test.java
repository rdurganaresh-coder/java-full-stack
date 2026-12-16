package leetcode.dp.lc_1147_longest_chunked_palindrome_decomposition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1147_LongestChunkedPalindromeDecomposition_Approach2}.
 * Problem: Longest Chunked Palindrome Decomposition - https://leetcode.com/problems/longest-chunked-palindrome-decomposition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1147_LongestChunkedPalindromeDecomposition_Approach2Test {

    private final Solution1147_LongestChunkedPalindromeDecomposition_Approach2 solution = new Solution1147_LongestChunkedPalindromeDecomposition_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "ghiabcdefhelloadamhelloabcdefghi"
        // Output: 7
        String text = "ghiabcdefhelloadamhelloabcdefghi";
        int expected = 7;

        int actual = solution.longestDecomposition(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "merchant"
        // Output: 1
        String text = "merchant";
        int expected = 1;

        int actual = solution.longestDecomposition(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  text = "antaprezatepzapreanta"
        // Output: 11
        String text = "antaprezatepzapreanta";
        int expected = 11;

        int actual = solution.longestDecomposition(text);

        assertEquals(expected, actual);
    }
}
