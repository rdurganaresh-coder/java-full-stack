package leetcode.two_pointers.lc_1961_check_if_string_is_a_prefix_of_array.java;

// Problem: Check If String Is a Prefix of Array
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1961 - Check If String Is a Prefix of Array (Easy)
 *
 * Given a string s and an array of strings words, determine whether s is a prefix string of words.
 *
 * A string s is a prefix string of words if s can be made by concatenating the first k strings in words for
 * some positive k no larger than words.length.
 *
 * Return true if s is a prefix string of words, or false otherwise.
 *
 * Example 1:
 *
 * Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
 * Output: true
 * Explanation:
 * s can be made by concatenating "i", "love", and "leetcode" together.
 *
 * Example 2:
 *
 * Input: s = "iloveleetcode", words = ["apples","i","love","leetcode"]
 * Output: false
 * Explanation:
 * It is impossible to make s using a prefix of arr.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 20
 *
 * - 1 <= s.length <= 1000
 *
 * - words[i] and s consist of only lowercase English letters.
 */
public class Solution1961_CheckIfStringIsAPrefixOfArray_Approach1 {

    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }
            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}
