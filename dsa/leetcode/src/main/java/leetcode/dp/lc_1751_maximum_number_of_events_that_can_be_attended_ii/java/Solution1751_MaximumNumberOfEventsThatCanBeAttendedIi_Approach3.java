package leetcode.dp.lc_1751_maximum_number_of_events_that_can_be_attended_ii.java;

// Problem: Maximum Number of Events That Can Be Attended II
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1751 - Maximum Number of Events That Can Be Attended II (Hard)
 *
 * You are given an array of events where events[i] = [startDay_i, endDay_i, value_i]. The i^th event starts
 * at startDay_i_ and ends at endDay_i, and if you attend this event, you will receive a value of value_i.
 * You are also given an integer k which represents the maximum number of events you can attend.
 *
 * You can only attend one event at a time. If you choose to attend an event, you must attend the entire
 * event. Note that the end day is inclusive: that is, you cannot attend two events where one of them starts
 * and the other ends on the same day.
 *
 * Return the maximum sum of values that you can receive by attending events.
 *
 * Example 1:
 *
 * Input: events = [[1,2,4],[3,4,3],[2,3,1]], k = 2
 * Output: 7
 * Explanation: Choose the green events, 0 and 1 (0-indexed) for a total value of 4 + 3 = 7.
 *
 * Example 2:
 *
 * Input: events = [[1,2,4],[3,4,3],[2,3,10]], k = 2
 * Output: 10
 * Explanation: Choose event 2 for a total value of 10.
 * Notice that you cannot attend any other event as they overlap, and that you do not have to attend k events.
 *
 * Example 3:
 *
 * Input: events = [[1,1,1],[2,2,2],[3,3,3],[4,4,4]], k = 3
 * Output: 9
 * Explanation: Although the events do not overlap, you can only attend 3 events. Pick the highest valued three.
 *
 * Constraints:
 *
 * - 1 <= k <= events.length
 *
 * - 1 <= k * events.length <= 10^6
 *
 * - 1 <= startDay_i <= endDay_i <= 10^9
 *
 * - 1 <= value_i <= 10^6
 */
public class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach3 {
    public int maxValue(int[][] events, int k) {
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        int n = events.length;
        nextIndices = new int[n];
        for (int curIndex = 0; curIndex < n; ++curIndex) {
            nextIndices[curIndex] = bisectRight(events, events[curIndex][1]);
        }
        
        dp = new int[k + 1][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        
        return dfs(0, k, events);
    }    
    
    private int[][] dp;
    private int[] nextIndices;
    private int dfs(int curIndex, int count, int[][] events) {
        if (count == 0 || curIndex == events.length) {
            return 0;
        }
        if (dp[count][curIndex] != -1) {
            return dp[count][curIndex];
        }
        int nextIndex = nextIndices[curIndex];
        dp[count][curIndex] = Math.max(dfs(curIndex + 1, count, events), events[curIndex][2] + dfs(nextIndex, count - 1, events));
        return dp[count][curIndex];
    }
    
    public static int bisectRight(int[][] events, int target) {
        int left = 0, right = events.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (events[mid][0] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }   
}
