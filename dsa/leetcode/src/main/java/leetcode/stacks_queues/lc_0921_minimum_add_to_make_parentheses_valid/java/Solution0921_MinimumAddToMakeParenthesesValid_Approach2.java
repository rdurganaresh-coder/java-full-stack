package leetcode.stacks_queues.lc_0921_minimum_add_to_make_parentheses_valid.java;

// Problem: Minimum Add to Make Parentheses Valid
// Approach 2/3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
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
public class Solution0921_MinimumAddToMakeParenthesesValid_Approach2 {
    public int minAddToMakeValid(String s) {
        int open = 0, add = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else {
                if (open > 0) {
                    open--;
                } else {
                    add++;
                }
            }
        }
        return add + open;
    }
}
