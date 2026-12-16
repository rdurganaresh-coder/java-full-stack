package leetcode.dp.lc_0467_unique_substrings_in_wraparound_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0467_UniqueSubstringsInWraparoundString_Approach1}.
 * Problem: Unique Substrings in Wraparound String - https://leetcode.com/problems/unique-substrings-in-wraparound-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0467_UniqueSubstringsInWraparoundString_Approach1Test {

    private final Solution0467_UniqueSubstringsInWraparoundString_Approach1 solution = new Solution0467_UniqueSubstringsInWraparoundString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "a"
        // Output: 1
        String p = "a";
        int expected = 1;

        int actual = solution.findSubstringInWraproundString(p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cac"
        // Output: 2
        String p = "cac";
        int expected = 2;

        int actual = solution.findSubstringInWraproundString(p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "zab"
        // Output: 6
        String p = "zab";
        int expected = 6;

        int actual = solution.findSubstringInWraproundString(p);

        assertEquals(expected, actual);
    }
}
