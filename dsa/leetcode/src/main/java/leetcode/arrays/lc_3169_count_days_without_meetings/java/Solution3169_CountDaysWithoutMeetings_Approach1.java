package leetcode.arrays.lc_3169_count_days_without_meetings.java;

// Problem: Count Days Without Meetings
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-days-without-meetings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3169 - Count Days Without Meetings (Medium)
 *
 * You are given a positive integer days representing the total number of days an employee is available for
 * work (starting from day 1). You are also given a 2D array meetings of size n where, meetings[i] =
 * [start_i, end_i] represents the starting and ending days of meeting i (inclusive).
 *
 * Return the count of days when the employee is available for work but no meetings are scheduled.
 *
 * Note: The meetings may overlap.
 *
 * Example 1:
 *
 * Input: days = 10, meetings = [[5,7],[1,3],[9,10]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * There is no meeting scheduled on the 4^th and 8^th days.
 *
 * Example 2:
 *
 * Input: days = 5, meetings = [[2,4],[1,3]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * There is no meeting scheduled on the 5^th day.
 *
 * Example 3:
 *
 * Input: days = 6, meetings = [[1,6]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * Meetings are scheduled for all working days.
 *
 * Constraints:
 *
 * - 1 <= days <= 10^9
 *
 * - 1 <= meetings.length <= 10^5
 *
 * - meetings[i].length == 2
 *
 * - 1 <= meetings[i][0] <= meetings[i][1] <= days
 */
public class Solution3169_CountDaysWithoutMeetings_Approach1 {

    public int countDays(int days, int[][] meetings) {
        TreeMap<Integer, Integer> dayMap = new TreeMap<>();
        int prefixSum = 0, freeDays = 0, previousDay = days;

        for (int[] meeting : meetings) {
            // Set first day of meetings
            previousDay = Math.min(previousDay, meeting[0]);

            // Process start and end of meeting
            dayMap.put(meeting[0], dayMap.getOrDefault(meeting[0], 0) + 1);
            dayMap.put(
                meeting[1] + 1,
                dayMap.getOrDefault(meeting[1] + 1, 0) - 1
            );
        }

        // Add all days before the first day of meetings
        freeDays += (previousDay - 1);
        for (Map.Entry<Integer, Integer> day : dayMap.entrySet()) {
            int currentDay = day.getKey();

            // Add current range of days without a meeting
            if (prefixSum == 0) {
                freeDays += (currentDay - previousDay);
            }
            prefixSum += day.getValue();
            previousDay = currentDay;
        }

        // Add all days after the last day of meetings
        freeDays += days - previousDay + 1;
        return freeDays;
    }
}
