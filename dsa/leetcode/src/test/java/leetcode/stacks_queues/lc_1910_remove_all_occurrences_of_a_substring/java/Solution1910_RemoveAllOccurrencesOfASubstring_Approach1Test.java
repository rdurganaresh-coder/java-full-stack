package leetcode.stacks_queues.lc_1910_remove_all_occurrences_of_a_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1910_RemoveAllOccurrencesOfASubstring_Approach1}.
 * Problem: Remove All Occurrences of a Substring - https://leetcode.com/problems/remove-all-occurrences-of-a-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1910_RemoveAllOccurrencesOfASubstring_Approach1Test {

    private final Solution1910_RemoveAllOccurrencesOfASubstring_Approach1 solution = new Solution1910_RemoveAllOccurrencesOfASubstring_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "daabcbaabcbc", part = "abc"
        // Output: "dab"
        String s = "daabcbaabcbc";
        String part = "abc";
        String expected = "dab";

        String actual = solution.removeOccurrences(s, part);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "axxxxyyyyb", part = "xy"
        // Output: "ab"
        String s = "axxxxyyyyb";
        String part = "xy";
        String expected = "ab";

        String actual = solution.removeOccurrences(s, part);

        assertEquals(expected, actual);
    }
}
