package leetcode.stacks_queues.lc_1190_reverse_substrings_between_each_pair_of_parentheses.java;

// Problem: Reverse Substrings Between Each Pair of Parentheses
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1190 - Reverse Substrings Between Each Pair of Parentheses (Medium)
 *
 * You are given a string s that consists of lower case English letters and brackets.
 *
 * Reverse the strings in each pair of matching parentheses, starting from the innermost one.
 *
 * Your result should not contain any brackets.
 *
 * Example 1:
 *
 * Input: s = "(abcd)"
 * Output: "dcba"
 *
 * Example 2:
 *
 * Input: s = "(u(love)i)"
 * Output: "iloveu"
 * Explanation: The substring "love" is reversed first, then the whole string is reversed.
 *
 * Example 3:
 *
 * Input: s = "(ed(et(oc))el)"
 * Output: "leetcode"
 * Explanation: First, we reverse the substring "oc", then "etco", and finally, the whole string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2000
 *
 * - s only contains lower case English characters and parentheses.
 *
 * - It is guaranteed that all parentheses are balanced.
 */
public class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2 {

    public String reverseParentheses(String s) {
        int n = s.length();
        Stack<Integer> openParenthesesIndices = new Stack<>();
        int[] pair = new int[n];

        // First pass: Pair up parentheses
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '(') {
                openParenthesesIndices.push(i);
            }
            if (s.charAt(i) == ')') {
                int j = openParenthesesIndices.pop();
                pair[i] = j;
                pair[j] = i;
            }
        }

        // Second pass: Build the result string
        StringBuilder result = new StringBuilder();
        for (
            int currIndex = 0, direction = 1;
            currIndex < n;
            currIndex += direction
        ) {
            if (s.charAt(currIndex) == '(' || s.charAt(currIndex) == ')') {
                currIndex = pair[currIndex];
                direction = -direction;
            } else {
                result.append(s.charAt(currIndex));
            }
        }

        return result.toString();
    }
}
