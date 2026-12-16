package leetcode.heaps.lc_1353_maximum_number_of_events_that_can_be_attended.java;

// Problem: Maximum Number of Events That Can Be Attended
// Approach 2/3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 93.13% 🔥 | 🌟 O(N Log N) 🌟 | 🔥 Min Heap 🔥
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
public class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2 
{
    public int maxEvents(int[][] events) 
    {
        // Step 1: Sort events by start day
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Min-heap for event end days
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); 
        
        int i = 0;
        int count = 0;
        int n = events.length;

        // Step 3: Find the last day to simulate
        int lastDay = 0;
        for (int[] e : events) 
        {
            lastDay = Math.max(lastDay, e[1]);
        }

        // Step 4: Simulate each day
        for (int day = 1; day <= lastDay; day++) 
        {
            // Step 4.1: Add all events starting today
            while (i < n && events[i][0] == day) 
            {
                minHeap.offer(events[i][1]);
                i++;
            }

            // Step 4.2: Remove expired events
            while (!minHeap.isEmpty() && minHeap.peek() < day) 
            {
                minHeap.poll();
            }

            // Step 4.3: Attend the event with earliest end
            if (!minHeap.isEmpty()) 
            {
                minHeap.poll();
                count++;
            }

            // Step 5: Break early if done
            if (i == n && minHeap.isEmpty())
            {
                break;
            } 
        }

        // Step 6: Return total attended events
        return count;
    }
}
