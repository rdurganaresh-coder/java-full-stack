package leetcode.two_pointers.lc_1156_swap_for_longest_repeated_character_substring.java;

// Problem: Swap For Longest Repeated Character Substring
// Approach 3/3: MOST INTITUTIVE APPROACH !!!!!
// Source: https://leetcode.com/problems/swap-for-longest-repeated-character-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1156 - Swap For Longest Repeated Character Substring (Medium)
 *
 * You are given a string text. You can swap two of the characters in the text.
 *
 * Return the length of the longest substring with repeated characters.
 *
 * Example 1:
 *
 * Input: text = "ababa"
 * Output: 3
 * Explanation: We can swap the first 'b' with the last 'a', or the last 'b' with the first 'a'. Then, the
 * longest repeated character substring is "aaa" with length 3.
 *
 * Example 2:
 *
 * Input: text = "aaabaaa"
 * Output: 6
 * Explanation: Swap 'b' with the last 'a' (or the first 'a'), and we get longest repeated character
 * substring "aaaaaa" with length 6.
 *
 * Example 3:
 *
 * Input: text = "aaaaa"
 * Output: 5
 * Explanation: No need to swap, longest repeated character substring is "aaaaa" with length is 5.
 *
 * Constraints:
 *
 * - 1 <= text.length <= 2 * 10^4
 *
 * - text consist of lowercase English characters only.
 */
public class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3 {
    public int maxRepOpt1(String text) {
        int n = text.length();
        int[] totalCount = new int[26]; // har char ka total count

        for (char ch : text.toCharArray()) {
            totalCount[ch - 'a']++;
        }

        int ans = 0;

        // har character ke liye window check karenge
        for (char target = 'a'; target <= 'z'; target++) {
            if (totalCount[target - 'a'] == 0) continue; // agar wo char hai hi nahi

            int start = 0, countTarget = 0, extra = 0;

            for (int end = 0; end < n; end++) {
                if (text.charAt(end) == target) {
                    countTarget++;
                } else {
                    extra++;
                }

                // window me 1 se jyada "different char" nahi hona chahiye
                while (extra > 1) {
                    if (text.charAt(start) != target) extra--;
                    else countTarget--;
                    start++;
                }

                // current window ka length calculate karo
                int windowLen = end - start + 1;
                // agar is char ka total aur zyada hai, ek extra swap kar sakte ho
                ans = Math.max(ans, Math.min(windowLen, totalCount[target - 'a']));
            }
        }

        return ans;
    }
}
