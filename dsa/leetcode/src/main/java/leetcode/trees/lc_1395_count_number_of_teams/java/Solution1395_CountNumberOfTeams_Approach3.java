package leetcode.trees.lc_1395_count_number_of_teams.java;

// Problem: Count Number of Teams
// Approach 3/3: Official Editorial #3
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
public class Solution1395_CountNumberOfTeams_Approach3 {

    public int numTeams(int[] rating) {
        int n = rating.length;
        int teams = 0;

        // Iterate through each soldier as the middle soldier
        for (int mid = 0; mid < n; mid++) {
            int leftSmaller = 0;
            int rightLarger = 0;

            // Count soldiers with smaller rating on the left side of the current soldier
            for (int left = mid - 1; left >= 0; left--) {
                if (rating[left] < rating[mid]) {
                    leftSmaller++;
                }
            }

            // Count soldiers with larger ratings on the right side of the current soldier
            for (int right = mid + 1; right < n; right++) {
                if (rating[right] > rating[mid]) {
                    rightLarger++;
                }
            }

            // Calculate and add the number of ascending rating teams (small-mid-large)
            teams += leftSmaller * rightLarger;

            // Calculate soldiers with larger ratings on the left and smaller ratings on the right
            int leftLarger = mid - leftSmaller;
            int rightSmaller = n - mid - 1 - rightLarger;

            // Calculate and add the number of descending rating teams (large-mid-small)
            teams += leftLarger * rightSmaller;
        }

        // Return the total number of valid teams
        return teams;
    }
}
