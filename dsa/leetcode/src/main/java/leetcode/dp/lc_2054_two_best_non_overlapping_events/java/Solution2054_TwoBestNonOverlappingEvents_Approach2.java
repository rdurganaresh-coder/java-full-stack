package leetcode.dp.lc_2054_two_best_non_overlapping_events.java;

// Problem: Two Best Non-Overlapping Events
// Approach 2/3: Official Editorial #2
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
public class Solution2054_TwoBestNonOverlappingEvents_Approach2 {

    public int maxTwoEvents(int[][] events) {
        //Create a PriorityQueue to store the pair ending time and value.
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>(
            Comparator.comparingInt(Pair::getKey)
        );

        //Sort the array in ascending order
        Arrays.sort(events, (a, b) -> a[0] - b[0]);

        int maxVal = 0, maxSum = 0;

        for (int[] event : events) {
            // Poll all valid events from queue and take their maximum.
            while (!pq.isEmpty() && pq.peek().getKey() < event[0]) {
                maxVal = Math.max(maxVal, pq.peek().getValue());
                pq.poll();
            }

            maxSum = Math.max(maxSum, maxVal + event[2]);
            pq.add(new Pair<>(event[1], event[2]));
        }

        return maxSum;
    }
}
