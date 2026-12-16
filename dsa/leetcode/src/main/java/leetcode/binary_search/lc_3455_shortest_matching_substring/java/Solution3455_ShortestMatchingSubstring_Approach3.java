package leetcode.binary_search.lc_3455_shortest_matching_substring.java;

// Problem: Shortest Matching Substring
// Approach 3/3: Beats 90%... Can work Dynamically with N number of *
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
public class Solution3455_ShortestMatchingSubstring_Approach3 {
    public int shortestMatchingSubstring(String str, String p) {
        char[] s = str.toCharArray();
        if (p.length() == 2) return 0;
        String[] temp = p.split("\\*");
        char[][] sub = new char[temp.length][];
        int size = 0;
        for (int i=0; i< temp.length; i++) {
            if (!temp[i].isEmpty()) {
                sub[size++] = temp[i].toCharArray();
            }
        }
        int[][] dp = new int[size][];
        for (int i=0; i<size; i++) {
            char[] curr = sub[i];
            dp[i] = new int[curr.length];
            for (int j=1; j<curr.length; j++) {
                int t = dp[i][j-1];
                while (t > 0 && curr[t] != curr[j]) {
                    t = dp[i][t - 1];
                }
                if (curr[t] == curr[j]) t++;
                dp[i][j] = t;
            }
        }
        int[][] pos = new int[size][s.length];
        int[] index = new int[size];
        int[] strIndex = new int[size];
        for(int i=0; i < s.length; i++) {
            for (int j=size-1; j>=0; j--) {
                if (j==0 || index[j-1] > 0) {
                    int t = strIndex[j];
                    while (t >0 && s[i] != sub[j][t]) {
                        t = dp[j][t-1];
                    }
                    if (s[i] == sub[j][t]) {
                        t++;
                    }
                    strIndex[j] = t;
                    if (strIndex[j] == sub[j].length) {
                        pos[j][index[j]++] = i-sub[j].length+1;
                        strIndex[j] = dp[j][strIndex[j]-1];
                    }
                }
            }
        }
        if (size == 1) return index[0]==0 ? -1 : sub[0].length;
        int result = Integer.MAX_VALUE;
        int[] curr = new int[size];
        for (int i=0; i<index[0]; i++) {
            result = Math.min(result, findResult(pos, index, size, curr, 1, sub, pos[0][i], pos[0][i]+sub[0].length));
            curr[0]++;
        }
        return result < Integer.MAX_VALUE ? result : -1;
    }
    
    private int findResult(int[][] pos, int[] index, int size, int[] curr, int currSize, char[][] sub, int start, int end) {
        if (size == currSize) {
            return end-start;
        }
        while (curr[currSize] < index[currSize] && pos[currSize][curr[currSize]] < pos[currSize-1][curr[currSize-1]] + sub[currSize-1].length) {
            curr[currSize]++;
        }
        if (curr[currSize] < index[currSize] && pos[currSize][curr[currSize]] >= pos[currSize-1][curr[currSize-1]] + sub[currSize-1].length) {
            return findResult(pos, index, size, curr, currSize+1, sub, start, pos[currSize][curr[currSize]] + sub[currSize].length);
        }
        return Integer.MAX_VALUE;
    }
}
