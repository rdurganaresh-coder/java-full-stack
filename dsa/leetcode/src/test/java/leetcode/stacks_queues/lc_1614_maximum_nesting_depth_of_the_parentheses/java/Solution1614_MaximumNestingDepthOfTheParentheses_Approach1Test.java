package leetcode.stacks_queues.lc_1614_maximum_nesting_depth_of_the_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1614_MaximumNestingDepthOfTheParentheses_Approach1}.
 * Problem: Maximum Nesting Depth of the Parentheses - https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1614_MaximumNestingDepthOfTheParentheses_Approach1Test {

    private final Solution1614_MaximumNestingDepthOfTheParentheses_Approach1 solution = new Solution1614_MaximumNestingDepthOfTheParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(1+(2*3)+((8)/4))+1"
        // Output: 3
        String s = "(1+(2*3)+((8)/4))+1";
        int expected = 3;

        int actual = solution.maxDepth(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "(1)+((2))+(((3)))"
        // Output: 3
        String s = "(1)+((2))+(((3)))";
        int expected = 3;

        int actual = solution.maxDepth(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "()(())((()()))"
        // Output: 3
        String s = "()(())((()()))";
        int expected = 3;

        int actual = solution.maxDepth(s);

        assertEquals(expected, actual);
    }
}
