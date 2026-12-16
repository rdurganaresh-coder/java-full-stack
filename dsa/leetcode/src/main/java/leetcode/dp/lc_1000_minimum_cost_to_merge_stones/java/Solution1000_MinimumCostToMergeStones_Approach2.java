package leetcode.dp.lc_1000_minimum_cost_to_merge_stones.java;

// Problem: Minimum Cost to Merge Stones
// Approach 2/3: 🚀 K-way Partitioning: Vectorized Interval Optimization 💰 || Java || Easy Explanation || Beats 100%
// Source: https://leetcode.com/problems/minimum-cost-to-merge-stones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1000 - Minimum Cost to Merge Stones (Hard)
 *
 * There are n piles of stones arranged in a row. The i^th pile has stones[i] stones.
 *
 * A move consists of merging exactly k consecutive piles into one pile, and the cost of this move is equal
 * to the total number of stones in these k piles.
 *
 * Return the minimum cost to merge all piles of stones into one pile. If it is impossible, return -1.
 *
 * Example 1:
 *
 * Input: stones = [3,2,4,1], k = 2
 * Output: 20
 * Explanation: We start with [3, 2, 4, 1].
 * We merge [3, 2] for a cost of 5, and we are left with [5, 4, 1].
 * We merge [4, 1] for a cost of 5, and we are left with [5, 5].
 * We merge [5, 5] for a cost of 10, and we are left with [10].
 * The total cost was 20, and this is the minimum possible.
 *
 * Example 2:
 *
 * Input: stones = [3,2,4,1], k = 3
 * Output: -1
 * Explanation: After any merge operation, there are 2 piles left, and we can't merge anymore.  So the task
 * is impossible.
 *
 * Example 3:
 *
 * Input: stones = [3,5,1,2,6], k = 3
 * Output: 25
 * Explanation: We start with [3, 5, 1, 2, 6].
 * We merge [5, 1, 2] for a cost of 8, and we are left with [3, 8, 6].
 * We merge [3, 8, 6] for a cost of 17, and we are left with [17].
 * The total cost was 25, and this is the minimum possible.
 *
 * Constraints:
 *
 * - n == stones.length
 *
 * - 1 <= n <= 30
 *
 * - 1 <= stones[i] <= 100
 *
 * - 2 <= k <= 30
 */
public class Solution1000_MinimumCostToMergeStones_Approach2 {
    int n;
    int[][] dp;
    public int mergeStones(int[] stones, int k) {
        n = stones.length;
        if((n-1) % (k-1) != 0){
            return -1;
        }

        int[] pre = new int[n];
        pre[0] = stones[0];
        for(int i = 1; i<n; i++){
            pre[i] = pre[i-1]+stones[i];
        }

        dp = new int[n][n];
        for(int[] a : dp){
            Arrays.fill(a,-1);
        }
        return helper(stones,k,0,n-1, pre);
    }
    public int helper(int[] stones, int k, int i, int j, int[] pre){
        if(i == j){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        } 

        int ans = Integer.MAX_VALUE;
        for(int a = i; a<j; a+=(k-1)){
            int left = helper(stones,k,i,a,pre);
            int right = helper(stones,k,a+1,j,pre);
            ans = Math.min(ans,left+right);
        }

        if((j-i) % (k-1) == 0){
            ans += pre[j]-(i == 0 ? 0 : pre[i-1]);
        }
        return dp[i][j] = ans;
    }
}
