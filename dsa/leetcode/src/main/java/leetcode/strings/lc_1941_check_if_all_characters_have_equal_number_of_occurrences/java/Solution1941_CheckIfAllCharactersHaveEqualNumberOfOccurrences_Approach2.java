package leetcode.strings.lc_1941_check_if_all_characters_have_equal_number_of_occurrences.java;

// Problem: Check if All Characters Have Equal Number of Occurrences
// Approach 2/3: 1941. Check if All Characters Have Equal Number of Occurrences
// Source: https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1941 - Check if All Characters Have Equal Number of Occurrences (Easy)
 *
 * Given a string s, return true if s is a good string, or false otherwise.
 *
 * A string s is good if all the characters that appear in s have the same number of occurrences (i.e., the
 * same frequency).
 *
 * Example 1:
 *
 * Input: s = "abacbc"
 * Output: true
 * Explanation: The characters that appear in s are 'a', 'b', and 'c'. All characters occur 2 times in s.
 *
 * Example 2:
 *
 * Input: s = "aaabb"
 * Output: false
 * Explanation: The characters that appear in s are 'a' and 'b'.
 * 'a' occurs 3 times while 'b' occurs 2 times, which is not the same number of times.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists of lowercase English letters.
 */
public class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2 {
       public boolean areOccurrencesEqual(String se) {
       String ss = se.replaceAll(String.valueOf(se.charAt(0)), "");
        for (int i = 0; i < se.length(); i++) {
            String s= se ;
            if (s.charAt(i)!= s.charAt(0)) {
                if (s.replaceAll(String.valueOf(s.charAt(i)), "").length() != ss.length()) return false;
            }
        }
        return true;
    }
}
