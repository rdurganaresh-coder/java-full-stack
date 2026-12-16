package leetcode.strings.lc_3303_find_the_occurrence_of_first_almost_equal_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring}.
 * Problem: Find the Occurrence of First Almost Equal Substring - https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstringTest {

    private final Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring solution = new Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcdefg", pattern = "bcdffg"
        // Output: 1
        String s = "abcdefg";
        String pattern = "bcdffg";
        int expected = 1;

        int actual = solution.minStartingIndex(s, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ababbababa", pattern = "bacaba"
        // Output: 4
        String s = "ababbababa";
        String pattern = "bacaba";
        int expected = 4;

        int actual = solution.minStartingIndex(s, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcd", pattern = "dba"
        // Output: -1
        String s = "abcd";
        String pattern = "dba";
        int expected = -1;

        int actual = solution.minStartingIndex(s, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "dde", pattern = "d"
        // Output: 0
        String s = "dde";
        String pattern = "d";
        int expected = 0;

        int actual = solution.minStartingIndex(s, pattern);

        assertEquals(expected, actual);
    }
}
