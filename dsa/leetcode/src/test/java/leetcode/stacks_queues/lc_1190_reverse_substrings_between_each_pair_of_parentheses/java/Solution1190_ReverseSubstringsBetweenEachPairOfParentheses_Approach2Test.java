package leetcode.stacks_queues.lc_1190_reverse_substrings_between_each_pair_of_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2}.
 * Problem: Reverse Substrings Between Each Pair of Parentheses - https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2Test {

    private final Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2 solution = new Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(abcd)"
        // Output: "dcba"
        String s = "(abcd)";
        String expected = "dcba";

        String actual = solution.reverseParentheses(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "(u(love)i)"
        // Output: "iloveu"
        String s = "(u(love)i)";
        String expected = "iloveu";

        String actual = solution.reverseParentheses(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "(ed(et(oc))el)"
        // Output: "leetcode"
        String s = "(ed(et(oc))el)";
        String expected = "leetcode";

        String actual = solution.reverseParentheses(s);

        assertEquals(expected, actual);
    }
}
