package leetcode.heaps.lc_2182_construct_string_with_repeat_limit.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2182_ConstructStringWithRepeatLimit_Approach2}.
 * Problem: Construct String With Repeat Limit - https://leetcode.com/problems/construct-string-with-repeat-limit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2182_ConstructStringWithRepeatLimit_Approach2Test {

    private final Solution2182_ConstructStringWithRepeatLimit_Approach2 solution = new Solution2182_ConstructStringWithRepeatLimit_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "cczazcc", repeatLimit = 3
        // Output: "zzcccac"
        String s = "cczazcc";
        int repeatLimit = 3;
        String expected = "zzcccac";

        String actual = solution.repeatLimitedString(s, repeatLimit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aababab", repeatLimit = 2
        // Output: "bbabaa"
        String s = "aababab";
        int repeatLimit = 2;
        String expected = "bbabaa";

        String actual = solution.repeatLimitedString(s, repeatLimit);

        assertEquals(expected, actual);
    }
}
