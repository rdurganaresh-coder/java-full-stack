package leetcode.math_bits.lc_0539_minimum_time_difference.java;

// Problem: Minimum Time Difference
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/minimum-time-difference/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #539 - Minimum Time Difference (Medium)
 *
 * Given a list of 24-hour clock time points in "HH:MM" format, return the minimum minutes difference
 * between any two time-points in the list.
 *
 * Example 1:
 *
 * Input: timePoints = ["23:59","00:00"]
 * Output: 1
 *
 * Example 2:
 *
 * Input: timePoints = ["00:00","23:59","00:00"]
 * Output: 0
 *
 * Constraints:
 *
 * - 2 <= timePoints.length <= 2 * 10^4
 *
 * - timePoints[i] is in the format "HH:MM".
 */
public class Solution0539_MinimumTimeDifference_Approach2 {

    public int findMinDifference(List<String> timePoints) {
        // create buckets array for the times converted to minutes
        boolean[] minutes = new boolean[24 * 60];
        for (String time : timePoints) {
            int min =
                Integer.parseInt(time.substring(0, 2)) * 60 +
                Integer.parseInt(time.substring(3));
            if (minutes[min]) return 0;
            minutes[min] = true;
        }
        int prevIndex = Integer.MAX_VALUE;
        int firstIndex = Integer.MAX_VALUE;
        int lastIndex = Integer.MAX_VALUE;
        int ans = Integer.MAX_VALUE;

        // find differences between adjacent elements in sorted array
        for (int i = 0; i < 24 * 60; i++) {
            if (minutes[i]) {
                if (prevIndex != Integer.MAX_VALUE) {
                    ans = Math.min(ans, i - prevIndex);
                }
                prevIndex = i;
                if (firstIndex == Integer.MAX_VALUE) {
                    firstIndex = i;
                }
                lastIndex = i;
            }
        }

        return Math.min(ans, 24 * 60 - lastIndex + firstIndex);
    }
}
