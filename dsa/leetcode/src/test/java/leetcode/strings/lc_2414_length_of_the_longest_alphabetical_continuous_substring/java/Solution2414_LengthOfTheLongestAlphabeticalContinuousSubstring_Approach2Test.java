package leetcode.strings.lc_2414_length_of_the_longest_alphabetical_continuous_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2}.
 * Problem: Length of the Longest Alphabetical Continuous Substring - https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2Test {

    private final Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2 solution = new Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abacaba"
        // Output: 2
        String s = "abacaba";
        int expected = 2;

        int actual = solution.longestContinuousSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcde"
        // Output: 5
        String s = "abcde";
        int expected = 5;

        int actual = solution.longestContinuousSubstring(s);

        assertEquals(expected, actual);
    }
}
