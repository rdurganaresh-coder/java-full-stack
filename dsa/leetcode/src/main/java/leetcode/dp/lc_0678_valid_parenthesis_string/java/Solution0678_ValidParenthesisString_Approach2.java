package leetcode.dp.lc_0678_valid_parenthesis_string.java;

// Problem: Valid Parenthesis String
// Approach 2/3: Official Editorial #2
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
public class Solution0678_ValidParenthesisString_Approach2 {
    public boolean checkValidString(String s) {
        int n = s.length();
        // dp[i][j] represents if the substring starting from index i is valid with j opening brackets
        boolean[][] dp = new boolean[n + 1][n + 1];

        // base case: an empty string with 0 opening brackets is valid
        dp[n][0] = true;

        for (int index = n - 1; index >= 0; index--) {
            for (int openBracket = 0; openBracket < n; openBracket++) {
                boolean isValid = false;

                // '*' can represent '(' or ')' or '' (empty)
                if (s.charAt(index) == '*') {
                    isValid |= dp[index + 1][openBracket + 1]; // try '*' as '('
                    // opening brackets to use '*' as ')'
                    if (openBracket > 0) {
                        isValid |= dp[index + 1][openBracket - 1]; // try '*' as ')'
                    }
                    isValid |= dp[index + 1][openBracket]; // ignore '*'
                } else {
                    // If the character is not '*', it can be '(' or ')'
                    if (s.charAt(index) == '(') {
                        isValid |= dp[index + 1][openBracket + 1]; // try '('
                    } else if (openBracket > 0) {
                        isValid |= dp[index + 1][openBracket - 1]; // try ')'
                    }
                }
                dp[index][openBracket] = isValid;
            }
        }

        return dp[0][0]; // check if the entire string is valid with no excess opening brackets
    }
}
