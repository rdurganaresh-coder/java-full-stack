package leetcode.dp.lc_2466_count_ways_to_build_good_strings.java;

// Problem: Count Ways To Build Good Strings
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/count-ways-to-build-good-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2466 - Count Ways To Build Good Strings (Medium)
 *
 * Given the integers zero, one, low, and high, we can construct a string by starting with an empty string,
 * and then at each step perform either of the following:
 *
 * - Append the character '0' zero times.
 *
 * - Append the character '1' one times.
 *
 * This can be performed any number of times.
 *
 * A good string is a string constructed by the above process having a length between low and high (inclusive).
 *
 * Return the number of different good strings that can be constructed satisfying these properties. Since
 * the answer can be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: low = 3, high = 3, zero = 1, one = 1
 * Output: 8
 * Explanation:
 * One possible valid good string is "011".
 * It can be constructed as follows: "" -> "0" -> "01" -> "011".
 * All binary strings from "000" to "111" are good strings in this example.
 *
 * Example 2:
 *
 * Input: low = 2, high = 3, zero = 1, one = 2
 * Output: 5
 * Explanation: The good strings are "00", "11", "000", "110", and "011".
 *
 * Constraints:
 *
 * - 1 <= low <= high <= 10^5
 *
 * - 1 <= zero, one <= low
 */
public class Solution2466_CountWaysToBuildGoodStrings_Approach2 {
    // Use dp[i] to record to number of good strings of length i.
    int[] dp;
    int mod = 1_000_000_007;
    
    // Find the number of good strings of length `end`.
    private int dfs(int end, int zero, int one) {
        if (dp[end] != -1)
            return dp[end];
        int count = 0;
        if (end >= one) {
            count += dfs(end - one, zero, one);
        }
        if (end >= zero) {
            count += dfs(end - zero, zero, one);
        }
        dp[end] = count % mod;
        return dp[end];
    }
    
    public int countGoodStrings(int low, int high, int zero, int one) {
        dp = new int[high + 1];
        Arrays.fill(dp, -1);
        dp[0] = 1;
        
        // Add up the number of strings with each valid length [low ~ high].
        int answer = 0;
        for (int end = low; end <= high; ++end) {
            answer += dfs(end, zero, one);
            answer %= mod;
        }
        return answer;
    }
}
