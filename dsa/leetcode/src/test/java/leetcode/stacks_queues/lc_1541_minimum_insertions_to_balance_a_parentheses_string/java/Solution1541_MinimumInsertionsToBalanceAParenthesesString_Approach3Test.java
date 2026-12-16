package leetcode.stacks_queues.lc_1541_minimum_insertions_to_balance_a_parentheses_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3}.
 * Problem: Minimum Insertions to Balance a Parentheses String - https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3Test {

    private final Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3 solution = new Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(()))"
        // Output: 1
        String s = "(()))";
        int expected = 1;

        int actual = solution.minInsertions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "())"
        // Output: 0
        String s = "())";
        int expected = 0;

        int actual = solution.minInsertions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "))())("
        // Output: 3
        String s = "))())(";
        int expected = 3;

        int actual = solution.minInsertions(s);

        assertEquals(expected, actual);
    }
}
