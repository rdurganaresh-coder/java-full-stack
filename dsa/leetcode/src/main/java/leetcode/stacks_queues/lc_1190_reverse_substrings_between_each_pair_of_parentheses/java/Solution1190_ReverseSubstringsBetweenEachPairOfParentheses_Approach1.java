package leetcode.stacks_queues.lc_1190_reverse_substrings_between_each_pair_of_parentheses.java;

// Problem: Reverse Substrings Between Each Pair of Parentheses
// Approach 1/3: Official Editorial #1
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
public class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1 {

    public String reverseParentheses(String s) {
        Stack<Integer> openParenthesesIndices = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (char currentChar : s.toCharArray()) {
            if (currentChar == '(') {
                // Store the current length as the start index for future reversal
                openParenthesesIndices.push(result.length());
            } else if (currentChar == ')') {
                int start = openParenthesesIndices.pop();
                // Reverse the substring between the matching parentheses
                reverse(result, start, result.length() - 1);
            } else {
                // Append non-parenthesis characters to the processed string
                result.append(currentChar);
            }
        }

        return result.toString();
    }

    private void reverse(StringBuilder sb, int start, int end) {
        while (start < end) {
            char temp = sb.charAt(start);
            sb.setCharAt(start++, sb.charAt(end));
            sb.setCharAt(end--, temp);
        }
    }
}
