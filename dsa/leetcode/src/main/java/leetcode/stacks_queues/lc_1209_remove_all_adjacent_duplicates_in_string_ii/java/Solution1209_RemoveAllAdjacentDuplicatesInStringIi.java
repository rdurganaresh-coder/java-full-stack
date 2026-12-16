package leetcode.stacks_queues.lc_1209_remove_all_adjacent_duplicates_in_string_ii.java;

// Problem: Remove All Adjacent Duplicates in String II
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1209 - Remove All Adjacent Duplicates in String II (Medium)
 *
 * You are given a string s and an integer k, a k duplicate removal consists of choosing k adjacent and
 * equal letters from s and removing them, causing the left and the right side of the deleted substring to
 * concatenate together.
 *
 * We repeatedly make k duplicate removals on s until we no longer can.
 *
 * Return the final string after all such duplicate removals have been made. It is guaranteed that the
 * answer is unique.
 *
 * Example 1:
 *
 * Input: s = "abcd", k = 2
 * Output: "abcd"
 * Explanation: There's nothing to delete.
 *
 * Example 2:
 *
 * Input: s = "deeedbbcccbdaa", k = 3
 * Output: "aa"
 * Explanation:
 * First delete "eee" and "ccc", get "ddbbbdaa"
 * Then delete "bbb", get "dddaa"
 * Finally delete "ddd", get "aa"
 *
 * Example 3:
 *
 * Input: s = "pbbcggttciiippooaais", k = 2
 * Output: "ps"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - 2 <= k <= 10^4
 *
 * - s only contains lowercase English letters.
 */
public class Solution1209_RemoveAllAdjacentDuplicatesInStringIi {
    public String removeDuplicates(String s, int k) {
        Stack<Pair<Character, Integer>> stack = new Stack<>();
        char[] ss = s.toCharArray();

        for (char current : ss) {
            if (!stack.isEmpty() && stack.peek().getKey() == current) {
                int topCharCount = stack.pop().getValue();
                stack.push(new Pair<>(current, topCharCount + 1));
            } else {
                stack.push(new Pair<>(current, 1));
            }

            if (stack.peek().getValue() == k) {
                stack.pop();
            }
        }

        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            Pair<Character, Integer> poppedPair = stack.pop();
            for (int i = 0; i < poppedPair.getValue(); i++) {
                result.append(poppedPair.getKey());
            }
        }

        return result.reverse().toString();
    }
}
