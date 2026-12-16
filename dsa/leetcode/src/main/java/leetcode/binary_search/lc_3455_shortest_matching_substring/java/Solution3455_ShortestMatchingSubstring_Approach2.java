package leetcode.binary_search.lc_3455_shortest_matching_substring.java;

// Problem: Shortest Matching Substring
// Approach 2/3: Shortest Matching Substring
// Source: https://leetcode.com/problems/shortest-matching-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3455 - Shortest Matching Substring (Hard)
 *
 * You are given a string s and a pattern string p, where p contains exactly two '*' characters.
 *
 * The '*' in p matches any sequence of zero or more characters.
 *
 * Return the length of the shortest substring in s that matches p. If there is no such substring, return -1.
 *
 * Note: The empty substring is considered valid.
 *
 * Example 1:
 *
 * Input: s = "abaacbaecebce", p = "ba*c*ce"
 *
 * Output: 8
 *
 * Explanation:
 *
 * The shortest matching substring of p in s is "baecebce".
 *
 * Example 2:
 *
 * Input: s = "baccbaadbc", p = "cc*baa*adb"
 *
 * Output: -1
 *
 * Explanation:
 *
 * There is no matching substring in s.
 *
 * Example 3:
 *
 * Input: s = "a", p = "**"
 *
 * Output: 0
 *
 * Explanation:
 *
 * The empty substring is the shortest matching substring.
 *
 * Example 4:
 *
 * Input: s = "madlogic", p = "*adlogi*"
 *
 * Output: 6
 *
 * Explanation:
 *
 * The shortest matching substring of p in s is "adlogi".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - 2 <= p.length <= 10^5
 *
 * - s contains only lowercase English letters.
 *
 * - p contains only lowercase English letters and exactly two '*'.
 */
public class Solution3455_ShortestMatchingSubstring_Approach2 {
    public int shortestMatchingSubstring(String s, String p) {
        int i1 = p.indexOf('*');
        int i2 = p.indexOf('*', i1 + 1);
        String a = p.substring(0, i1);
        String b = p.substring(i1 + 1, i2);
        String c = p.substring(i2 + 1);
        
        List<Integer> v1 = f(s, a);
        List<Integer> v2 = f(s, b);
        List<Integer> v3 = f(s, c);
        
        if (v1.isEmpty() || v2.isEmpty() || v3.isEmpty()) return -1;
        
        int r = Integer.MAX_VALUE;
        int p2 = 0, p3 = 0;
        
        for (int x : v1) {
            int e1 = x + a.length();
            while (p2 < v2.size() && v2.get(p2) < e1) p2++;
            if (p2 == v2.size()) break;
            
            int e2 = v2.get(p2) + b.length();
            while (p3 < v3.size() && v3.get(p3) < e2) p3++;
            if (p3 == v3.size()) break;
            
            int e3 = v3.get(p3) + c.length();
            if (e3 - x < r) {
                r = e3 - x;
            }
        }
        
        return r == Integer.MAX_VALUE ? -1 : r;
    }

    private List<Integer> f(String s, String p) {
        List<Integer> r = new ArrayList<>();
        if (p.isEmpty()) {
            for (int i = 0; i <= s.length(); i++) r.add(i);
            return r;
        }
        int m = p.length();
        int[] l = new int[m];
        int j = 0;
        for (int i = 1; i < m; i++) {
            while (j > 0 && p.charAt(i) != p.charAt(j)) j = l[j - 1];
            if (p.charAt(i) == p.charAt(j)) j++;
            l[i] = j;
        }
        j = 0;
        for (int i = 0; i < s.length(); i++) {
            while (j > 0 && s.charAt(i) != p.charAt(j)) j = l[j - 1];
            if (s.charAt(i) == p.charAt(j)) j++;
            if (j == m) {
                r.add(i - m + 1);
                j = l[j - 1];
            }
        }
        return r;
    }
}
