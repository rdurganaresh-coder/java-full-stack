package leetcode.heaps.lc_1353_maximum_number_of_events_that_can_be_attended.java;

// Problem: Maximum Number of Events That Can Be Attended
// Approach 3/3: Disjoint Set || Greedy
// Source: https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1353 - Maximum Number of Events That Can Be Attended (Medium)
 *
 * You are given an array of events where events[i] = [startDay_i, endDay_i]. Every event i starts at
 * startDay_i_ and ends at endDay_i.
 *
 * You can attend an event i at any day d where startDay_i <= d <= endDay_i. You can only attend one event
 * at any time d.
 *
 * Return the maximum number of events you can attend.
 *
 * Example 1:
 *
 * Input: events = [[1,2],[2,3],[3,4]]
 * Output: 3
 * Explanation: You can attend all the three events.
 * One way to attend them all is as shown.
 * Attend the first event on day 1.
 * Attend the second event on day 2.
 * Attend the third event on day 3.
 *
 * Example 2:
 *
 * Input: events= [[1,2],[2,3],[3,4],[1,2]]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= events.length <= 10^5
 *
 * - events[i].length == 2
 *
 * - 1 <= startDay_i <= endDay_i <= 10^5
 */
public class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3 {
    int search(int[] nextDay, int day) {
        if (nextDay[day] != day) {
            nextDay[day] = search(nextDay, nextDay[day]);
        }
        return nextDay[day];
    }

    public int maxEvents(int[][] events) {
        Arrays.sort(events, (a, b) -> a[1] - b[1]);

        int[] nextDay = new int[events[events.length - 1][1] + 2];
        for (int d = 0; d < nextDay.length; d++) {
            nextDay[d] = d;
        }

        int count = 0;
        for (int[] evt : events) {
            int start = evt[0];
            int end = evt[1];
            int day = search(nextDay, start);
            if (day <= end) {
                count++;
                nextDay[day] = search(nextDay, day + 1);
            }
        }

        return count;
    }

}
