package leetcode.heaps.lc_0767_reorganize_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0767_ReorganizeString_Approach1}.
 * Problem: Reorganize String - https://leetcode.com/problems/reorganize-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0767_ReorganizeString_Approach1Test {

    private final Solution0767_ReorganizeString_Approach1 solution = new Solution0767_ReorganizeString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aab"
        // Output: "aba"
        String s = "aab";
        String expected = "aba";

        String actual = solution.reorganizeString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaab"
        // Output: ""
        String s = "aaab";
        String expected = "";

        String actual = solution.reorganizeString(s);

        assertEquals(expected, actual);
    }
}
