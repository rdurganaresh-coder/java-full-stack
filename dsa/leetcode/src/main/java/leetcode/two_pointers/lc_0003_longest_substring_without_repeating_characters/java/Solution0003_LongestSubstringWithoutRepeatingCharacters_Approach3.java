package leetcode.two_pointers.lc_0003_longest_substring_without_repeating_characters.java;

// Problem: Longest Substring Without Repeating Characters
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/longest-substring-without-repeating-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3 - Longest Substring Without Repeating Characters (Medium)
 *
 * Given a string s, find the length of the longest substring without duplicate characters.
 *
 * Example 1:
 *
 * Input: s = "abcabcbb"
 * Output: 3
 * Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
 *
 * Example 2:
 *
 * Input: s = "bbbbb"
 * Output: 1
 * Explanation: The answer is "b", with the length of 1.
 *
 * Example 3:
 *
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: The answer is "wke", with the length of 3.
 * Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 *
 * Constraints:
 *
 * - 0 <= s.length <= 10^5
 *
 * - s consists of English letters, digits, symbols and spaces.
 */
public class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3 {

    public int lengthOfLongestSubstring(String s) {
            List<Character> substringL = new ArrayList<>();
            int largestlength = 0;
            for(int right = 0; right < s.length(); right++) {
                if(substringL.contains(s.charAt(right))) { 
                    // get the index of the char
                    int index = substringL.indexOf(s.charAt(right));
                    substringL.remove(index);
                    if(index > 0)
                        substringL.subList(0, index).clear();
                }
                substringL.add(s.charAt(right));
                largestlength = Math.max(largestlength, substringL.size());
            }
            return largestlength;
    }
}
