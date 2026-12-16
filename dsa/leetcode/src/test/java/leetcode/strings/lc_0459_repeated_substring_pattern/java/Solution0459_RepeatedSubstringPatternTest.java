package leetcode.strings.lc_0459_repeated_substring_pattern.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0459_RepeatedSubstringPattern}.
 * Problem: Repeated Substring Pattern - https://leetcode.com/problems/repeated-substring-pattern/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0459_RepeatedSubstringPatternTest {

    private final Solution0459_RepeatedSubstringPattern solution = new Solution0459_RepeatedSubstringPattern();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abab"
        // Output: true
        String s = "abab";
        boolean expected = true;

        boolean actual = solution.repeatedSubstringPattern(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aba"
        // Output: false
        String s = "aba";
        boolean expected = false;

        boolean actual = solution.repeatedSubstringPattern(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcabcabcabc"
        // Output: true
        String s = "abcabcabcabc";
        boolean expected = true;

        boolean actual = solution.repeatedSubstringPattern(s);

        assertEquals(expected, actual);
    }
}
