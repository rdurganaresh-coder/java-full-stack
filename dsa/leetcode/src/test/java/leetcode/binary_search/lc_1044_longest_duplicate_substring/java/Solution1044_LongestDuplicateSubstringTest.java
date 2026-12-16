package leetcode.binary_search.lc_1044_longest_duplicate_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1044_LongestDuplicateSubstring}.
 * Problem: Longest Duplicate Substring - https://leetcode.com/problems/longest-duplicate-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1044_LongestDuplicateSubstringTest {

    private final Solution1044_LongestDuplicateSubstring solution = new Solution1044_LongestDuplicateSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "banana"
        // Output: "ana"
        String s = "banana";
        String expected = "ana";

        String actual = solution.longestDupSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd"
        // Output: ""
        String s = "abcd";
        String expected = "";

        String actual = solution.longestDupSubstring(s);

        assertEquals(expected, actual);
    }
}
