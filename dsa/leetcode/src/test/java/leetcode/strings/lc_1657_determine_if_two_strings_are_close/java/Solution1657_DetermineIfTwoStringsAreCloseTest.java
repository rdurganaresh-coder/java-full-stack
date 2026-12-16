package leetcode.strings.lc_1657_determine_if_two_strings_are_close.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1657_DetermineIfTwoStringsAreClose}.
 * Problem: Determine if Two Strings Are Close - https://leetcode.com/problems/determine-if-two-strings-are-close/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1657_DetermineIfTwoStringsAreCloseTest {

    private final Solution1657_DetermineIfTwoStringsAreClose solution = new Solution1657_DetermineIfTwoStringsAreClose();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "abc", word2 = "bca"
        // Output: true
        String word1 = "abc";
        String word2 = "bca";
        boolean expected = true;

        boolean actual = solution.closeStrings(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "a", word2 = "aa"
        // Output: false
        String word1 = "a";
        String word2 = "aa";
        boolean expected = false;

        boolean actual = solution.closeStrings(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "cabbba", word2 = "abbccc"
        // Output: true
        String word1 = "cabbba";
        String word2 = "abbccc";
        boolean expected = true;

        boolean actual = solution.closeStrings(word1, word2);

        assertEquals(expected, actual);
    }
}
