package leetcode.binary_search.lc_3455_shortest_matching_substring.java;

// Problem: Shortest Matching Substring
// Approach 1/3: JAVA SOLUTION USING KMP AND 3 POINTER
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
public class Solution3455_ShortestMatchingSubstring_Approach1 {

    public int shortestMatchingSubstring(String text, String pattern) {
        int textLength = text.length();
        int patternLength = pattern.length();
        if (patternLength == 2) {
            return 0;
        }

        List<Integer> starPositions = new ArrayList<>();
        for (int i = 0; i < patternLength; i++) {
            if (pattern.charAt(i) == '*') {
                starPositions.add(i);
            }
        }

        String prefix = pattern.substring(0, starPositions.get(0));
        String middle = pattern.substring(starPositions.get(0) + 1, starPositions.get(1));
        String suffix = pattern.substring(starPositions.get(1) + 1);

        int prefixLen = prefix.length();
        int middleLen = middle.length();
        int suffixLen = suffix.length();

        int[] prefixLPS = computeLPS(prefix + "#" + text);
        int[] middleLPS = computeLPS(middle + "#" + text);
        int[] suffixLPS = computeLPS(suffix + "#" + text);

        prefixLPS = Arrays.copyOfRange(prefixLPS, prefixLen + 1, prefixLPS.length);
        middleLPS = Arrays.copyOfRange(middleLPS, middleLen + 1, middleLPS.length);
        suffixLPS = Arrays.copyOfRange(suffixLPS, suffixLen + 1, suffixLPS.length);

        int minLength = Integer.MAX_VALUE;
        int i = 0, j = 0, k = 0;

        while (i + middleLen + suffixLen < textLength) {
            while (i < textLength && prefixLPS[i] != prefixLen)
                i++;
            if (i >= textLength)
                break;

            while (j < textLength && (j < i + middleLen || middleLPS[j] != middleLen))
                j++;
            if (j >= textLength)
                break;

            while (k < textLength && (k < j + suffixLen || suffixLPS[k] != suffixLen))
                k++;
            if (k >= textLength)
                break;

            minLength = Math.min(minLength, k - i + prefixLen);
            i++;
        }

        return minLength == Integer.MAX_VALUE ? -1 : minLength;
    }

    public int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int maxlen = 0;
        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(maxlen)) {
                maxlen++;
                lps[i] = maxlen;
                i++;
            } else {
                if (maxlen > 0) {
                    maxlen = lps[maxlen - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

}
