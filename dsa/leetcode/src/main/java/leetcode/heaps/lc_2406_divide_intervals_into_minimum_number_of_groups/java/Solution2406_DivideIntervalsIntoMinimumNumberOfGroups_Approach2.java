package leetcode.heaps.lc_2406_divide_intervals_into_minimum_number_of_groups.java;

// Problem: Divide Intervals Into Minimum Number of Groups
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/divide-intervals-into-minimum-number-of-groups/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2406 - Divide Intervals Into Minimum Number of Groups (Medium)
 *
 * You are given a 2D integer array intervals where intervals[i] = [left_i, right_i] represents the
 * inclusive interval [left_i, right_i].
 *
 * You have to divide the intervals into one or more groups such that each interval is in exactly one group,
 * and no two intervals that are in the same group intersect each other.
 *
 * Return the minimum number of groups you need to make.
 *
 * Two intervals intersect if there is at least one common number between them. For example, the intervals
 * [1, 5] and [5, 8] intersect.
 *
 * Example 1:
 *
 * Input: intervals = [[5,10],[6,8],[1,5],[2,3],[1,10]]
 * Output: 3
 * Explanation: We can divide the intervals into the following groups:
 * - Group 1: [1, 5], [6, 8].
 * - Group 2: [2, 3], [5, 10].
 * - Group 3: [1, 10].
 * It can be proven that it is not possible to divide the intervals into fewer than 3 groups.
 *
 * Example 2:
 *
 * Input: intervals = [[1,3],[5,6],[8,10],[11,13]]
 * Output: 1
 * Explanation: None of the intervals overlap, so we can put all of them in one group.
 *
 * Constraints:
 *
 * - 1 <= intervals.length <= 10^5
 *
 * - intervals[i].length == 2
 *
 * - 1 <= left_i <= right_i <= 10^6
 */
public class Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2 {

    public int minGroups(int[][] intervals) {
        // Use a TreeMap to store the points and their counts
        TreeMap<Integer, Integer> pointToCount = new TreeMap<>();

        // Mark the starting and ending points in the TreeMap
        for (int[] interval : intervals) {
            pointToCount.put(
                interval[0],
                pointToCount.getOrDefault(interval[0], 0) + 1
            );
            pointToCount.put(
                interval[1] + 1,
                pointToCount.getOrDefault(interval[1] + 1, 0) - 1
            );
        }

        int concurrentIntervals = 0;
        int maxConcurrentIntervals = 0;

        // Iterate over the entries of the TreeMap in ascending order of keys
        for (Map.Entry<Integer, Integer> entry : pointToCount.entrySet()) {
            concurrentIntervals += entry.getValue(); // Update currently active intervals
            maxConcurrentIntervals = Math.max(
                maxConcurrentIntervals,
                concurrentIntervals
            ); // Update max intervals
        }

        return maxConcurrentIntervals;
    }
}
