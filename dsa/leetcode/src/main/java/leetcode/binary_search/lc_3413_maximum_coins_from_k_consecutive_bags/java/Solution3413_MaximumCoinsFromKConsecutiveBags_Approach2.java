package leetcode.binary_search.lc_3413_maximum_coins_from_k_consecutive_bags.java;

// Problem: Maximum Coins From K Consecutive Bags
// Approach 2/3: Java | Fixing Start/End - Prefix | Sliding Window | 2 - Approaches
// Source: https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3413 - Maximum Coins From K Consecutive Bags (Medium)
 *
 * There are an infinite amount of bags on a number line, one bag for each coordinate. Some of these bags
 * contain coins.
 *
 * You are given a 2D array coins, where coins[i] = [l_i, r_i, c_i] denotes that every bag from l_i to r_i
 * contains c_i coins.
 *
 * The segments that coins contain are non-overlapping.
 *
 * You are also given an integer k.
 *
 * Return the maximum amount of coins you can obtain by collecting k consecutive bags.
 *
 * Example 1:
 *
 * Input: coins = [[8,10,1],[1,3,2],[5,6,4]], k = 4
 *
 * Output: 10
 *
 * Explanation:
 *
 * Selecting bags at positions [3, 4, 5, 6] gives the maximum number of coins: 2 + 0 + 4 + 4 = 10.
 *
 * Example 2:
 *
 * Input: coins = [[1,10,3]], k = 2
 *
 * Output: 6
 *
 * Explanation:
 *
 * Selecting bags at positions [1, 2] gives the maximum number of coins: 3 + 3 = 6.
 *
 * Constraints:
 *
 * - 1 <= coins.length <= 10^5
 *
 * - 1 <= k <= 10^9
 *
 * - coins[i] == [l_i, r_i, c_i]
 *
 * - 1 <= l_i <= r_i <= 10^9
 *
 * - 1 <= c_i <= 1000
 *
 * - The given segments are non-overlapping.
 */
public class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2 {
    public long maximumCoins(int[][] coins, int k) {
        int n = n=coins.length;
        Arrays.sort(coins, (a, b)->a[0]-b[0]);
        long[] prefix = prefix(coins, n);
        //System.out.println(Arrays.toString(prefix));
        
        long maxCoins = 0;
        for(int i=0;i<n;i++){
            int start = coins[i][0], end = coins[i][1];
            int reqEnd = start+k-1, reqStart = end-k+1;

            // Cost For start to reqEnd(start+k-1);
            // Find highest index which l<=reqEnd
            int ub = upperBound(coins, n, reqEnd);
            if(ub != -1) {
                long totoalCoins1 = prefix[ub+1] - prefix[i];
                long extraCoins1 = coins[ub][2] * 1l * Math.max(coins[ub][1]-reqEnd, 0);
                maxCoins = Math.max(maxCoins, totoalCoins1 - extraCoins1);
            }
            

            // Cost For reqStart(end-k+1) to end;
            // Find smallest index which h>=reqStart
            int lb = lowerBound(coins, n, reqStart);
            if(lb < n) {
                long totoalCoins2 = prefix[i+1] - prefix[lb];
                long extraCoins2 = coins[lb][2] * 1l * Math.max(reqStart-coins[lb][0], 0);
                maxCoins = Math.max(maxCoins, totoalCoins2 - extraCoins2);
            }
        }
        return maxCoins;

    }

    private long[] prefix(int[][] coins, int n){
        long[] pre = new long[n+1];
        for(int i=0;i<n;i++){
            pre[i+1] = pre[i] + coins[i][2]*1l*(coins[i][1]-coins[i][0]+1);
        }
        return pre;
    }

    public int lowerBound(int[][] arr, int n, int x) {
        int l = 0, h = n - 1;
        while (l <= h) {
            int m = l + (h - l) / 2;
            if (arr[m][1] >= x) {
                h = m - 1;
            } else
                l = m + 1;
        }
        return l;
    }

    public int upperBound(int[][] arr, int n, int x) {
        int l = 0, h = n - 1;
        while (l <= h) {
            int m = l + (h - l) / 2;
            if (arr[m][0] <= x) {
                l = m + 1;
            } else
                h = m - 1;
        }
        return h;
    }
}
