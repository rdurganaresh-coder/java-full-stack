package leetcode.binary_search.lc_1208_get_equal_substrings_within_budget.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1208_GetEqualSubstringsWithinBudget}.
 * Problem: Get Equal Substrings Within Budget - https://leetcode.com/problems/get-equal-substrings-within-budget/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1208_GetEqualSubstringsWithinBudgetTest {

    private final Solution1208_GetEqualSubstringsWithinBudget solution = new Solution1208_GetEqualSubstringsWithinBudget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", t = "bcdf", maxCost = 3
        // Output: 3
        String s = "abcd";
        String t = "bcdf";
        int maxCost = 3;
        int expected = 3;

        int actual = solution.equalSubstring(s, t, maxCost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd", t = "cdef", maxCost = 3
        // Output: 1
        String s = "abcd";
        String t = "cdef";
        int maxCost = 3;
        int expected = 1;

        int actual = solution.equalSubstring(s, t, maxCost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcd", t = "acde", maxCost = 0
        // Output: 1
        String s = "abcd";
        String t = "acde";
        int maxCost = 0;
        int expected = 1;

        int actual = solution.equalSubstring(s, t, maxCost);

        assertEquals(expected, actual);
    }
}
