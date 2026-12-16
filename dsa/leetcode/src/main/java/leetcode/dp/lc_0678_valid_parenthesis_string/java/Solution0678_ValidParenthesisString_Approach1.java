package leetcode.dp.lc_0678_valid_parenthesis_string.java;

// Problem: Valid Parenthesis String
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/valid-parenthesis-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #678 - Valid Parenthesis String (Medium)
 *
 * Given a string s containing only three types of characters: '(', ')' and '*', return true if s is valid.
 *
 * The following rules define a valid string:
 *
 * - Any left parenthesis '(' must have a corresponding right parenthesis ')'.
 *
 * - Any right parenthesis ')' must have a corresponding left parenthesis '('.
 *
 * - Left parenthesis '(' must go before the corresponding right parenthesis ')'.
 *
 * - '*' could be treated as a single right parenthesis ')' or a single left parenthesis '(' or an empty
 * string "".
 *
 * Example 1:
 *
 * Input: s = "()"
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "(*)"
 * Output: true
 *
 * Example 3:
 *
 * Input: s = "(*))"
 * Output: true
 *
 * Example 4:
 *
 * Input: s = "("
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s[i] is '(', ')' or '*'.
 */
public class Solution0678_ValidParenthesisString_Approach1 {
    public boolean checkValidString(String s) {
        int n = s.length();
        int[][] memo = new int[n][n];
        for (int[] row: memo) {
            Arrays.fill(row, -1);
        }
        return isValidString(0, 0, s, memo);
    }

    private boolean isValidString(int index, int openCount, String str, int[][] memo) {
        // If reached end of the string, check if all brackets are balanced
        if (index == str.length()) {
            return (openCount == 0);
        }
        // If already computed, return memoized result
        if (memo[index][openCount] != -1) {
            return memo[index][openCount] == 1;
        }
        boolean isValid = false;
        // If encountering '*', try all possibilities
        if (str.charAt(index) == '*') {
            isValid |= isValidString(index + 1, openCount + 1, str, memo); // Treat '*' as '('
            if (openCount > 0) {
                isValid |= isValidString(index + 1, openCount - 1, str, memo); // Treat '*' as ')'
            }
            isValid |= isValidString(index + 1, openCount, str, memo); // Treat '*' as empty
        } else {
            // Handle '(' and ')'
            if (str.charAt(index) == '(') {
                isValid = isValidString(index + 1, openCount + 1, str, memo); // Increment count for '('
            } else if (openCount > 0) {
                isValid = isValidString(index + 1, openCount - 1, str, memo); // Decrement count for ')'
            }
        }

        // Memoize and return the result
        memo[index][openCount] = isValid ? 1 : 0;
        return isValid;
    }
}
