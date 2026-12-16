package leetcode.strings.lc_2124_check_if_all_a_s_appears_before_all_b_s.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1}.
 * Problem: Check if All A's Appears Before All B's - https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1Test {

    private final Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1 solution = new Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaabbb"
        // Output: true
        String s = "aaabbb";
        boolean expected = true;

        boolean actual = solution.checkString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abab"
        // Output: false
        String s = "abab";
        boolean expected = false;

        boolean actual = solution.checkString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bbb"
        // Output: true
        String s = "bbb";
        boolean expected = true;

        boolean actual = solution.checkString(s);

        assertEquals(expected, actual);
    }
}
