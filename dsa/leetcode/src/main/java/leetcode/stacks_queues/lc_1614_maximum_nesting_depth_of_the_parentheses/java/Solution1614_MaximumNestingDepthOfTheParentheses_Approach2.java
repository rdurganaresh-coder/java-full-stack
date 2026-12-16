package leetcode.stacks_queues.lc_1614_maximum_nesting_depth_of_the_parentheses.java;

// Problem: Maximum Nesting Depth of the Parentheses
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1614 - Maximum Nesting Depth of the Parentheses (Easy)
 *
 * Given a valid parentheses string s, return the nesting depth of s. The nesting depth is the maximum
 * number of nested parentheses.
 *
 * Example 1:
 *
 * Input: s = "(1+(2*3)+((8)/4))+1"
 *
 * Output: 3
 *
 * Explanation:
 *
 * Digit 8 is inside of 3 nested parentheses in the string.
 *
 * Example 2:
 *
 * Input: s = "(1)+((2))+(((3)))"
 *
 * Output: 3
 *
 * Explanation:
 *
 * Digit 3 is inside of 3 nested parentheses in the string.
 *
 * Example 3:
 *
 * Input: s = "()(())((()()))"
 *
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists of digits 0-9 and characters '+', '-', '*', '/', '(', and ')'.
 *
 * - It is guaranteed that parentheses expression s is a VPS.
 */
public class Solution1614_MaximumNestingDepthOfTheParentheses_Approach2 {
    public int maxDepth(String s) {
        int ans = 0;
        int openBrackets = 0;

        for (Character c : s.toCharArray()) {
            if (c == '(') {
                openBrackets++;
            } else if (c == ')') {
                openBrackets--;
            }

            ans = Math.max(ans, openBrackets);
        }

        return ans;
    }
}
