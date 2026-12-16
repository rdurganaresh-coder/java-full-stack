package leetcode.arrays.lc_1288_remove_covered_intervals.java;

// Problem: Remove Covered Intervals
// Approach 1/3: Why Sorting Works? | 100% Runtime | Easy Explanation + C++, Java & Python
// Source: https://leetcode.com/problems/remove-covered-intervals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1288 - Remove Covered Intervals (Medium)
 *
 * Given an array intervals where intervals[i] = [l_i, r_i] represent the interval [l_i, r_i), remove all
 * intervals that are covered by another interval in the list.
 *
 * The interval [a, b) is covered by the interval [c, d) if and only if c <= a and b <= d.
 *
 * Return the number of remaining intervals.
 *
 * Example 1:
 *
 * Input: intervals = [[1,4],[3,6],[2,8]]
 * Output: 2
 * Explanation: Interval [3,6] is covered by [2,8], therefore it is removed.
 *
 * Example 2:
 *
 * Input: intervals = [[1,4],[2,3]]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= intervals.length <= 1000
 *
 * - intervals[i].length == 2
 *
 * - 0 <= l_i < r_i <= 10^5
 *
 * - All the given intervals are unique.
 */
public class Solution1288_RemoveCoveredIntervals_Approach1 {
    public int removeCoveredIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0])
                return a[0] - b[0];
            return b[1] - a[1];
        });

        int ans = intervals.length;

        int low = intervals[0][0];
        int high = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] == low || intervals[i][1] <= high) {
                ans--;
            } else {
                low = intervals[i][0];
                high = intervals[i][1];
            }
        }

        return ans;
    }
}
