package leetcode.strings.lc_0984_string_without_aaa_or_bbb.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0984_StringWithoutAaaOrBbb_Approach3}.
 * Problem: String Without AAA or BBB - https://leetcode.com/problems/string-without-aaa-or-bbb/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0984_StringWithoutAaaOrBbb_Approach3Test {

    private final Solution0984_StringWithoutAaaOrBbb_Approach3 solution = new Solution0984_StringWithoutAaaOrBbb_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 1, b = 2
        // Output: "abb"
        int a = 1;
        int b = 2;
        String expected = "abb";

        String actual = solution.strWithout3a3b(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 4, b = 1
        // Output: "aabaa"
        int a = 4;
        int b = 1;
        String expected = "aabaa";

        String actual = solution.strWithout3a3b(a, b);

        assertEquals(expected, actual);
    }
}
