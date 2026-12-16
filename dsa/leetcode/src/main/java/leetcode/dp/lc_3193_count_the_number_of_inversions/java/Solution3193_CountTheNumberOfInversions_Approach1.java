package leetcode.dp.lc_3193_count_the_number_of_inversions.java;

// Problem: Count the Number of Inversions
// Approach 1/2: DP on Inversion Count | Memoization | Prefix Constraints
// Source: https://leetcode.com/problems/count-the-number-of-inversions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3193 - Count the Number of Inversions (Hard)
 *
 * You are given an integer n and a 2D array requirements, where requirements[i] = [end_i, cnt_i] represents
 * the end index and the inversion count of each requirement.
 *
 * A pair of indices (i, j) from an integer array nums is called an inversion if:
 *
 * - i < j and nums[i] > nums[j]
 *
 * Return the number of permutations perm of [0, 1, 2, ..., n - 1] such that for all requirements[i],
 * perm[0..end_i] has exactly cnt_i inversions.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 3, requirements = [[2,2],[0,0]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The two permutations are:
 *
 * - [2, 0, 1]
 *
 * - Prefix [2, 0, 1] has inversions (0, 1) and (0, 2).
 *
 * - Prefix [2] has 0 inversions.
 *
 * - [1, 2, 0]
 *
 * - Prefix [1, 2, 0] has inversions (0, 2) and (1, 2).
 *
 * - Prefix [1] has 0 inversions.
 *
 * Example 2:
 *
 * Input: n = 3, requirements = [[2,2],[1,1],[0,0]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only satisfying permutation is [2, 0, 1]:
 *
 * - Prefix [2, 0, 1] has inversions (0, 1) and (0, 2).
 *
 * - Prefix [2, 0] has an inversion (0, 1).
 *
 * - Prefix [2] has 0 inversions.
 *
 * Example 3:
 *
 * Input: n = 2, requirements = [[0,0],[1,0]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only satisfying permutation is [0, 1]:
 *
 * - Prefix [0] has 0 inversions.
 *
 * - Prefix [0, 1] has no inversions.
 *
 * Constraints:
 *
 * - 2 <= n <= 300
 *
 * - 1 <= requirements.length <= n
 *
 * - requirements[i] = [end_i, cnt_i]
 *
 * - 0 <= end_i <= n - 1
 *
 * - 0 <= cnt_i <= 400
 *
 * - The input is generated such that there is at least one i such that end_i == n - 1.
 *
 * - The input is generated such that all end_i are unique.
 */
public class Solution3193_CountTheNumberOfInversions_Approach1 {
    int[][] requirements;
    int n;
    Map<Integer, Integer> hm;
    int mod = (int)1e9 + 7;
    int dp[][];
    public int helper(int an, int k){
        //base
        if(an == 1 && k == 0) return 1;
        if(an == 1) {
            if(k > 0) return 0;
        }

        if(dp[an][k] != -1) return dp[an][k];


        if(hm.containsKey(an-1)){
            if(hm.get(an-1) != k) {
                return 0;
            }
        }

        int cnt = 0;
        for(int i = 0; i <= Math.min(k, an-1);i++){
            cnt = (cnt + helper(an-1, k-i)) % mod;
        }

        return dp[an][k] = cnt;
    }
    public int numberOfPermutations(int n, int[][] requirements) {
        this.n = n;
        this.requirements = requirements;
        hm = new HashMap<>();

        for(int req[] : requirements){
            int end = req[0];
            int cnt = req[1];

            hm.put(end , cnt);
        }
        dp = new int[n+1][hm.get(n-1)+1];
        for(int i = 0; i < n+1 ; i++){
            Arrays.fill(dp[i] , -1);
        }


        return helper(n, hm.get(n-1));
    }
}
