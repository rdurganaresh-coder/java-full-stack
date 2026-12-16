package leetcode.heaps.lc_3170_lexicographically_minimum_string_after_removing_stars.java;

// Problem: Lexicographically Minimum String After Removing Stars
// Approach 2/3: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% beats ||😊easy to understand
// Source: https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3170 - Lexicographically Minimum String After Removing Stars (Medium)
 *
 * You are given a string s. It may contain any number of '*' characters. Your task is to remove all '*'
 * characters.
 *
 * While there is a '*', do the following operation:
 *
 * - Delete the leftmost '*' and the smallest non-'*' character to its left. If there are several smallest
 * characters, you can delete any of them.
 *
 * Return the lexicographically smallest resulting string after removing all '*' characters.
 *
 * Example 1:
 *
 * Input: s = "aaba*"
 *
 * Output: "aab"
 *
 * Explanation:
 *
 * We should delete one of the 'a' characters with '*'. If we choose s[3], s becomes the lexicographically
 * smallest.
 *
 * Example 2:
 *
 * Input: s = "abc"
 *
 * Output: "abc"
 *
 * Explanation:
 *
 * There is no '*' in the string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists only of lowercase English letters and '*'.
 *
 * - The input is generated such that it is possible to delete all '*' characters.
 */
public class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2 {
    public String clearStars(String s) {
        int n = s.length();
        PriorityQueue<Character> pq = new PriorityQueue<>();
        Map<Character, Deque<Integer>> map = new HashMap<>();
        boolean[] keep = new boolean[n];
        Arrays.fill(keep, true);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '*') {
                char smallest = pq.poll();
                int indexToRemove = map.get(smallest).removeLast();
                keep[i] = false;               // Remove '*'
                keep[indexToRemove] = false;   // Remove smallest char
            } else {
                pq.offer(c);
                map.putIfAbsent(c, new ArrayDeque<>());
                map.get(c).add(i);
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (keep[i]) {
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }
}
