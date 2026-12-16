package leetcode.stacks_queues.lc_1249_minimum_remove_to_make_valid_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1249_MinimumRemoveToMakeValidParentheses}.
 * Problem: Minimum Remove to Make Valid Parentheses - https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1249_MinimumRemoveToMakeValidParenthesesTest {

    private final Solution1249_MinimumRemoveToMakeValidParentheses solution = new Solution1249_MinimumRemoveToMakeValidParentheses();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "lee(t(c)o)de)"
        // Output: "lee(t(c)o)de"
        String s = "lee(t(c)o)de)";
        String expected = "lee(t(c)o)de";

        String actual = solution.minRemoveToMakeValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a)b(c)d"
        // Output: "ab(c)d"
        String s = "a)b(c)d";
        String expected = "ab(c)d";

        String actual = solution.minRemoveToMakeValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "))(("
        // Output: ""
        String s = "))((";
        String expected = "";

        String actual = solution.minRemoveToMakeValid(s);

        assertEquals(expected, actual);
    }
}
