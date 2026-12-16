package leetcode.strings.lc_1202_smallest_string_with_swaps.java;

// Problem: Smallest String With Swaps
// Approach 3/3: 100% Beats | (C, C++, Python, Python3, Java, JS, Go, Swift, PHP, C#)
// Source: https://leetcode.com/problems/smallest-string-with-swaps/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1202 - Smallest String With Swaps (Medium)
 *
 * You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b]
 * indicates 2 indices(0-indexed) of the string.
 *
 * You can swap the characters at any pair of indices in the given pairs any number of times.
 *
 * Return the lexicographically smallest string that s can be changed to after using the swaps.
 *
 * Example 1:
 *
 * Input: s = "dcab", pairs = [[0,3],[1,2]]
 * Output: "bacd"
 * Explaination:
 * Swap s[0] and s[3], s = "bcad"
 * Swap s[1] and s[2], s = "bacd"
 *
 * Example 2:
 *
 * Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
 * Output: "abcd"
 * Explaination:
 * Swap s[0] and s[3], s = "bcad"
 * Swap s[0] and s[2], s = "acbd"
 * Swap s[1] and s[2], s = "abcd"
 *
 * Example 3:
 *
 * Input: s = "cba", pairs = [[0,1],[1,2]]
 * Output: "abc"
 * Explaination:
 * Swap s[0] and s[1], s = "bca"
 * Swap s[1] and s[2], s = "bac"
 * Swap s[0] and s[1], s = "abc"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - 0 <= pairs.length <= 10^5
 *
 * - 0 <= pairs[i][0], pairs[i][1] < s.length
 *
 * - s only contains lower case English letters.
 */
public class Solution1202_SmallestStringWithSwaps_Approach3 {
    private int[] parent;

    private int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    private void unite(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra != rb) parent[ra] = rb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs) {
            unite(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        char[] res = s.toCharArray();
        for (List<Integer> idxs : groups.values()) {
            int[] charCount = new int[26];
            for (int idx : idxs) {
                charCount[s.charAt(idx) - 'a']++;
            }
            Collections.sort(idxs);
            int charIdx = 0;
            for (int c = 0; c < 26; c++) {
                char ch = (char) ('a' + c);
                while (charCount[c] > 0) {
                    res[idxs.get(charIdx++)] = ch;
                    charCount[c]--;
                }
            }
        }
        return new String(res);
    }
}
