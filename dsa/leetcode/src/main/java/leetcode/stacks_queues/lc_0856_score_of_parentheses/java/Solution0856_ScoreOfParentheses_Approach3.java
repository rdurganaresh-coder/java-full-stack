package leetcode.stacks_queues.lc_0856_score_of_parentheses.java;

// Problem: Score of Parentheses
// Approach 3/3: ⚡ 0ms | 100% Beats 🚀 — Score of Parentheses | Stack Magic for Nested Scores 🧠🔥
// Source: https://leetcode.com/problems/score-of-parentheses/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #856 - Score of Parentheses (Medium)
 *
 * Given a balanced parentheses string s, return the score of the string.
 *
 * The score of a balanced parentheses string is based on the following rule:
 *
 * - "()" has score 1.
 *
 * - AB has score A + B, where A and B are balanced parentheses strings.
 *
 * - (A) has score 2 * A, where A is a balanced parentheses string.
 *
 * Example 1:
 *
 * Input: s = "()"
 * Output: 1
 *
 * Example 2:
 *
 * Input: s = "(())"
 * Output: 2
 *
 * Example 3:
 *
 * Input: s = "()()"
 * Output: 2
 *
 * Constraints:
 *
 * - 2 <= s.length <= 50
 *
 * - s consists of only '(' and ')'.
 *
 * - s is a balanced parentheses string.
 */
public class Solution0856_ScoreOfParentheses_Approach3 {
    public int scoreOfParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for (char c : s.toCharArray()) {
            if (c == '(') {
                st.push(0);
            } else {
                int current = st.pop();
                st.push(st.pop() + Math.max(1, 2 * current));
            }
        }

        return st.peek();
    }
}
