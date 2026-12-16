package leetcode.strings.lc_0409_longest_palindrome.java;

// Problem: Longest Palindrome
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/longest-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #409 - Longest Palindrome (Easy)
 *
 * Given a string s which consists of lowercase or uppercase letters, return the length of the longest
 * palindrome that can be built with those letters.
 *
 * Letters are case sensitive, for example, "Aa" is not considered a palindrome.
 *
 * Example 1:
 *
 * Input: s = "abccccdd"
 * Output: 7
 * Explanation: One longest palindrome that can be built is "dccaccd", whose length is 7.
 *
 * Example 2:
 *
 * Input: s = "a"
 * Output: 1
 * Explanation: The longest palindrome that can be built is "a", whose length is 1.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2000
 *
 * - s consists of lowercase and/or uppercase English letters only.
 */
public class Solution0409_LongestPalindrome_Approach2 {

    public int longestPalindrome(String s) {
        int oddFreqCharsCount = 0;
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Loop over the string
        for (char c : s.toCharArray()) {
            // Update count of current character
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);

            // If the current freq of the character is odd,
            // increment oddCount
            if ((frequencyMap.get(c) % 2) == 1) {
                oddFreqCharsCount++;
            } else {
                oddFreqCharsCount--;
            }
        }

        // If there are characters with odd frequencies, we are
        // guaranteed to have at least one letter left unmatched,
        // which can make the center of an odd length palindrome.
        if (oddFreqCharsCount > 0) {
            return s.length() - oddFreqCharsCount + 1;
        } else {
            return s.length();
        }
    }
}
