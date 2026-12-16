package leetcode.strings.lc_0290_word_pattern.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0290_WordPattern_Approach2}.
 * Problem: Word Pattern - https://leetcode.com/problems/word-pattern/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0290_WordPattern_Approach2Test {

    private final Solution0290_WordPattern_Approach2 solution = new Solution0290_WordPattern_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pattern = "abba", s = "dog cat cat dog"
        // Output: true
        String pattern = "abba";
        String s = "dog cat cat dog";
        boolean expected = true;

        boolean actual = solution.wordPattern(pattern, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pattern = "abba", s = "dog cat cat fish"
        // Output: false
        String pattern = "abba";
        String s = "dog cat cat fish";
        boolean expected = false;

        boolean actual = solution.wordPattern(pattern, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  pattern = "aaaa", s = "dog cat cat dog"
        // Output: false
        String pattern = "aaaa";
        String s = "dog cat cat dog";
        boolean expected = false;

        boolean actual = solution.wordPattern(pattern, s);

        assertEquals(expected, actual);
    }
}
