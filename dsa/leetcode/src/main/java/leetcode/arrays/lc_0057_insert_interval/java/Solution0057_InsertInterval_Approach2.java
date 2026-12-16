package leetcode.arrays.lc_0057_insert_interval.java;

// Problem: Insert Interval
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/insert-interval/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #57 - Insert Interval (Medium)
 *
 * You are given an array of non-overlapping intervals intervals where intervals[i] = [start_i, end_i]
 * represent the start and the end of the i^th interval and intervals is sorted in ascending order by
 * start_i. You are also given an interval newInterval = [start, end] that represents the start and end of
 * another interval.
 *
 * Two intervals are considered overlapping if they share at least one point.
 *
 * Insert newInterval into intervals such that intervals is still sorted in ascending order by start_i and
 * intervals still does not have any overlapping intervals (merge overlapping intervals if necessary).
 *
 * Return intervals after the insertion.
 *
 * Note that you don't need to modify intervals in-place. You can make a new array and return it.
 *
 * Example 1:
 *
 * Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
 * Output: [[1,5],[6,9]]
 *
 * Example 2:
 *
 * Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
 * Output: [[1,2],[3,10],[12,16]]
 * Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].
 *
 * Constraints:
 *
 * - 0 <= intervals.length <= 10^4
 *
 * - intervals[i].length == 2
 *
 * - 0 <= start_i <= end_i <= 10^5
 *
 * - intervals is sorted by start_i in ascending order.
 *
 * - newInterval.length == 2
 *
 * - 0 <= start <= end <= 10^5
 */
public class Solution0057_InsertInterval_Approach2 {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        // If the intervals vector is empty, return a vector containing the newInterval
        if (intervals.length == 0) {
            return new int[][] { newInterval };
        }

        int n = intervals.length;
        int target = newInterval[0];
        int left = 0, right = n - 1;

        // Binary search to find the position to insert newInterval
        while (left <= right) {
            int mid = (left + right) / 2;
            if (intervals[mid][0] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // Insert newInterval at the found position
        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < left; i++) {
            result.add(intervals[i]);
        }
        result.add(newInterval);
        for (int i = left; i < n; i++) {
            result.add(intervals[i]);
        }

        // Merge overlapping intervals
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : result) {
            // If res is empty or there is no overlap, add the interval to the result
            if (
                merged.isEmpty() ||
                merged.get(merged.size() - 1)[1] < interval[0]
            ) {
                merged.add(interval);
                // If there is an overlap, merge the intervals by updating the end of the last interval in res
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(
                    merged.get(merged.size() - 1)[1],
                    interval[1]
                );
            }
        }

        return merged.toArray(new int[0][]);
    }
}
