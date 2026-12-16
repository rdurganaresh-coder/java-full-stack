package leetcode.strings.lc_2131_longest_palindrome_by_concatenating_two_letter_words.java;

// Problem: Longest Palindrome by Concatenating Two Letter Words
// Approach 3/3: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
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
public class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3 {
    public int longestPalindrome(String[] words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        int ans = 0;
        boolean hasCenter = false;

        for (String word : new HashSet<>(freq.keySet())) {
            String rev = new StringBuilder(word).reverse().toString();
            if (word.equals(rev)) {
                int count = freq.get(word);
                ans += (count / 2) * 4;
                if (count % 2 == 1) hasCenter = true;
            } else if (freq.containsKey(rev)) {
                int pairs = Math.min(freq.get(word), freq.get(rev));
                ans += pairs * 4;
                freq.put(rev, 0);
            }
        }

        if (hasCenter) ans += 2;
        return ans;
    }
}
