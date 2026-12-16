package leetcode.math_bits.lc_2949_count_beautiful_substrings_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2949_CountBeautifulSubstringsIi}.
 * Problem: Count Beautiful Substrings II - https://leetcode.com/problems/count-beautiful-substrings-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2949_CountBeautifulSubstringsIiTest {

    private final Solution2949_CountBeautifulSubstringsIi solution = new Solution2949_CountBeautifulSubstringsIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "baeyh", k = 2
        // Output: 2
        String s = "baeyh";
        int k = 2;
        long expected = 2L;

        long actual = solution.beautifulSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abba", k = 1
        // Output: 3
        String s = "abba";
        int k = 1;
        long expected = 3L;

        long actual = solution.beautifulSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bcdf", k = 1
        // Output: 0
        String s = "bcdf";
        int k = 1;
        long expected = 0L;

        long actual = solution.beautifulSubstrings(s, k);

        assertEquals(expected, actual);
    }
}
