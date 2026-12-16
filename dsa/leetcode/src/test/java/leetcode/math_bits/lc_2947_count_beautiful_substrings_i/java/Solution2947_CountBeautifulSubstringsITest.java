package leetcode.math_bits.lc_2947_count_beautiful_substrings_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2947_CountBeautifulSubstringsI}.
 * Problem: Count Beautiful Substrings I - https://leetcode.com/problems/count-beautiful-substrings-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2947_CountBeautifulSubstringsITest {

    private final Solution2947_CountBeautifulSubstringsI solution = new Solution2947_CountBeautifulSubstringsI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "baeyh", k = 2
        // Output: 2
        String s = "baeyh";
        int k = 2;
        int expected = 2;

        int actual = solution.beautifulSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abba", k = 1
        // Output: 3
        String s = "abba";
        int k = 1;
        int expected = 3;

        int actual = solution.beautifulSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bcdf", k = 1
        // Output: 0
        String s = "bcdf";
        int k = 1;
        int expected = 0;

        int actual = solution.beautifulSubstrings(s, k);

        assertEquals(expected, actual);
    }
}
