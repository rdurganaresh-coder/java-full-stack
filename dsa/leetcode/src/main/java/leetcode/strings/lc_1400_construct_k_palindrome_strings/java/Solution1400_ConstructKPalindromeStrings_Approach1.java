package leetcode.strings.lc_1400_construct_k_palindrome_strings.java;

// Problem: Construct K Palindrome Strings
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/construct-k-palindrome-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1400 - Construct K Palindrome Strings (Medium)
 *
 * Given a string s and an integer k, return true if you can use all the characters in s to construct non-
 * empty k palindrome strings or false otherwise.
 *
 * Example 1:
 *
 * Input: s = "annabelle", k = 2
 * Output: true
 * Explanation: You can construct two palindromes using all characters in s.
 * Some possible constructions "anna" + "elble", "anbna" + "elle", "anellena" + "b"
 *
 * Example 2:
 *
 * Input: s = "leetcode", k = 3
 * Output: false
 * Explanation: It is impossible to construct 3 palindromes using all the characters of s.
 *
 * Example 3:
 *
 * Input: s = "true", k = 4
 * Output: true
 * Explanation: The only possible solution is to put each character in a separate string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 *
 * - 1 <= k <= 10^5
 */
public class Solution1400_ConstructKPalindromeStrings_Approach1 {

    public boolean canConstruct(String s, int k) {
        // Handle edge cases
        if (s.length() < k) return false;
        if (s.length() == k) return true;

        // Initialize frequency array and oddCount
        int[] freq = new int[26];
        int oddCount = 0;

        // Increment the value of the index corresponding to the current character
        for (char chr : s.toCharArray()) {
            freq[chr - 'a']++;
        }

        // Count the number of characters that appear an odd number of times in s
        for (int count : freq) {
            if (count % 2 == 1) {
                oddCount++;
            }
        }

        // Return if the number of odd frequencies is less than or equal to k
        return oddCount <= k;
    }
}
