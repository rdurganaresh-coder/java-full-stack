package leetcode.stacks_queues.lc_0020_valid_parentheses.java;

// Problem: Valid Parentheses
// Approach 3/3: 🚀✨ Best Solution Ever! 💡 Easy Implementation💻, Multi-Language 🌍 Your Coding MVP 🏆
// Source: https://leetcode.com/problems/valid-parentheses/

import java.util.*;

import java.util.Stack;

/**
 * [PROBLEM STATEMENT]
 * #20 - Valid Parentheses (Easy)
 *
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input
 * string is valid.
 *
 * An input string is valid if:
 *
 * - Open brackets must be closed by the same type of brackets.
 *
 * - Open brackets must be closed in the correct order.
 *
 * - Every close bracket has a corresponding open bracket of the same type.
 *
 * Example 1:
 *
 * Input: s = "()"
 *
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "()[]{}"
 *
 * Output: true
 *
 * Example 3:
 *
 * Input: s = "(]"
 *
 * Output: false
 *
 * Example 4:
 *
 * Input: s = "([])"
 *
 * Output: true
 *
 * Example 5:
 *
 * Input: s = "([)]"
 *
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of parentheses only '()[]{}'.
 */
public class Solution0020_ValidParentheses_Approach3 {
    public boolean isValid(String s) {
        // Stack to store opening brackets
        Stack<Character> stack = new Stack<>();
        // Loop through the characters in the string
        for (char c : s.toCharArray()) {
            // Push opening brackets onto the stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                // If the stack is empty or doesn't match, return false
                if (stack.isEmpty() || 
                   (c == ')' && stack.pop() != '(') || 
                   (c == '}' && stack.pop() != '{') || 
                   (c == ']' && stack.pop() != '[')) {
                    return false;
                }
            }
        }
        // Return true if the stack is empty
        return stack.isEmpty();
    }
}
