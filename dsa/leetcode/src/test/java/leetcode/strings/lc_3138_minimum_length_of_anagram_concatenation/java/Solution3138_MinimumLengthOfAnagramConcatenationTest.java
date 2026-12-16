package leetcode.strings.lc_3138_minimum_length_of_anagram_concatenation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3138_MinimumLengthOfAnagramConcatenation}.
 * Problem: Minimum Length of Anagram Concatenation - https://leetcode.com/problems/minimum-length-of-anagram-concatenation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3138_MinimumLengthOfAnagramConcatenationTest {

    private final Solution3138_MinimumLengthOfAnagramConcatenation solution = new Solution3138_MinimumLengthOfAnagramConcatenation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abba"
        // Output: 2
        String s = "abba";
        int expected = 2;

        int actual = solution.minAnagramLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cdef"
        // Output: 4
        String s = "cdef";
        int expected = 4;

        int actual = solution.minAnagramLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcbcacabbaccba"
        // Output: 3
        String s = "abcbcacabbaccba";
        int expected = 3;

        int actual = solution.minAnagramLength(s);

        assertEquals(expected, actual);
    }
}
