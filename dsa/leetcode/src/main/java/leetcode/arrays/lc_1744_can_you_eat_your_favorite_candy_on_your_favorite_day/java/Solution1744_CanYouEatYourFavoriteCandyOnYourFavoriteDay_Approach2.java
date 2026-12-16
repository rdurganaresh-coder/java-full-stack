package leetcode.arrays.lc_1744_can_you_eat_your_favorite_candy_on_your_favorite_day.java;

// Problem: Can You Eat Your Favorite Candy on Your Favorite Day?
// Approach 2/2: Prefix Sum technique || java solution || 2ms
// Source: https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1744 - Can You Eat Your Favorite Candy on Your Favorite Day? (Medium)
 *
 * You are given a (0-indexed) array of positive integers candiesCount where candiesCount[i] represents the
 * number of candies of the i^th type you have. You are also given a 2D array queries where queries[i] =
 * [favoriteType_i, favoriteDay_i, dailyCap_i].
 *
 * You play a game with the following rules:
 *
 * - You start eating candies on day 0.
 *
 * - You cannot eat any candy of type i unless you have eaten all candies of type i - 1.
 *
 * - You must eat at least one candy per day until you have eaten all the candies.
 *
 * Construct a boolean array answer such that answer.length == queries.length and answer[i] is true if you
 * can eat a candy of type favoriteType_i on day favoriteDay_i without eating more than dailyCap_i candies
 * on any day, and false otherwise. Note that you can eat different types of candy on the same day, provided
 * that you follow rule 2.
 *
 * Return the constructed array answer.
 *
 * Example 1:
 *
 * Input: candiesCount = [7,4,5,3,8], queries = [[0,2,2],[4,2,4],[2,13,1000000000]]
 * Output: [true,false,true]
 * Explanation:
 * 1- If you eat 2 candies (type 0) on day 0 and 2 candies (type 0) on day 1, you will eat a candy of type 0
 * on day 2.
 * 2- You can eat at most 4 candies each day.
 *    If you eat 4 candies every day, you will eat 4 candies (type 0) on day 0 and 4 candies (type 0 and
 * type 1) on day 1.
 *    On day 2, you can only eat 4 candies (type 1 and type 2), so you cannot eat a candy of type 4 on day 2.
 * 3- If you eat 1 candy each day, you will eat a candy of type 2 on day 13.
 *
 * Example 2:
 *
 * Input: candiesCount = [5,2,6,4,1], queries = [[3,1,2],[4,10,3],[3,10,100],[4,100,30],[1,3,1]]
 * Output: [false,true,true,false,false]
 *
 * Constraints:
 *
 * - 1 <= candiesCount.length <= 10^5
 *
 * - 1 <= candiesCount[i] <= 10^5
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i].length == 3
 *
 * - 0 <= favoriteType_i < candiesCount.length
 *
 * - 0 <= favoriteDay_i <= 10^9
 *
 * - 1 <= dailyCap_i <= 10^9
 */
public class Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2 {
    public boolean[] canEat(int[] candiesCount, int[][] queries) 
    {
        boolean res[]=new boolean[queries.length];
        
        long[] prefixSum = new long[candiesCount.length];
        prefixSum[0] = candiesCount[0];
        for (int i = 1; i < candiesCount.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + candiesCount[i];
        }
        int ind=0;

        for(int q[]:queries)
        {
             int type = q[0];
            int day = q[1];
            int dailyCap = q[2];

            long min = (long) day + 1;
            long max = (long) (day + 1) * dailyCap;

            long prev = type == 0 ? 0 : prefixSum[type - 1];
            long curr = prefixSum[type];

            if (max <= prev || min > curr) {
                res[ind++] = false;
            } else {
                res[ind++] = true;
            }
        }
        
        return res;
    }
}
