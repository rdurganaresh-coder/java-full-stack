package leetcode.stacks_queues.lc_2116_check_if_a_parentheses_string_can_be_valid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2}.
 * Problem: Check if a Parentheses String Can Be Valid - https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2Test {

    private final Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2 solution = new Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "))()))", locked = "010100"
        // Output: true
        String s = "))()))";
        String locked = "010100";
        boolean expected = true;

        boolean actual = solution.canBeValid(s, locked);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "()()", locked = "0000"
        // Output: true
        String s = "()()";
        String locked = "0000";
        boolean expected = true;

        boolean actual = solution.canBeValid(s, locked);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = ")", locked = "0"
        // Output: false
        String s = ")";
        String locked = "0";
        boolean expected = false;

        boolean actual = solution.canBeValid(s, locked);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "(((())(((())", locked = "111111010111"
        // Output: true
        String s = "(((())(((())";
        String locked = "111111010111";
        boolean expected = true;

        boolean actual = solution.canBeValid(s, locked);

        assertEquals(expected, actual);
    }
}
