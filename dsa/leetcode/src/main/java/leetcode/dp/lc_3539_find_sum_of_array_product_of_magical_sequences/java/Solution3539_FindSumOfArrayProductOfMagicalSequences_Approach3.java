package leetcode.dp.lc_3539_find_sum_of_array_product_of_magical_sequences.java;

// Problem: Find Sum of Array Product of Magical Sequences
// Approach 3/3: From Brute force to Optimal DP Solution | C++ | Java | JavaScript | Python ✅
// Source: https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3539 - Find Sum of Array Product of Magical Sequences (Hard)
 *
 * You are given two integers, m and k, and an integer array nums.
 *
 * A sequence of integers seq is called magical if:
 *
 * - seq has a size of m.
 *
 * - 0 <= seq[i] < nums.length
 *
 * - The binary representation of 2^seq[0] + 2^seq[1] + ... + 2^seq[m - 1] has k set bits.
 *
 * The array product of this sequence is defined as prod(seq) = (nums[seq[0]] * nums[seq[1]] * ... *
 * nums[seq[m - 1]]).
 *
 * Return the sum of the array products for all valid magical sequences.
 *
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * A set bit refers to a bit in the binary representation of a number that has a value of 1.
 *
 * Example 1:
 *
 * Input: m = 5, k = 5, nums = [1,10,100,10000,1000000]
 *
 * Output: 991600007
 *
 * Explanation:
 *
 * All permutations of [0, 1, 2, 3, 4] are magical sequences, each with an array product of 10^13.
 *
 * Example 2:
 *
 * Input: m = 2, k = 2, nums = [5,4,3,2,1]
 *
 * Output: 170
 *
 * Explanation:
 *
 * The magical sequences are [0, 1], [0, 2], [0, 3], [0, 4], [1, 0], [1, 2], [1, 3], [1, 4], [2, 0], [2, 1],
 * [2, 3], [2, 4], [3, 0], [3, 1], [3, 2], [3, 4], [4, 0], [4, 1], [4, 2], and [4, 3].
 *
 * Example 3:
 *
 * Input: m = 1, k = 1, nums = [28]
 *
 * Output: 28
 *
 * Explanation:
 *
 * The only magical sequence is [0].
 *
 * Constraints:
 *
 * - 1 <= k <= m <= 30
 *
 * - 1 <= nums.length <= 50
 *
 * - 1 <= nums[i] <= 10^8
 */
public class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3 {
    private static final int MOD = 1000000007;
    private long[][][][] dp;
    private boolean[][][][] vis;
    private long[][] powNum;
    private long[][] C;
    private int n, m, k;
    
    public int magicalSum(int m, int k, int[] nums) {
        this.n = nums.length;
        this.m = m;
        this.k = k;
        
        // cache all powers so we don't recalculate them a million times
        powNum = new long[n][m + 1];
        for (int i = 0; i < n; i++) {
            powNum[i][0] = 1;
            for (int j = 1; j <= m; j++) {
                powNum[i][j] = (powNum[i][j - 1] * nums[i]) % MOD;
            }
        }
        
        // Pascal's triangle - tells us how many ways to arrange stuff
        C = new long[m + 1][m + 1];
        for (int i = 0; i <= m; i++) {
            C[i][0] = C[i][i] = 1;
            for (int j = 1; j < i; j++) {
                C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD;
            }
        }
        
        // memo table for our recursion
        dp = new long[n + 1][m + 1][m + 1][k + 1];
        vis = new boolean[n + 1][m + 1][m + 1][k + 1];
        
        return (int)dfs(0, 0, 0, 0);
    }
    
    private long dfs(int pos, int carry, int used, int ones) {
        if (pos == n) {
            // handle any leftover carry bits at the end
            int extra = 0;
            int c = carry;
            while (c > 0) {
                if ((c & 1) == 1) extra++;
                c >>= 1;
            }
            return (used == m && ones + extra == k) ? 1 : 0;
        }
        
        if (ones > k) return 0; // early exit if we already have too many ones
        
        if (vis[pos][carry][used][ones]) return dp[pos][carry][used][ones];
        vis[pos][carry][used][ones] = true;
        
        long ans = 0;
        
        // try picking this index anywhere from 0 to (m-used) times
        for (int cnt = 0; cnt + used <= m; cnt++) {
            int total = carry + cnt; // binary addition: carry + new picks
            int bit = total & 1; // the bit we get at this position
            int nextCarry = total >> 1; // what carries forward
            int nextOnes = ones + bit;
            
            if (nextOnes > k) continue; // don't waste time on hopeless paths
            
            long subResult = dfs(pos + 1, nextCarry, used + cnt, nextOnes);
            if (subResult == 0) continue;
            
            // multiply by: ways to arrange × product contribution
            long ways = C[m - used][cnt];
            long prod = powNum[pos][cnt];
            ans = (ans + subResult % MOD * ways % MOD * prod % MOD) % MOD;
        }
        
        dp[pos][carry][used][ones] = ans;
        return ans;
    }
}
