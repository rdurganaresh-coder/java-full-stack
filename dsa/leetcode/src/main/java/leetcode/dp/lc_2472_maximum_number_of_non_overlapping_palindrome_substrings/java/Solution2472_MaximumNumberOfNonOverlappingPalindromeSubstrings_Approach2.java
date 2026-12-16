package leetcode.dp.lc_2472_maximum_number_of_non_overlapping_palindrome_substrings.java;

// Problem: Maximum Number of Non-overlapping Palindrome Substrings
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2472 - Maximum Number of Non-overlapping Palindrome Substrings (Hard)
 *
 * You are given a string s and a positive integer k.
 *
 * Select a set of non-overlapping substrings from the string s that satisfy the following conditions:
 *
 * - The length of each substring is at least k.
 *
 * - Each substring is a palindrome.
 *
 * Return the maximum number of substrings in an optimal selection.
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "abaccdbbd", k = 3
 * Output: 2
 * Explanation: We can select the substrings underlined in s = "abaccdbbd". Both "aba" and "dbbd" are
 * palindromes and have a length of at least k = 3.
 * It can be shown that we cannot find a selection with more than two valid substrings.
 *
 * Example 2:
 *
 * Input: s = "adbcda", k = 2
 * Output: 0
 * Explanation: There is no palindrome substring of length at least 2 in the string.
 *
 * Constraints:
 *
 * - 1 <= k <= s.length <= 2000
 *
 * - s consists of lowercase English letters.
 */
public class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2 {

    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int ans = 0,
            start = 0;

        for (int r = k - 1; r < n; ++r) {
            int l = r - k + 1;
            if (l >= start && check(s, l, r)) {
                ++ans;
                start = r + 1;
                continue;
            }

            l = r - k;
            if (l >= start && check(s, l, r)) {
                ++ans;
                start = r + 1;
            }
        }

        return ans;
    }

    private boolean check(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                return false;
            }
        }
        return true;
    }
}
