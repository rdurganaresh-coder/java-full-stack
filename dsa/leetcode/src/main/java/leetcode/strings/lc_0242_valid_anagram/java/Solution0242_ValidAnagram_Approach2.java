package leetcode.strings.lc_0242_valid_anagram.java;

// Problem: Valid Anagram
// Approach 2/3: Clean ✅ | Simple ✨ | Beats 💯% | 3-Liner 📝| Easy to Understand 💡 
// Source: https://leetcode.com/problems/valid-anagram/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #242 - Valid Anagram (Easy)
 *
 * Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 *
 * Example 1:
 *
 * Input: s = "anagram", t = "nagaram"
 *
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "rat", t = "car"
 *
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 5 * 10^4
 *
 * - s and t consist of lowercase English letters.
 *
 * Follow up: What if the inputs contain Unicode characters? How would you adapt your solution to such a case?
 */
public class Solution0242_ValidAnagram_Approach2 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] arr = new int[26];

        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
            arr[t.charAt(i) - 'a']--;
        }

        for (int check : arr) {
            if (check != 0)
                return false;
        }

        return true;
    }
}
