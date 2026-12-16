package leetcode.two_pointers.lc_3090_maximum_length_substring_with_two_occurrences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1}.
 * Problem: Maximum Length Substring With Two Occurrences - https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1Test {

    private final Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1 solution = new Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bcbbbcba"
        // Output: 4
        String s = "bcbbbcba";
        int expected = 4;

        int actual = solution.maximumLengthSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaaa"
        // Output: 2
        String s = "aaaa";
        int expected = 2;

        int actual = solution.maximumLengthSubstring(s);

        assertEquals(expected, actual);
    }
}
