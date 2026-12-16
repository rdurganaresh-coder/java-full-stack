package leetcode.trees.lc_3480_maximize_subarrays_after_removing_one_conflicting_pair.java;

// Problem: Maximize Subarrays After Removing One Conflicting Pair
// Approach 3/3: Visual Solution || NOT COMPLICATED || GREEDY || Beginner-Friendly
// Source: https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3480 - Maximize Subarrays After Removing One Conflicting Pair (Hard)
 *
 * You are given an integer n which represents an array nums containing the numbers from 1 to n in order.
 * Additionally, you are given a 2D array conflictingPairs, where conflictingPairs[i] = [a, b] indicates
 * that a and b form a conflicting pair.
 *
 * Remove exactly one element from conflictingPairs. Afterward, count the number of non-empty subarrays of
 * nums which do not contain both a and b for any remaining conflicting pair [a, b].
 *
 * Return the maximum number of subarrays possible after removing exactly one conflicting pair.
 *
 * Example 1:
 *
 * Input: n = 4, conflictingPairs = [[2,3],[1,4]]
 *
 * Output: 9
 *
 * Explanation:
 *
 * - Remove [2, 3] from conflictingPairs. Now, conflictingPairs = [[1, 4]].
 *
 * - There are 9 subarrays in nums where [1, 4] do not appear together. They are [1], [2], [3], [4], [1, 2],
 * [2, 3], [3, 4], [1, 2, 3] and [2, 3, 4].
 *
 * - The maximum number of subarrays we can achieve after removing one element from conflictingPairs is 9.
 *
 * Example 2:
 *
 * Input: n = 5, conflictingPairs = [[1,2],[2,5],[3,5]]
 *
 * Output: 12
 *
 * Explanation:
 *
 * - Remove [1, 2] from conflictingPairs. Now, conflictingPairs = [[2, 5], [3, 5]].
 *
 * - There are 12 subarrays in nums where [2, 5] and [3, 5] do not appear together.
 *
 * - The maximum number of subarrays we can achieve after removing one element from conflictingPairs is 12.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= conflictingPairs.length <= 2 * n
 *
 * - conflictingPairs[i].length == 2
 *
 * - 1 <= conflictingPairs[i][j] <= n
 *
 * - conflictingPairs[i][0] != conflictingPairs[i][1]
 */
public class Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3 {
    public long maxSubarrays(int n, int[][] conflictingPairs) {
        for (int[] pair : conflictingPairs) {
            if (pair[1] < pair[0]) {
                int temp = pair[0];
                pair[0] = pair[1];
                pair[1] = temp;
            }
        }

        Arrays.sort(conflictingPairs, Comparator.comparingInt(a -> a[1]));

        int m = conflictingPairs.length;
        int max1 = 0;
        int max2 = 0;
        long gain = 0;
        long maxGain = 0;
        long totalOccupied = 0;

        for (int i = 0; i < m; i++) {
            int start = conflictingPairs[i][0];
            int base = n + 1 - conflictingPairs[i][1];
            if (i < m - 1) {
                base = conflictingPairs[i + 1][1] - conflictingPairs[i][1];
            }

            if (start > max1) {
                max2 = max1;
                max1 = start;
                gain = 0;
            } else if (start > max2) {
                max2 = start;
            }

            gain += (long)(max1 - max2) * base;
            totalOccupied += (long)max1 * base;

            if (gain > maxGain) {
                maxGain = gain;
            }
        }

        long total = (long) n * (n + 1) / 2;
        return total - totalOccupied + maxGain;
    }
}
