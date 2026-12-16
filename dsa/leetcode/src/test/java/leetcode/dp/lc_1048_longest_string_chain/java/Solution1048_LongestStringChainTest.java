package leetcode.dp.lc_1048_longest_string_chain.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1048_LongestStringChain}.
 * Problem: Longest String Chain - https://leetcode.com/problems/longest-string-chain/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1048_LongestStringChainTest {

    private final Solution1048_LongestStringChain solution = new Solution1048_LongestStringChain();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["a","b","ba","bca","bda","bdca"]
        // Output: 4
        String[] words = new String[]{"a", "b", "ba", "bca", "bda", "bdca"};
        int expected = 4;

        int actual = solution.longestStrChain(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["xbc","pcxbcf","xb","cxbc","pcxbc"]
        // Output: 5
        String[] words = new String[]{"xbc", "pcxbcf", "xb", "cxbc", "pcxbc"};
        int expected = 5;

        int actual = solution.longestStrChain(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["abcd","dbqca"]
        // Output: 1
        String[] words = new String[]{"abcd", "dbqca"};
        int expected = 1;

        int actual = solution.longestStrChain(words);

        assertEquals(expected, actual);
    }
}
