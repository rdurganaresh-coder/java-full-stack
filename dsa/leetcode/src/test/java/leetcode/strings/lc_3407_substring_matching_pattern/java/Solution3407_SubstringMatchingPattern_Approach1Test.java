package leetcode.strings.lc_3407_substring_matching_pattern.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3407_SubstringMatchingPattern_Approach1}.
 * Problem: Substring Matching Pattern - https://leetcode.com/problems/substring-matching-pattern/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3407_SubstringMatchingPattern_Approach1Test {

    private final Solution3407_SubstringMatchingPattern_Approach1 solution = new Solution3407_SubstringMatchingPattern_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode", p = "ee*e"
        // Output: true
        String s = "leetcode";
        String p = "ee*e";
        boolean expected = true;

        boolean actual = solution.hasMatch(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "car", p = "c*v"
        // Output: false
        String s = "car";
        String p = "c*v";
        boolean expected = false;

        boolean actual = solution.hasMatch(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "luck", p = "u*"
        // Output: true
        String s = "luck";
        String p = "u*";
        boolean expected = true;

        boolean actual = solution.hasMatch(s, p);

        assertEquals(expected, actual);
    }
}
