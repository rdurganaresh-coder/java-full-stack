package leetcode.arrays.lc_0056_merge_intervals.java;

// Problem: Merge Intervals
// Approach 2/3: [Beats 97.95% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/merge-intervals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #56 - Merge Intervals (Medium)
 *
 * Given an array of intervals where intervals[i] = [start_i, end_i], merge all overlapping intervals, and
 * return an array of the non-overlapping intervals that cover all the intervals in the input.
 *
 * Example 1:
 *
 * Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
 * Output: [[1,6],[8,10],[15,18]]
 * Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
 *
 * Example 2:
 *
 * Input: intervals = [[1,4],[4,5]]
 * Output: [[1,5]]
 * Explanation: Intervals [1,4] and [4,5] are considered overlapping.
 *
 * Example 3:
 *
 * Input: intervals = [[4,7],[1,4]]
 * Output: [[1,7]]
 * Explanation: Intervals [1,4] and [4,7] are considered overlapping.
 *
 * Constraints:
 *
 * - 1 <= intervals.length <= 10^4
 *
 * - intervals[i].length == 2
 *
 * - 0 <= start_i <= end_i <= 10^4
 */
public class Solution0056_MergeIntervals_Approach2 {
    public int[][] merge(int[][] intervals) {
        // Sort intervals based on start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] prev = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            // Overlap condition: current start <= previous end
            if (intervals[i][0] <= prev[1]) {
                // Merge intervals
                prev[1] = Math.max(prev[1], intervals[i][1]);
            } else {
                // No overlap, add previous interval to result
                merged.add(prev);
                prev = intervals[i];
            }
        }

        merged.add(prev); // Add the last interval
        return merged.toArray(new int[merged.size()][]);
    }
}
