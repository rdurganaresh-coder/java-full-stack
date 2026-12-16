package leetcode.strings.lc_1941_check_if_all_characters_have_equal_number_of_occurrences.java;

// Problem: Check if All Characters Have Equal Number of Occurrences
// Approach 1/3: Easy Java Solution | Check if All Characters Have Equal Occurrences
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
public class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1 {
    public boolean areOccurrencesEqual(String s) {
        int[] a = new int[26];

        for(char c : s.toCharArray()){
            a[c-'a']++;
        }

        int n = a[s.charAt(0)-'a'];

        for(int i=0;i<26;i++){
            if(a[i]>0 && a[i]!=n){
                return false;
            }
        }

        return true;
    }
}
