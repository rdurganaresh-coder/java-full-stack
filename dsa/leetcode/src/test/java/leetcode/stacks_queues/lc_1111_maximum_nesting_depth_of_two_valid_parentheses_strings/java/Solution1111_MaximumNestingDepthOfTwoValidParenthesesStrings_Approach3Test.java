package leetcode.stacks_queues.lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3}.
 * Problem: Maximum Nesting Depth of Two Valid Parentheses Strings - https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3Test {

    private final Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3 solution = new Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  seq = "(()())"
        // Output: [0,1,1,1,1,0]
        String seq = "(()())";
        int[] expected = new int[]{0, 1, 1, 1, 1, 0};

        int[] actual = solution.maxDepthAfterSplit(seq);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  seq = "()(())()"
        // Output: [0,0,0,1,1,0,1,1]
        String seq = "()(())()";
        int[] expected = new int[]{0, 0, 0, 1, 1, 0, 1, 1};

        int[] actual = solution.maxDepthAfterSplit(seq);

        assertArrayEquals(expected, actual);
    }
}
