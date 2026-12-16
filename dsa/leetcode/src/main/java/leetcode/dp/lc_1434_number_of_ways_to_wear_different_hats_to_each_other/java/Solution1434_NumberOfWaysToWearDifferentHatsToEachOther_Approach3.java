package leetcode.dp.lc_1434_number_of_ways_to_wear_different_hats_to_each_other.java;

// Problem: Number of Ways to Wear Different Hats to Each Other
// Approach 3/3: JAVA | Easy simple approach | DP+BitMask
// Source: https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1434 - Number of Ways to Wear Different Hats to Each Other (Hard)
 *
 * There are n people and 40 types of hats labeled from 1 to 40.
 *
 * Given a 2D integer array hats, where hats[i] is a list of all hats preferred by the i^th person.
 *
 * Return the number of ways that n people can wear different hats from each other.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: hats = [[3,4],[4,5],[5]]
 * Output: 1
 * Explanation: There is only one way to choose hats given the conditions.
 * First person chooses hat 3, Second person chooses hat 4 and last one hat 5.
 *
 * Example 2:
 *
 * Input: hats = [[3,5,1],[3,5]]
 * Output: 4
 * Explanation: There are 4 ways to choose hats:
 * (3,5), (5,3), (1,3) and (1,5)
 *
 * Example 3:
 *
 * Input: hats = [[1,2,3,4],[1,2,3,4],[1,2,3,4],[1,2,3,4]]
 * Output: 24
 * Explanation: Each person can choose hats labeled from 1 to 4.
 * Number of Permutations of (1,2,3,4) = 24.
 *
 * Constraints:
 *
 * - n == hats.length
 *
 * - 1 <= n <= 10
 *
 * - 1 <= hats[i].length <= 40
 *
 * - 1 <= hats[i][j] <= 40
 *
 * - hats[i] contains a list of unique integers.
 */
public class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3 {
    int mod = 1000000007;
    int dp[][];
    int totalPeople;
    public int numberWays(List<List<Integer>> hats) {
        dp = new int[41][(1<<(hats.size()+1))-1];
        List<Integer>[] people = new List[41];

        totalPeople = hats.size();
        for(int i=0 ; i<=40 ; i++){
            people[i] = new ArrayList<>();
        }
        for(int i=0 ; i<hats.size(); i++){
            for(int j=0 ; j<hats.get(i).size() ; j++){
                people[hats.get(i).get(j)].add(i);
            }
        }
        for(int i=0 ; i<dp.length ; i++){
            for(int j=0 ; j<dp[0].length ; j++){
                dp[i][j] = -1;
            }
        }
        return helper(people,0, 0, 0);
    }
    int helper(List<Integer>[] people, int bitmask, int n, int placed){
        if(placed==totalPeople) return 1;
        if(n== 41){
            return 0;
        }
        if(dp[n][bitmask]!=-1) return dp[n][bitmask];

        int count = helper(people,bitmask, n+1,placed)%mod;
        for(int i=0; i<people[n].size() ; i++){
            int x = people[n].get(i);
            if((bitmask&(1<<x))!=0) continue;

            count = (count+helper(people,(bitmask|(1<<x)), n+1,placed+1)%mod)%mod;
        }
        return dp[n][bitmask] = count;
    }
}
