package leetcode.dp.lc_3332_maximum_points_tourist_can_earn.java;

// Problem: Maximum Points Tourist Can Earn
// Approach 1/3: Python3 || 8 lines, dp  || T/S: 99% / 84%
// Source: https://leetcode.com/problems/maximum-points-tourist-can-earn/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3332 - Maximum Points Tourist Can Earn (Medium)
 *
 * You are given two integers, n and k, along with two 2D integer arrays, stayScore and travelScore.
 *
 * A tourist is visiting a country with n cities, where each city is directly connected to every other city.
 * The tourist's journey consists of exactly k 0-indexed days, and they can choose any city as their
 * starting point.
 *
 * Each day, the tourist has two choices:
 *
 * - Stay in the current city: If the tourist stays in their current city curr during day i, they will earn
 * stayScore[i][curr] points.
 *
 * - Move to another city: If the tourist moves from their current city curr to city dest, they will earn
 * travelScore[curr][dest] points.
 *
 * Return the maximum possible points the tourist can earn.
 *
 * Example 1:
 *
 * Input: n = 2, k = 1, stayScore = [[2,3]], travelScore = [[0,2],[1,0]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The tourist earns the maximum number of points by starting in city 1 and staying in that city.
 *
 * Example 2:
 *
 * Input: n = 3, k = 2, stayScore = [[3,4,2],[2,1,2]], travelScore = [[0,2,1],[2,0,4],[3,2,0]]
 *
 * Output: 8
 *
 * Explanation:
 *
 * The tourist earns the maximum number of points by starting in city 1, staying in that city on day 0, and
 * traveling to city 2 on day 1.
 *
 * Constraints:
 *
 * - 1 <= n <= 200
 *
 * - 1 <= k <= 200
 *
 * - n == travelScore.length == travelScore[i].length == stayScore[i].length
 *
 * - k == stayScore.length
 *
 * - 1 <= stayScore[i][j] <= 100
 *
 * - 0 <= travelScore[i][j] <= 100
 *
 * - travelScore[i][i] == 0
 */
public class Solution3332_MaximumPointsTouristCanEarn_Approach1 {
    public int maxScore(int n, int k, int[][] stayScore, int[][] travelScore) {
        int[] curr = new int[n];
        int[] prev = new int[n];

        for (int day = k - 1; day >= 0; day--) {
            for (int city = 0; city < n; city++) {
                int move = 0;
                for (int i = 0; i < n; i++) {
                    move = Math.max(move, prev[i] + travelScore[city][i]);}

                int stay = Math.max(curr[city], prev[city] + stayScore[day][city]);
                curr[city] = Math.max(move, stay);}

            int[] temp = prev;
            prev = curr;
            curr = temp;}

        int maxScore = 0;
        for (int score : prev) {
            maxScore = Math.max(maxScore, score);}

        return maxScore;}
}
