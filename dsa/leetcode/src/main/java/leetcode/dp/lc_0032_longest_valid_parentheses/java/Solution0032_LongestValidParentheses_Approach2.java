package leetcode.dp.lc_0032_longest_valid_parentheses.java;

// Problem: Longest Valid Parentheses
// Approach 2/2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
// Source: https://leetcode.com/problems/longest-valid-parentheses/

import java.util.*;

import java.util.Stack;

/**
 * [PROBLEM STATEMENT]
 * #32 - Longest Valid Parentheses (Hard)
 *
 * Given a string containing just the characters '(' and ')', return the length of the longest valid (well-
 * formed) parentheses substring.
 *
 * Example 1:
 *
 * Input: s = "(()"
 * Output: 2
 * Explanation: The longest valid parentheses substring is "()".
 *
 * Example 2:
 *
 * Input: s = ")()())"
 * Output: 4
 * Explanation: The longest valid parentheses substring is "()()".
 *
 * Example 3:
 *
 * Input: s = ""
 * Output: 0
 *
 * Constraints:
 *
 * - 0 <= s.length <= 3 * 10^4
 *
 * - s[i] is '(', or ')'.
 */
public class Solution0032_LongestValidParentheses_Approach2 {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);  // Base index
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }
        return maxLength;
    }
}
