package leetcode.two_pointers.lc_1297_maximum_number_of_occurrences_of_a_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1297_MaximumNumberOfOccurrencesOfASubstring}.
 * Problem: Maximum Number of Occurrences of a Substring - https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1297_MaximumNumberOfOccurrencesOfASubstringTest {

    private final Solution1297_MaximumNumberOfOccurrencesOfASubstring solution = new Solution1297_MaximumNumberOfOccurrencesOfASubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
        // Output: 2
        String s = "aababcaab";
        int maxLetters = 2;
        int minSize = 3;
        int maxSize = 4;
        int expected = 2;

        int actual = solution.maxFreq(s, maxLetters, minSize, maxSize);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaaa", maxLetters = 1, minSize = 3, maxSize = 3
        // Output: 2
        String s = "aaaa";
        int maxLetters = 1;
        int minSize = 3;
        int maxSize = 3;
        int expected = 2;

        int actual = solution.maxFreq(s, maxLetters, minSize, maxSize);

        assertEquals(expected, actual);
    }
}
