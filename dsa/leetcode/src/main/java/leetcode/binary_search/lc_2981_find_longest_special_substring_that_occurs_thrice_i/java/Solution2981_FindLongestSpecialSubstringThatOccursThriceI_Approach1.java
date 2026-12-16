package leetcode.binary_search.lc_2981_find_longest_special_substring_that_occurs_thrice_i.java;

// Problem: Find Longest Special Substring That Occurs Thrice I
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2981 - Find Longest Special Substring That Occurs Thrice I (Medium)
 *
 * You are given a string s that consists of lowercase English letters.
 *
 * A string is called special if it is made up of only a single character. For example, the string "abc" is
 * not special, whereas the strings "ddd", "zz", and "f" are special.
 *
 * Return the length of the longest special substring of s which occurs at least thrice, or -1 if no special
 * substring occurs at least thrice.
 *
 * A substring is a contiguous non-empty sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "aaaa"
 * Output: 2
 * Explanation: The longest special substring which occurs thrice is "aa": substrings "aaaa", "aaaa", and "aaaa".
 * It can be shown that the maximum length achievable is 2.
 *
 * Example 2:
 *
 * Input: s = "abcdef"
 * Output: -1
 * Explanation: There exists no special substring which occurs at least thrice. Hence return -1.
 *
 * Example 3:
 *
 * Input: s = "abcaba"
 * Output: 1
 * Explanation: The longest special substring which occurs thrice is "a": substrings "abcaba", "abcaba", and
 * "abcaba".
 * It can be shown that the maximum length achievable is 1.
 *
 * Constraints:
 *
 * - 3 <= s.length <= 50
 *
 * - s consists of only lowercase English letters.
 */
public class Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1 {

    public int maximumLength(String s) {
        // Create a HashMap to store the count of all substrings
        HashMap<String, Integer> count = new HashMap<>();

        // Iterate through the string to create substrings
        for (int start = 0; start < s.length(); start++) {
            StringBuilder currString = new StringBuilder();

            for (int end = start; end < s.length(); end++) {
                // If the string is empty, or the current character is equal to
                // the previously added character, then add it to the HashMap.
                // Otherwise, break the iteration.
                if (
                    currString.length() == 0 ||
                    currString.charAt(currString.length() - 1) == s.charAt(end)
                ) {
                    currString.append(s.charAt(end)); // Use append instead of concatenation
                    count.put(
                        currString.toString(),
                        count.getOrDefault(currString.toString(), 0) + 1
                    );
                } else {
                    break;
                }
            }
        }

        // Create a variable ans to store the longest length of substring with
        // frequency at least 3.
        int ans = 0;
        for (String str : count.keySet()) {
            if (count.get(str) >= 3 && str.length() > ans) ans = str.length();
        }

        if (ans == 0) return -1;
        return ans;
    }
}
