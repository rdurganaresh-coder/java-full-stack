package leetcode.stacks_queues.lc_0020_valid_parentheses.java;

// Problem: Valid Parentheses
// Approach 2/3: 【Video】2 ways to solve this question
// Source: https://leetcode.com/problems/valid-parentheses/

import java.util.*;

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
public class Solution0020_ValidParentheses_Approach2 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> mapping = new HashMap<>();
        mapping.put(')', '(');
        mapping.put('}', '{');
        mapping.put(']', '[');

        for (char c : s.toCharArray()) {
            if (mapping.containsValue(c)) {
                stack.push(c);
            } else if (mapping.containsKey(c)) {
                if (stack.isEmpty() || mapping.get(c) != stack.pop()) {
                    return false;
                }
            }
        }

        return stack.isEmpty();        
    }
}
