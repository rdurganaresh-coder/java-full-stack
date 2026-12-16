package leetcode.binary_search.lc_2982_find_longest_special_substring_that_occurs_thrice_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1}.
 * Problem: Find Longest Special Substring That Occurs Thrice II - https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1Test {

    private final Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1 solution = new Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaaa"
        // Output: 2
        String s = "aaaa";
        int expected = 2;

        int actual = solution.maximumLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcdef"
        // Output: -1
        String s = "abcdef";
        int expected = -1;

        int actual = solution.maximumLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcaba"
        // Output: 1
        String s = "abcaba";
        int expected = 1;

        int actual = solution.maximumLength(s);

        assertEquals(expected, actual);
    }
}
