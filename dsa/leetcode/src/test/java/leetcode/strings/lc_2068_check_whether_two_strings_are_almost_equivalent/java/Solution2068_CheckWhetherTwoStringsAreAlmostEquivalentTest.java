package leetcode.strings.lc_2068_check_whether_two_strings_are_almost_equivalent.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent}.
 * Problem: Check Whether Two Strings are Almost Equivalent - https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2068_CheckWhetherTwoStringsAreAlmostEquivalentTest {

    private final Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent solution = new Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "aaaa", word2 = "bccb"
        // Output: false
        String word1 = "aaaa";
        String word2 = "bccb";
        boolean expected = false;

        boolean actual = solution.checkAlmostEquivalent(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "abcdeef", word2 = "abaaacc"
        // Output: true
        String word1 = "abcdeef";
        String word2 = "abaaacc";
        boolean expected = true;

        boolean actual = solution.checkAlmostEquivalent(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "cccddabba", word2 = "babababab"
        // Output: true
        String word1 = "cccddabba";
        String word2 = "babababab";
        boolean expected = true;

        boolean actual = solution.checkAlmostEquivalent(word1, word2);

        assertEquals(expected, actual);
    }
}
