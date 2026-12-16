package leetcode.strings.lc_3456_find_special_substring_of_length_k.java;

// Problem: Find Special Substring of Length K
// Approach 2/3: Super Simple Approch ✅ 🚀 | 100% Beats 🔥 | C++ | Java | Python | JS
// Source: https://leetcode.com/problems/find-special-substring-of-length-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3456 - Find Special Substring of Length K (Easy)
 *
 * You are given a string s and an integer k.
 *
 * Determine if there exists a substring of length exactly k in s that satisfies the following conditions:
 *
 * - The substring consists of only one distinct character (e.g., "aaa" or "bbb").
 *
 * - If there is a character immediately before the substring, it must be different from the character in
 * the substring.
 *
 * - If there is a character immediately after the substring, it must also be different from the character
 * in the substring.
 *
 * Return true if such a substring exists. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "aaabaaa", k = 3
 *
 * Output: true
 *
 * Explanation:
 *
 * The substring s[4..6] == "aaa" satisfies the conditions.
 *
 * - It has a length of 3.
 *
 * - All characters are the same.
 *
 * - The character before "aaa" is 'b', which is different from 'a'.
 *
 * - There is no character after "aaa".
 *
 * Example 2:
 *
 * Input: s = "abc", k = 2
 *
 * Output: false
 *
 * Explanation:
 *
 * There is no substring of length 2 that consists of one distinct character and satisfies the conditions.
 *
 * Constraints:
 *
 * - 1 <= k <= s.length <= 100
 *
 * - s consists of lowercase English letters only.
 */
public class Solution3456_FindSpecialSubstringOfLengthK_Approach2 {
    public boolean hasSpecialSubstring(String s, int k) {
        if (s.length() < k) return false; // 🚫 If string is smaller than k, no valid substring exists

        for (int i = 0; i <= s.length() - k; i++) { // 🔍 Iterate through all possible substrings of length k
            int count = 1; // 🧮 Count consecutive identical characters

            // ✅ Check if all k characters in the substring are the same
            for (int j = i; j < i + k - 1; j++) {
                if (s.charAt(j) == s.charAt(j + 1)) {
                    count++; // ➕ Increase count if consecutive characters are the same
                } else {
                    break; // ❌ Break if mismatch occurs
                }
            }

            // 🔎 Ensure the substring is not part of a larger group
            if (count == k && (i == 0 || s.charAt(i - 1) != s.charAt(i)) && 
                (i + k == s.length() || s.charAt(i + k) != s.charAt(i))) {
                return true; // 🎯 Found a valid special substring
            }
        }

        return false; // ❌ No valid substring found
    }
}

};
