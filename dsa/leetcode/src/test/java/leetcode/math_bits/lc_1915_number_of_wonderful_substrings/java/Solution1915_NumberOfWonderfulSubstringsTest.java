package leetcode.math_bits.lc_1915_number_of_wonderful_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1915_NumberOfWonderfulSubstrings}.
 * Problem: Number of Wonderful Substrings - https://leetcode.com/problems/number-of-wonderful-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1915_NumberOfWonderfulSubstringsTest {

    private final Solution1915_NumberOfWonderfulSubstrings solution = new Solution1915_NumberOfWonderfulSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aba"
        // Output: 4
        String word = "aba";
        long expected = 4L;

        long actual = solution.wonderfulSubstrings(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aabb"
        // Output: 9
        String word = "aabb";
        long expected = 9L;

        long actual = solution.wonderfulSubstrings(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "he"
        // Output: 2
        String word = "he";
        long expected = 2L;

        long actual = solution.wonderfulSubstrings(word);

        assertEquals(expected, actual);
    }
}
