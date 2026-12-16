package leetcode.stacks_queues.lc_0844_backspace_string_compare.java;

// Problem: Backspace String Compare
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/backspace-string-compare/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #844 - Backspace String Compare (Easy)
 *
 * Given two strings s and t, return true if they are equal when both are typed into empty text editors. '#'
 * means a backspace character.
 *
 * Note that after backspacing an empty text, the text will continue empty.
 *
 * Example 1:
 *
 * Input: s = "ab#c", t = "ad#c"
 * Output: true
 * Explanation: Both s and t become "ac".
 *
 * Example 2:
 *
 * Input: s = "ab##", t = "c#d#"
 * Output: true
 * Explanation: Both s and t become "".
 *
 * Example 3:
 *
 * Input: s = "a#c", t = "b"
 * Output: false
 * Explanation: s becomes "c" while t becomes "b".
 *
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 200
 *
 * - s and t only contain lowercase letters and '#' characters.
 *
 * Follow up: Can you solve it in O(n) time and O(1) space?
 */
public class Solution0844_BackspaceStringCompare_Approach1 {
    public boolean backspaceCompare(String S, String T) {
        return build(S).equals(build(T));
    }

    public String build(String S) {
        Stack<Character> ans = new Stack();
        for (char c: S.toCharArray()) {
            if (c != '#')
                ans.push(c);
            else if (!ans.empty())
                ans.pop();
        }
        return String.valueOf(ans);
    }
}
