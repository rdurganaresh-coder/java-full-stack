package leetcode.two_pointers.lc_0028_find_the_index_of_the_first_occurrence_in_a_string.java;

// Problem: Find the Index of the First Occurrence in a String
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/

import java.util.*;

// Solution One
/**
 * [PROBLEM STATEMENT]
 * #28 - Find the Index of the First Occurrence in a String (Easy)
 *
 * Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or
 * -1 if needle is not part of haystack.
 *
 * Example 1:
 *
 * Input: haystack = "sadbutsad", needle = "sad"
 * Output: 0
 * Explanation: "sad" occurs at index 0 and 6.
 * The first occurrence is at index 0, so we return 0.
 *
 * Example 2:
 *
 * Input: haystack = "leetcode", needle = "leeto"
 * Output: -1
 * Explanation: "leeto" did not occur in "leetcode", so we return -1.
 *
 * Constraints:
 *
 * - 1 <= haystack.length, needle.length <= 10^4
 *
 * - haystack and needle consist of only lowercase English characters.
 */
public class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3 {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) {
            return 0;
        }
        int[] lps = new int[needle.length()];

        int prevLPS = 0, i = 1;
        while (i < needle.length()) {
            if (needle.charAt(i) == needle.charAt(prevLPS)) {
                lps[i] = ++prevLPS;
                i++;
            } else {
                if (prevLPS == 0) {
                    lps[i] = 0;
                    i++;
                } else {
                    prevLPS = lps[prevLPS - 1];
                }
            }
        }

        int j = 0;  // ptr for needle
        for (i = 0; i < haystack.length(); ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
            } else {
                if (j == 0) {
                    i++;
                } else {
                    j = lps[j - 1];
                }
            }
            if (j == needle.length()) {
                return i - j;
            }
        }
        return -1;
    }
}

// Solution Two (Linear search using indexOf method for arrays)
class Solution {
    public int strStr(String haystack, String needle) {
        int result = 0;
        if (haystack.length() <= 0 && needle.length() > 0) return -1;
        if (haystack.length() != 0) {
            int occurence = haystack.indexOf(needle);
            if (occurence == -1) 
                return occurence;
            result = occurence;
        }
        return result;
    }
}
