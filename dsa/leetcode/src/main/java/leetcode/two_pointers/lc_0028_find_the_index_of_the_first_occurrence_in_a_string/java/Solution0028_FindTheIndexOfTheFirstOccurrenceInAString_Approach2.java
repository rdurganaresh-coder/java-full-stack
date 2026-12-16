package leetcode.two_pointers.lc_0028_find_the_index_of_the_first_occurrence_in_a_string.java;

// Problem: Find the Index of the First Occurrence in a String
// Approach 2/3: 【Video】Slicing approach
// Source: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/

import java.util.*;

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
public class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2 {
    public int strStr(String haystack, String needle) {
        if (haystack.length() < needle.length()) {
            return -1;
        }
        
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (haystack.substring(i, i + needle.length()).equals(needle)) {
                return i;
            }
        }
        
        return -1;        
    }
}
