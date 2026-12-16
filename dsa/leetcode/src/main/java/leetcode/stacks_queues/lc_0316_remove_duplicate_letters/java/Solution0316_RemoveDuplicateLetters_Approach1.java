package leetcode.stacks_queues.lc_0316_remove_duplicate_letters.java;

// Problem: Remove Duplicate Letters
// Approach 1/2: 【Video】How we think about a solution with Stack - Python, JavaScript, Java, C++
// Source: https://leetcode.com/problems/remove-duplicate-letters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #316 - Remove Duplicate Letters (Medium)
 *
 * Given a string s, remove duplicate letters so that every letter appears once and only once. The relative
 * order of the letters that were not removed must be preserved. You must make sure your result is the
 * smallest in lexicographical order among all possible results.
 *
 * Example 1:
 *
 * Input: s = "bcabc"
 * Output: "abc"
 *
 * Example 2:
 *
 * Input: s = "cbacdcbc"
 * Output: "acdb"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of lowercase English letters.
 *
 * Note: This question is the same as 1081: https://leetcode.com/problems/smallest-subsequence-of-distinct-
 * characters/
 */
public class Solution0316_RemoveDuplicateLetters_Approach1 {
    public String removeDuplicateLetters(String s) {
        Map<Character, Integer> lastOccurrence = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            lastOccurrence.put(s.charAt(i), i);
        }

        Stack<Character> stack = new Stack<>();
        Set<Character> visited = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            if (visited.contains(s.charAt(i))) {
                continue;
            }

            while (!stack.isEmpty() && s.charAt(i) < stack.peek() && i < lastOccurrence.getOrDefault(stack.peek(), -1)) {
                visited.remove(stack.pop());
            }

            visited.add(s.charAt(i));
            stack.push(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();
        for (char ch : stack) {
            result.append(ch);
        }
        return result.toString();        
    }
}
