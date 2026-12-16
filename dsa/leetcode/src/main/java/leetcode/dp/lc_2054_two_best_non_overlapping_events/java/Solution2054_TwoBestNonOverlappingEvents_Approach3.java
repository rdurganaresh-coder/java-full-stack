package leetcode.dp.lc_2054_two_best_non_overlapping_events.java;

// Problem: Two Best Non-Overlapping Events
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/two-best-non-overlapping-events/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2054 - Two Best Non-Overlapping Events (Medium)
 *
 * You are given a 0-indexed 2D integer array of events where events[i] = [startTime_i, endTime_i, value_i].
 * The i^th event starts at startTime_i_ and ends at endTime_i, and if you attend this event, you will
 * receive a value of value_i. You can choose at most two non-overlapping events to attend such that the sum
 * of their values is maximized.
 *
 * Return this maximum sum.
 *
 * Note that the start time and end time is inclusive: that is, you cannot attend two events where one of
 * them starts and the other ends at the same time. More specifically, if you attend an event with end time
 * t, the next event must start at or after t + 1.
 *
 * Example 1:
 *
 * Input: events = [[1,3,2],[4,5,2],[2,4,3]]
 * Output: 4
 * Explanation: Choose the green events, 0 and 1 for a sum of 2 + 2 = 4.
 *
 * Example 2:
 *
 * Input: events = [[1,3,2],[4,5,2],[1,5,5]]
 * Output: 5
 * Explanation: Choose event 2 for a sum of 5.
 *
 * Example 3:
 *
 * Input: events = [[1,5,3],[1,5,1],[6,6,5]]
 * Output: 8
 * Explanation: Choose events 0 and 2 for a sum of 3 + 5 = 8.
 *
 * Constraints:
 *
 * - 2 <= events.length <= 10^5
 *
 * - events[i].length == 3
 *
 * - 1 <= startTime_i <= endTime_i <= 10^9
 *
 * - 1 <= value_i <= 10^6
 */
public class Solution2054_TwoBestNonOverlappingEvents_Approach3 {

    public int maxTwoEvents(int[][] events) {
        List<int[]> times = new ArrayList<>();

        // Convert events into start and end times with their values
        for (int[] event : events) {
            // 1 denotes start time
            times.add(new int[] { event[0], 1, event[2] });
            // 0 denotes end time
            times.add(new int[] { event[1] + 1, 0, event[2] });
        }

        // Sort the times: first by time, then by type (end before start for same time)
        times.sort((a, b) ->
            a[0] == b[0]
                ? Integer.compare(a[1], b[1])
                : Integer.compare(a[0], b[0])
        );

        int ans = 0, maxValue = 0;

        // Process the sorted times
        for (int[] timeValue : times) {
            if (timeValue[1] == 1) {
                // Start time: Calculate the maximum sum
                ans = Math.max(ans, timeValue[2] + maxValue);
            } else {
                // End time: Update the maximum value seen so far
                maxValue = Math.max(maxValue, timeValue[2]);
            }
        }

        return ans;
    }
}
