package leetcode.dp.lc_0087_scramble_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0087_ScrambleString}.
 * Problem: Scramble String - https://leetcode.com/problems/scramble-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0087_ScrambleStringTest {

    private final Solution0087_ScrambleString solution = new Solution0087_ScrambleString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "great", s2 = "rgeat"
        // Output: true
        String s1 = "great";
        String s2 = "rgeat";
        boolean expected = true;

        boolean actual = solution.isScramble(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "abcde", s2 = "caebd"
        // Output: false
        String s1 = "abcde";
        String s2 = "caebd";
        boolean expected = false;

        boolean actual = solution.isScramble(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "a", s2 = "a"
        // Output: true
        String s1 = "a";
        String s2 = "a";
        boolean expected = true;

        boolean actual = solution.isScramble(s1, s2);

        assertEquals(expected, actual);
    }
}
