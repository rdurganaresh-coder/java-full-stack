package leetcode.dp.lc_3333_find_the_original_typed_string_ii.java;

// Problem: Find the Original Typed String II
// Approach 2/3: Group Karlo, Multiply Karlo, DP Se Minus Karlo
// Source: https://leetcode.com/problems/find-the-original-typed-string-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3333 - Find the Original Typed String II (Hard)
 *
 * Alice is attempting to type a specific string on her computer. However, she tends to be clumsy and may
 * press a key for too long, resulting in a character being typed multiple times.
 *
 * You are given a string word, which represents the final output displayed on Alice's screen. You are also
 * given a positive integer k.
 *
 * Return the total number of possible original strings that Alice might have intended to type, if she was
 * trying to type a string of size at least k.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: word = "aabbccdd", k = 7
 *
 * Output: 5
 *
 * Explanation:
 *
 * The possible strings are: "aabbccdd", "aabbccd", "aabbcdd", "aabccdd", and "abbccdd".
 *
 * Example 2:
 *
 * Input: word = "aabbccdd", k = 8
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only possible string is "aabbccdd".
 *
 * Example 3:
 *
 * Input: word = "aaabbb", k = 3
 *
 * Output: 8
 *
 * Constraints:
 *
 * - 1 <= word.length <= 5 * 10^5
 *
 * - word consists only of lowercase English letters.
 *
 * - 1 <= k <= 2000
 */
public class Solution3333_FindTheOriginalTypedStringIi_Approach2 {

    private static final int mod = 1000000007;

    public int possibleStringCount(String word, int k) {
        int n = word.length();
        // Group ka size count karne ke liye
        int currentCount = 1;

        // Sab group sizes yahan store karenge
        List<Integer> groupSizes = new ArrayList<>();

        // Group sizes banao
        for (int i = 1; i < n; ++i) {
            if (word.charAt(i) == word.charAt(i - 1)) {
                currentCount++;
            } else {
                groupSizes.add(currentCount);
                currentCount = 1;
            }
        }
        groupSizes.add(currentCount);

        // Total combinations without restriction
        long totalWays = 1;
        for (int size : groupSizes) {
            totalWays = (totalWays * size) % mod;
        }

        // Agar groups k se jyada ya barabar hain, koi problem nahi
        if (groupSizes.size() >= k) {
            return (int) totalWays;
        }

        // DP Arrays
        int[] dp = new int[k]; // dp[j] = number of ways using j+1 groups
        int[] prefixSum = new int[k]; // prefix sum to optimize DP

        dp[0] = 1;
        Arrays.fill(prefixSum, 1);

        // Har group process karo
        for (int i = 0; i < groupSizes.size(); ++i) {
            int groupSize = groupSizes.get(i);
            int[] newDp = new int[k];

            for (int j = 1; j < k; ++j) {
                // Ye prefix sum se calculate ho raha hai
                newDp[j] = prefixSum[j - 1];

                // Agar ye group include karne se extra ho ja raha hai toh subtract karo
                if (j - groupSize - 1 >= 0) {
                    newDp[j] = (newDp[j] - prefixSum[j - groupSize - 1] + mod) % mod;
                }
            }

            // Naya prefix sum banaye
            int[] newPrefix = new int[k];
            newPrefix[0] = newDp[0];
            for (int j = 1; j < k; ++j) {
                newPrefix[j] = (newPrefix[j - 1] + newDp[j]) % mod;
            }

            dp = newDp;
            prefixSum = newPrefix;
        }

        // Total ways me se wo subtract karo jo exactly k groups se ban rahe hain
        return (int) ((totalWays - prefixSum[k - 1] + mod) % mod);
    }
}
