package leetcode.strings.lc_3499_maximize_active_section_with_trade_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3499_MaximizeActiveSectionWithTradeI_Approach2}.
 * Problem: Maximize Active Section with Trade I - https://leetcode.com/problems/maximize-active-section-with-trade-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3499_MaximizeActiveSectionWithTradeI_Approach2Test {

    private final Solution3499_MaximizeActiveSectionWithTradeI_Approach2 solution = new Solution3499_MaximizeActiveSectionWithTradeI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "01"
        // Output: 1
        String s = "01";
        int expected = 1;

        int actual = solution.maxActiveSectionsAfterTrade(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0100"
        // Output: 4
        String s = "0100";
        int expected = 4;

        int actual = solution.maxActiveSectionsAfterTrade(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1000100"
        // Output: 7
        String s = "1000100";
        int expected = 7;

        int actual = solution.maxActiveSectionsAfterTrade(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "01010"
        // Output: 4
        String s = "01010";
        int expected = 4;

        int actual = solution.maxActiveSectionsAfterTrade(s);

        assertEquals(expected, actual);
    }
}
