package leetcode.arrays.lc_0056_merge_intervals.java;

// Problem: Merge Intervals
// Approach 3/3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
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
public class Solution0056_MergeIntervals_Approach3 {
public int[][] merge(int[][] intervals) {
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
int k = 0;
for (int i = 1; i < intervals.length; i++) {
if (intervals[k][1] >= intervals[i][0]) {
intervals[k][1] = Math.max(intervals[k][1], intervals[i][1]);
} else {
k++;
intervals[k] = intervals[i];
}
}
return Arrays.copyOfRange(intervals, 0, k + 1);
}
}
