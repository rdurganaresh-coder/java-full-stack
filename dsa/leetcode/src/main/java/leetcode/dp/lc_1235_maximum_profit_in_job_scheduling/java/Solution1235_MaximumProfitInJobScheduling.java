package leetcode.dp.lc_1235_maximum_profit_in_job_scheduling.java;

// Problem: Maximum Profit in Job Scheduling
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximum-profit-in-job-scheduling/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1235 - Maximum Profit in Job Scheduling (Hard)
 *
 * We have n jobs, where every job is scheduled to be done from startTime[i] to endTime[i], obtaining a
 * profit of profit[i].
 *
 * You're given the startTime, endTime and profit arrays, return the maximum profit you can take such that
 * there are no two jobs in the subset with overlapping time range.
 *
 * If you choose a job that ends at time X you will be able to start another job that starts at time X.
 *
 * Example 1:
 *
 * Input: startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
 * Output: 120
 * Explanation: The subset chosen is the first and fourth job.
 * Time range [1-3]+[3-6] , we get profit of 120 = 50 + 70.
 *
 * Example 2:
 *
 * Input: startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
 * Output: 150
 * Explanation: The subset chosen is the first, fourth and fifth job.
 * Profit obtained 150 = 20 + 70 + 60.
 *
 * Example 3:
 *
 * Input: startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
 * Output: 6
 *
 * Constraints:
 *
 * - 1 <= startTime.length == endTime.length == profit.length <= 5 * 10^4
 *
 * - 1 <= startTime[i] < endTime[i] <= 10^9
 *
 * - 1 <= profit[i] <= 10^4
 */
public class Solution1235_MaximumProfitInJobScheduling {
    int[][] intervals;
    Integer[] cache;

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        intervals = new int[n][3];
        cache = new Integer[n];

        for (int i = 0; i < n; i++) {
            intervals[i] = new int[]{startTime[i], endTime[i], profit[i]};
        }

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        return dfs(0);
    }

    private int dfs(int i) {
        if (i == intervals.length) {
            return 0;
        }

        if (cache[i] != null) {
            return cache[i];
        }

        // don't include
        int res = dfs(i + 1);

        // include
        int j = binarySearch(intervals, i, intervals[i][1]);
        cache[i] = res = Math.max(res, intervals[i][2] + dfs(j));

        return res;
    }

    private int binarySearch(int[][] intervals, int start, int target) {
        int left = start + 1;
        int right = intervals.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (intervals[mid][0] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }
}
