package leetcode.dp.lc_0887_super_egg_drop.java;

// Problem: Super Egg Drop
// Approach 2/2: 🥚Super Egg Drop: Easy from TLE to Optimized
// Source: https://leetcode.com/problems/super-egg-drop/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #887 - Super Egg Drop (Hard)
 *
 * You are given k identical eggs and you have access to a building with n floors labeled from 1 to n.
 *
 * You know that there exists a floor f where 0 <= f <= n such that any egg dropped at a floor higher than f
 * will break, and any egg dropped at or below floor f will not break.
 *
 * Each move, you may take an unbroken egg and drop it from any floor x (where 1 <= x <= n). If the egg
 * breaks, you can no longer use it. However, if the egg does not break, you may reuse it in future moves.
 *
 * Return the minimum number of moves that you need to determine with certainty what the value of f is.
 *
 * Example 1:
 *
 * Input: k = 1, n = 2
 * Output: 2
 * Explanation:
 * Drop the egg from floor 1. If it breaks, we know that f = 0.
 * Otherwise, drop the egg from floor 2. If it breaks, we know that f = 1.
 * If it does not break, then we know f = 2.
 * Hence, we need at minimum 2 moves to determine with certainty what the value of f is.
 *
 * Example 2:
 *
 * Input: k = 2, n = 6
 * Output: 3
 *
 * Example 3:
 *
 * Input: k = 3, n = 14
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= k <= 100
 *
 * - 1 <= n <= 10^4
 */
public class Solution0887_SuperEggDrop_Approach2 {
    int[][] dp;
    public int superEggDrop(int k, int n) {
        dp = new int[k+1][n+1];
        for(int[] dpin : dp) Arrays.fill(dpin,-1);

        return eggDrop(k,n);
    }

    public int eggDrop(int k, int n){
        // For 1floor 1 move is needed, for no/zero floor 0-moves
        if(n==0 || n==1) return n;

        // if there is only egg we can't take risk to break it so have to do linear search
        if(k==1) return n;

        if(dp[k][n]!=-1) return dp[k][n];

        int ans = n,i=1,nn = n;
        // ans is minimum moves needed for n floors with k eggs
        // using binary search in range (1,n) but can't use n as modifying can change value

        while(i<=nn){
            int mid = i + (nn-i)/2;

            int broke = eggDrop(k-1,mid-1);
            // here we have original n not temp nn 
            int noBroke = eggDrop(k,n-mid);

            if(broke>noBroke) nn = mid-1;
            else i = mid+1;

            ans = Math.min(ans,Math.max(broke,noBroke) + 1);
        }
        return dp[k][n] = ans;
    }
}
// 0 1 2 3 4 5 6 
// 3 - break                 | no-break
// 1 - break | nobreak       | 5- break    | nobreak
// 0 answer  | 2-tick        | 4 answer    | 6-answer
