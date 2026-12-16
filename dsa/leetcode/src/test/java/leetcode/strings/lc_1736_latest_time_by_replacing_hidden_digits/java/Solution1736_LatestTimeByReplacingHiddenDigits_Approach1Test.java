package leetcode.strings.lc_1736_latest_time_by_replacing_hidden_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1736_LatestTimeByReplacingHiddenDigits_Approach1}.
 * Problem: Latest Time by Replacing Hidden Digits - https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1736_LatestTimeByReplacingHiddenDigits_Approach1Test {

    private final Solution1736_LatestTimeByReplacingHiddenDigits_Approach1 solution = new Solution1736_LatestTimeByReplacingHiddenDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  time = "2?:?0"
        // Output: "23:50"
        String time = "2?:?0";
        String expected = "23:50";

        String actual = solution.maximumTime(time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  time = "0?:3?"
        // Output: "09:39"
        String time = "0?:3?";
        String expected = "09:39";

        String actual = solution.maximumTime(time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  time = "1?:22"
        // Output: "19:22"
        String time = "1?:22";
        String expected = "19:22";

        String actual = solution.maximumTime(time);

        assertEquals(expected, actual);
    }
}
