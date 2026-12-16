package leetcode.stacks_queues.lc_0921_minimum_add_to_make_parentheses_valid.java;

// Problem: Minimum Add to Make Parentheses Valid
// Approach 3/3: ✅ Every Bracket Needs a Partner | Branchless | 1 Line | Beats 100%
// Source: https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #921 - Minimum Add to Make Parentheses Valid (Medium)
 *
 * A parentheses string is valid if and only if:
 *
 * - It is the empty string,
 *
 * - It can be written as AB (A concatenated with B), where A and B are valid strings, or
 *
 * - It can be written as (A), where A is a valid string.
 *
 * You are given a parentheses string s. In one move, you can insert a parenthesis at any position of the string.
 *
 * - For example, if s = "()))", you can insert an opening parenthesis to be "(()))" or a closing
 * parenthesis to be "())))".
 *
 * Return the minimum number of moves required to make s valid.
 *
 * Example 1:
 *
 * Input: s = "())"
 * Output: 1
 *
 * Example 2:
 *
 * Input: s = "((("
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s[i] is either '(' or ')'.
 */
public class Solution0921_MinimumAddToMakeParenthesesValid_Approach3 {
    public int minAddToMakeValid(String s) {
        int opened = 0, added = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') opened++;
            else if (opened > 0) opened--;  // close a pending "("
            else added++;  // ")" with nothing to close -> add a "("
        }
        return added + opened;  // still-open "(" need a ")" each
    }
}
