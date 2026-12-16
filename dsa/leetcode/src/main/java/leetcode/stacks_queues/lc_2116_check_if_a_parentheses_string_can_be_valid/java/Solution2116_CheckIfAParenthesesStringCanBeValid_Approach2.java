package leetcode.stacks_queues.lc_2116_check_if_a_parentheses_string_can_be_valid.java;

// Problem: Check if a Parentheses String Can Be Valid
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2116 - Check if a Parentheses String Can Be Valid (Medium)
 *
 * A parentheses string is a non-empty string consisting only of '(' and ')'. It is valid if any of the
 * following conditions is true:
 *
 * - It is ().
 *
 * - It can be written as AB (A concatenated with B), where A and B are valid parentheses strings.
 *
 * - It can be written as (A), where A is a valid parentheses string.
 *
 * You are given a parentheses string s and a string locked, both of length n. locked is a binary string
 * consisting only of '0's and '1's. For each index i of locked,
 *
 * - If locked[i] is '1', you cannot change s[i].
 *
 * - But if locked[i] is '0', you can change s[i] to either '(' or ')'.
 *
 * Return true if you can make s a valid parentheses string. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "))()))", locked = "010100"
 * Output: true
 * Explanation: locked[1] == '1' and locked[3] == '1', so we cannot change s[1] or s[3].
 * We change s[0] and s[4] to '(' while leaving s[2] and s[5] unchanged to make s valid.
 *
 * Example 2:
 *
 * Input: s = "()()", locked = "0000"
 * Output: true
 * Explanation: We do not need to make any changes because s is already valid.
 *
 * Example 3:
 *
 * Input: s = ")", locked = "0"
 * Output: false
 * Explanation: locked permits us to change s[0].
 * Changing s[0] to either '(' or ')' will not make s valid.
 *
 * Example 4:
 *
 * Input: s = "(((())(((())", locked = "111111010111"
 * Output: true
 * Explanation: locked permits us to change s[6] and s[8].
 * We change s[6] and s[8] to ')' to make s valid.
 *
 * Constraints:
 *
 * - n == s.length == locked.length
 *
 * - 1 <= n <= 10^5
 *
 * - s[i] is either '(' or ')'.
 *
 * - locked[i] is either '0' or '1'.
 */
public class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2 {

    public boolean canBeValid(String s, String locked) {
        int length = s.length();

        // If length of string is odd, return false.
        if (length % 2 == 1) {
            return false;
        }
        int openBrackets = 0;
        int unlocked = 0;

        // Iterate through the string to handle '(' and ')'.
        for (int i = 0; i < length; i++) {
            if (locked.charAt(i) == '0') {
                unlocked++;
            } else if (s.charAt(i) == '(') {
                openBrackets++;
            } else if (s.charAt(i) == ')') {
                if (openBrackets > 0) {
                    openBrackets--;
                } else if (unlocked > 0) {
                    unlocked--;
                } else {
                    return false;
                }
            }
        }

        // Match remaining open brackets with unlocked characters.
        int balance = 0;
        for (int i = length - 1; i >= 0; i--) {
            if (locked.charAt(i) == '0') {
                balance--;
                unlocked--;
            } else if (s.charAt(i) == '(') {
                balance++;
                openBrackets--;
            } else if (s.charAt(i) == ')') {
                balance--;
            }
            if (balance > 0) {
                return false;
            }
        }

        if (openBrackets > 0) {
            return false;
        }

        return true;
    }
}
