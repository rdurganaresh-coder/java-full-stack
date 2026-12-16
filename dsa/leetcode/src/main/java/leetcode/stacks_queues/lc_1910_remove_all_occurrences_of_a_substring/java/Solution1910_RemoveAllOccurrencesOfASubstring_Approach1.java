package leetcode.stacks_queues.lc_1910_remove_all_occurrences_of_a_substring.java;

// Problem: Remove All Occurrences of a Substring
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/remove-all-occurrences-of-a-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1910 - Remove All Occurrences of a Substring (Medium)
 *
 * Given two strings s and part, perform the following operation on s until all occurrences of the substring
 * part are removed:
 *
 * - Find the leftmost occurrence of the substring part and remove it from s.
 *
 * Return s after removing all occurrences of part.
 *
 * A substring is a contiguous sequence of characters in a string.
 *
 * Example 1:
 *
 * Input: s = "daabcbaabcbc", part = "abc"
 * Output: "dab"
 * Explanation: The following operations are done:
 * - s = "daabcbaabcbc", remove "abc" starting at index 2, so s = "dabaabcbc".
 * - s = "dabaabcbc", remove "abc" starting at index 4, so s = "dababc".
 * - s = "dababc", remove "abc" starting at index 3, so s = "dab".
 * Now s has no occurrences of "abc".
 *
 * Example 2:
 *
 * Input: s = "axxxxyyyyb", part = "xy"
 * Output: "ab"
 * Explanation: The following operations are done:
 * - s = "axxxxyyyyb", remove "xy" starting at index 4 so s = "axxxyyyb".
 * - s = "axxxyyyb", remove "xy" starting at index 3 so s = "axxyyb".
 * - s = "axxyyb", remove "xy" starting at index 2 so s = "axyb".
 * - s = "axyb", remove "xy" starting at index 1 so s = "ab".
 * Now s has no occurrences of "xy".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - 1 <= part.length <= 1000
 *
 * - s and part consists of lowercase English letters.
 */
public class Solution1910_RemoveAllOccurrencesOfASubstring_Approach1 {

    public String removeOccurrences(String s, String part) {
        // Continue removing occurrences of 'part' as long as it exists in 's'
        while (s.contains(part)) {
            // Find the index of the leftmost occurrence of 'part'
            int partStartIndex = s.indexOf(part);

            // Remove the substring 'part' from 's' by concatenating the segments before and after 'part'
            s =
                s.substring(0, partStartIndex) +
                s.substring(partStartIndex + part.length());
        }
        // Return the updated string after all occurrences are removed
        return s;
    }
}
