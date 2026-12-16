package leetcode.dp.lc_0467_unique_substrings_in_wraparound_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0467_UniqueSubstringsInWraparoundString_Approach2}.
 * Problem: Unique Substrings in Wraparound String - https://leetcode.com/problems/unique-substrings-in-wraparound-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0467_UniqueSubstringsInWraparoundString_Approach2Test {

    private final Solution0467_UniqueSubstringsInWraparoundString_Approach2 solution = new Solution0467_UniqueSubstringsInWraparoundString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "a"
        // Output: 1
        String s = "a";
        int expected = 1;

        int actual = solution.findSubstringInWraproundString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cac"
        // Output: 2
        String s = "cac";
        int expected = 2;

        int actual = solution.findSubstringInWraproundString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "zab"
        // Output: 6
        String s = "zab";
        int expected = 6;

        int actual = solution.findSubstringInWraproundString(s);

        assertEquals(expected, actual);
    }
}
