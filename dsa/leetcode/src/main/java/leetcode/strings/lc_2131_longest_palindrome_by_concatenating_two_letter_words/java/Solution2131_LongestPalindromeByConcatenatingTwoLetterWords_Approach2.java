package leetcode.strings.lc_2131_longest_palindrome_by_concatenating_two_letter_words.java;

// Problem: Longest Palindrome by Concatenating Two Letter Words
// Approach 2/3: [Java/Python 3]  One pass w/ brief explanation and analysis.
// Source: https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2131 - Longest Palindrome by Concatenating Two Letter Words (Medium)
 *
 * You are given an array of strings words. Each element of words consists of two lowercase English letters.
 *
 * Create the longest possible palindrome by selecting some elements from words and concatenating them in
 * any order. Each element can be selected at most once.
 *
 * Return the length of the longest palindrome that you can create. If it is impossible to create any
 * palindrome, return 0.
 *
 * A palindrome is a string that reads the same forward and backward.
 *
 * Example 1:
 *
 * Input: words = ["lc","cl","gg"]
 * Output: 6
 * Explanation: One longest palindrome is "lc" + "gg" + "cl" = "lcggcl", of length 6.
 * Note that "clgglc" is another longest palindrome that can be created.
 *
 * Example 2:
 *
 * Input: words = ["ab","ty","yt","lc","cl","ab"]
 * Output: 8
 * Explanation: One longest palindrome is "ty" + "lc" + "cl" + "yt" = "tylcclyt", of length 8.
 * Note that "lcyttycl" is another longest palindrome that can be created.
 *
 * Example 3:
 *
 * Input: words = ["cc","ll","xx"]
 * Output: 2
 * Explanation: One longest palindrome is "cc", of length 2.
 * Note that "ll" is another longest palindrome that can be created, and so is "xx".
 *
 * Constraints:
 *
 * - 1 <= words.length <= 10^5
 *
 * - words[i].length == 2
 *
 * - words[i] consists of lowercase English letters.
 */
public class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2 {
    public int longestPalindrome(String[] words) {
            Map<String, Integer> nonPaired = new HashMap<>();
            int pairs = 0, sym = 0;
            for (String w : words) {
                String reverse = new StringBuilder(w).reverse().toString();
                if (nonPaired.getOrDefault(reverse, 0) > 0) { // Find a counterpart for w among non-paired words.
                    ++pairs;                                  // Increase the counter by 1.  
                    nonPaired.merge(reverse, -1, Integer::sum); // Decrease reverse by 1 since it has been counted in pairs.
                    sym -= w.charAt(0) == w.charAt(1) ? 1 : 0; // Decrease sym by 1 since it has been counted in pairs. 
                }else {
                    nonPaired.merge(w, 1, Integer::sum); // Increase the occurrence of w. 
                    sym += w.charAt(0) == w.charAt(1) ? 1 : 0; // Increase sym by 1. 
                }
            }
            return 4 * pairs + (sym > 0 ? 2 : 0);        
        }
}
