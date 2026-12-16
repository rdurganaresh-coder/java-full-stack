package leetcode.strings.lc_3085_minimum_deletions_to_make_string_k_special.java;

// Problem: Minimum Deletions to Make String K-Special
// Approach 2/3: 💯🚀 100% beat || O(n) || Sorting + sliding window || Example walkthrough 📊✨
// Source: https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3085 - Minimum Deletions to Make String K-Special (Medium)
 *
 * You are given a string word and an integer k.
 *
 * We consider word to be k-special if |freq(word[i]) - freq(word[j])| <= k for all indices i and j in the
 * string.
 *
 * Here, freq(x) denotes the frequency of the character x in word, and |y| denotes the absolute value of y.
 *
 * Return the minimum number of characters you need to delete to make word k-special.
 *
 * Example 1:
 *
 * Input: word = "aabcaba", k = 0
 *
 * Output: 3
 *
 * Explanation: We can make word 0-special by deleting 2 occurrences of "a" and 1 occurrence of "c".
 * Therefore, word becomes equal to "baba" where freq('a') == freq('b') == 2.
 *
 * Example 2:
 *
 * Input: word = "dabdcbdcdcd", k = 2
 *
 * Output: 2
 *
 * Explanation: We can make word 2-special by deleting 1 occurrence of "a" and 1 occurrence of "d".
 * Therefore, word becomes equal to "bdcbdcdcd" where freq('b') == 2, freq('c') == 3, and freq('d') == 4.
 *
 * Example 3:
 *
 * Input: word = "aaabaaa", k = 2
 *
 * Output: 1
 *
 * Explanation: We can make word 2-special by deleting 1 occurrence of "b". Therefore, word becomes equal to
 * "aaaaaa" where each letter's frequency is now uniformly 6.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 10^5
 *
 * - 0 <= k <= 10^5
 *
 * - word consists only of lowercase English letters.
 */
public class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2 {
    public int minimumDeletions(String word, int k) {
        // 1. Count character frequencies
        int[] freq = new int[26];
        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }

        // 2. Extract non-zero freqs into updated[], track size
        int[] updated = new int[26];
        int size = 0;
        for (int f : freq) {
            if (f > 0) updated[size++] = f;
        }

        // 3. Sort only the used portion
        Arrays.sort(updated, 0, size);

        int min = Integer.MAX_VALUE;          // best answer so far
        int totalSum = word.length();         // sum of all frequencies
        int deletedLeftSum = 0;               // sum of freqs fully deleted on left
        int sumInWindow = 0;                  // sum of freqs inside [i..j)
        int j = 0;                            // right pointer for window

        // 4. Slide the window start i across all frequencies
        for (int i = 0; i < size; i++) {
            int from = updated[i];
            int to = from + k;

            // Expand right pointer while freq ≤ to
            while (j < size && updated[j] <= to) {
                sumInWindow += updated[j++];
            }

            // Elements to the right of window: [j..size-1]
            int countRight = size - j;
            int sumRight = totalSum - sumInWindow;
            // If we want them all to be at most `to`, we must delete:
            // sumRight - (countRight * to)
            int deletionsRight = sumRight - countRight * to;

            // Total deletions = left deletions + right deletions
            int totalDel = deletedLeftSum + deletionsRight;
            min = Math.min(min, totalDel);

            // Move window start forward by “deleting” updated[i] from window/total
            totalSum -= updated[i];
            deletedLeftSum += updated[i];
            sumInWindow -= updated[i];
        }

        return min;
    }
}
