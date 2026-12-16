package leetcode.stacks_queues.lc_0856_score_of_parentheses.java;

// Problem: Score of Parentheses
// Approach 1/3: Divide and Conquer / Recursion ➠ Stack ➠ Counting Cores ➠ Super Easy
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
public class Solution0856_ScoreOfParentheses_Approach1 {
    public int scoreOfParentheses(String S) {
        return F(S, 0, S.length());
    }

    private int F(String S, int i, int j) {
        int ans = 0, bal = 0;

        // Split string into primitives
        for (int k = i; k < j; ++k) {
            bal += S.charAt(k) == '(' ? 1 : -1;
            if (bal == 0) {
                if (k - i == 1) {
                    ans++;
                } else {
                    ans += 2 * F(S, i + 1, k);
                }
                // Move start pointer for the next primitive
                i = k + 1; 
            }
        }

        return ans;
    }
}
