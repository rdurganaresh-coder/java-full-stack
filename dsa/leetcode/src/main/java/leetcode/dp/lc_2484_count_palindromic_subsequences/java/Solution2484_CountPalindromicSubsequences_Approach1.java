package leetcode.dp.lc_2484_count_palindromic_subsequences.java;

// Problem: Count Palindromic Subsequences
// Approach 1/2: 3D prefix and suffix arrays
// Source: https://leetcode.com/problems/count-palindromic-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2484 - Count Palindromic Subsequences (Hard)
 *
 * Given a string of digits s, return the number of palindromic subsequences of s having length 5. Since the
 * answer may be very large, return it modulo 10^9 + 7.
 *
 * Note:
 *
 * - A string is palindromic if it reads the same forward and backward.
 *
 * - A subsequence is a string that can be derived from another string by deleting some or no characters
 * without changing the order of the remaining characters.
 *
 * Example 1:
 *
 * Input: s = "103301"
 * Output: 2
 * Explanation:
 * There are 6 possible subsequences of length 5: "10330","10331","10301","10301","13301","03301".
 * Two of them (both equal to "10301") are palindromic.
 *
 * Example 2:
 *
 * Input: s = "0000000"
 * Output: 21
 * Explanation: All 21 subsequences are "00000", which is palindromic.
 *
 * Example 3:
 *
 * Input: s = "9999900000"
 * Output: 2
 * Explanation: The only two palindromic subsequences are "99999" and "00000".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of digits.
 */
public class Solution2484_CountPalindromicSubsequences_Approach1 {
    private static final int MOD = (int) 1e9 + 7;

    public int countPalindromes(String s) {
        int n = s.length();

        if(n < 5) {
            return 0;
        }

        long[][][] prefixDp = new long[n][10][10];
        long[][][] suffixDp = new long[n][10][10];
        long[] numCounts = new long[10];

        for(int i = 0; i < n; i++) {
            int currNum = s.charAt(i) - '0';
            if(i > 0) {
                // copying previous (j, k) count to next i to carry forward the (i, j) counts to next i
                for (int j = 0; j < 10; j++) {
                    for (int k = 0; k < 10; k++) {
                        prefixDp[i][j][k] = prefixDp[i-1][j][k];
                    }
                }
            }
            // append currNum to k to form a string of length 2, so in total strings will be count of currNums
            for(int k = 0; k < 10; k++) {
                prefixDp[i][k][currNum] += numCounts[k];
            }
            numCounts[currNum]++;
        }

        numCounts = new long[10];
        for(int i = n-1; i >= 0; i--) {
            if(i < n-1) {
                // copying next (j, k) count to previous i to carry forward the (i, j) counts to prev i
                for (int j = 0; j < 10; j++) {
                    for (int k = 0; k < 10; k++) {
                        suffixDp[i][j][k] = suffixDp[i+1][j][k];
                    }
                }
            }
            int currNum = s.charAt(i) - '0';
            // append currNum to k to form a string of length 2, so in total strings will be count of currNums
            for(int k = 0; k < 10; k++) {
                suffixDp[i][currNum][k] += numCounts[k];
            }
            numCounts[currNum]++;
        }

        long ans = 0;
        for(int i = 2; i < n-2; i++) {
            for(int j = 0; j < 10; j++) {
                for(int k = 0; k < 10; k++) {
                    // left of i is (j, k) which is matched with right of i which is (k, j)
                    ans = (ans + prefixDp[i-1][j][k] * suffixDp[i+1][k][j]) % MOD;
                }
            }
        }

        return (int) ans % MOD;
    }

}
