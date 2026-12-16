package leetcode.stacks_queues.lc_0921_minimum_add_to_make_parentheses_valid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0921_MinimumAddToMakeParenthesesValid_Approach2}.
 * Problem: Minimum Add to Make Parentheses Valid - https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0921_MinimumAddToMakeParenthesesValid_Approach2Test {

    private final Solution0921_MinimumAddToMakeParenthesesValid_Approach2 solution = new Solution0921_MinimumAddToMakeParenthesesValid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "())"
        // Output: 1
        String s = "())";
        int expected = 1;

        int actual = solution.minAddToMakeValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "((("
        // Output: 3
        String s = "(((";
        int expected = 3;

        int actual = solution.minAddToMakeValid(s);

        assertEquals(expected, actual);
    }
}
