package leetcode.heaps.lc_0767_reorganize_string.java;

// Problem: Reorganize String
// Approach 1/2: Video Solution
// Source: https://leetcode.com/problems/reorganize-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #767 - Reorganize String (Medium)
 *
 * Given a string s, rearrange the characters of s so that any two adjacent characters are not the same.
 *
 * Return any possible rearrangement of s or return "" if not possible.
 *
 * Example 1:
 *
 * Input: s = "aab"
 * Output: "aba"
 *
 * Example 2:
 *
 * Input: s = "aaab"
 * Output: ""
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of lowercase English letters.
 */
public class Solution0767_ReorganizeString_Approach1 {
    public String reorganizeString(String s) {
        Map<Character, Integer> charFreq = new HashMap<>();
        for (char c : s.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (Map.Entry<Character, Integer> entry : charFreq.entrySet()) {
            maxHeap.offer(new int[]{entry.getKey(), entry.getValue()});
        }

        StringBuilder res = new StringBuilder();
        int[] prev = new int[]{'#', 0};

        while (!maxHeap.isEmpty()) {
            int[] current = maxHeap.poll();
            res.append((char) current[0]);

            if (prev[1] > 0) {
                maxHeap.offer(prev);
            }

            current[1]--;
            prev = current;
        }

        if (res.length() != s.length()) {
            return "";
        }

        return res.toString();        
    }
}
