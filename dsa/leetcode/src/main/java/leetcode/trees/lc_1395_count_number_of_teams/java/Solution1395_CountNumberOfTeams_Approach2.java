package leetcode.trees.lc_1395_count_number_of_teams.java;

// Problem: Count Number of Teams
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/count-number-of-teams/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1395 - Count Number of Teams (Medium)
 *
 * There are n soldiers standing in a line. Each soldier is assigned a unique rating value.
 *
 * You have to form a team of 3 soldiers amongst them under the following rules:
 *
 * - Choose 3 soldiers with index (i, j, k) with rating (rating[i], rating[j], rating[k]).
 *
 * - A team is valid if: (rating[i] < rating[j] < rating[k]) or (rating[i] > rating[j] > rating[k]) where (0
 * <= i < j < k < n).
 *
 * Return the number of teams you can form given the conditions. (soldiers can be part of multiple teams).
 *
 * Example 1:
 *
 * Input: rating = [2,5,3,4,1]
 * Output: 3
 * Explanation: We can form three teams given the conditions. (2,3,4), (5,4,1), (5,3,1).
 *
 * Example 2:
 *
 * Input: rating = [2,1,3]
 * Output: 0
 * Explanation: We can't form any team given the conditions.
 *
 * Example 3:
 *
 * Input: rating = [1,2,3,4]
 * Output: 4
 *
 * Constraints:
 *
 * - n == rating.length
 *
 * - 3 <= n <= 1000
 *
 * - 1 <= rating[i] <= 10^5
 *
 * - All the integers in rating are unique.
 */
public class Solution1395_CountNumberOfTeams_Approach2 {

    public int numTeams(int[] rating) {
        int n = rating.length;
        int teams = 0;

        // Tables for increasing and decreasing sequences
        int[][] increasingTeams = new int[n][4];
        int[][] decreasingTeams = new int[n][4];

        // Fill the base cases. (Each soldier is a sequence of length 1)
        for (int i = 0; i < n; i++) {
            increasingTeams[i][1] = 1;
            decreasingTeams[i][1] = 1;
        }

        // Fill the tables
        for (int count = 2; count <= 3; count++) {
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (rating[j] > rating[i]) {
                        increasingTeams[j][count] +=
                        increasingTeams[i][count - 1];
                    }
                    if (rating[j] < rating[i]) {
                        decreasingTeams[j][count] +=
                        decreasingTeams[i][count - 1];
                    }
                }
            }
        }

        // Sum up the results (All sequences of length 3)
        for (int i = 0; i < n; i++) {
            teams += increasingTeams[i][3] + decreasingTeams[i][3];
        }

        return teams;
    }
}
