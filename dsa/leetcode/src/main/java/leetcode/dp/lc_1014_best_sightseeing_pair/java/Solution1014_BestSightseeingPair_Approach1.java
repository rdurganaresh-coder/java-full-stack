package leetcode.dp.lc_1014_best_sightseeing_pair.java;

// Problem: Best Sightseeing Pair
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/best-sightseeing-pair/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1014 - Best Sightseeing Pair (Medium)
 *
 * You are given an integer array values where values[i] represents the value of the i^th sightseeing spot.
 * Two sightseeing spots i and j have a distance j - i between them.
 *
 * The score of a pair (i < j) of sightseeing spots is values[i] + values[j] + i - j: the sum of the values
 * of the sightseeing spots, minus the distance between them.
 *
 * Return the maximum score of a pair of sightseeing spots.
 *
 * Example 1:
 *
 * Input: values = [8,1,5,2,6]
 * Output: 11
 * Explanation: i = 0, j = 2, values[i] + values[j] + i - j = 8 + 5 + 0 - 2 = 11
 *
 * Example 2:
 *
 * Input: values = [1,2]
 * Output: 2
 *
 * Constraints:
 *
 * - 2 <= values.length <= 5 * 10^4
 *
 * - 1 <= values[i] <= 1000
 */
public class Solution1014_BestSightseeingPair_Approach1 {

    public int maxScoreSightseeingPair(int[] values) {
        int n = values.length;
        // Initialize an array to store the maximum left scores up to each index.
        int[] maxLeftScore = new int[n];
        // The left score at the first index is just the value of the first element.
        maxLeftScore[0] = values[0];

        int maxScore = 0;

        for (int i = 1; i < n; i++) {
            int currentRightScore = values[i] - i;
            // Update the maximum score by combining the best left score so far with the current right score.
            maxScore = Math.max(
                maxScore,
                maxLeftScore[i - 1] + currentRightScore
            );

            int currentLeftScore = values[i] + i;
            // Update the maximum left score up to the current index.
            maxLeftScore[i] = Math.max(maxLeftScore[i - 1], currentLeftScore);
        }

        return maxScore;
    }
}
