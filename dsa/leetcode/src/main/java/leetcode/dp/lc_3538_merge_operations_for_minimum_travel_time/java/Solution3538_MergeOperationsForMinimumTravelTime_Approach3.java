package leetcode.dp.lc_3538_merge_operations_for_minimum_travel_time.java;

// Problem: Merge Operations for Minimum Travel Time
// Approach 3/3: 2D DP - Detailed Explanation - Python/Java/C++
// Source: https://leetcode.com/problems/merge-operations-for-minimum-travel-time/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3538 - Merge Operations for Minimum Travel Time (Hard)
 *
 * You are given a straight road of length l km, an integer n, an integer k, and two integer arrays,
 * position and time, each of length n.
 *
 * The array position lists the positions (in km) of signs in strictly increasing order (with position[0] =
 * 0 and position[n - 1] = l).
 *
 * Each time[i] represents the time (in minutes) required to travel 1 km between position[i] and position[i + 1].
 *
 * You must perform exactly k merge operations. In one merge, you can choose any two adjacent signs at
 * indices i and i + 1 (with i > 0 and i + 1 < n) and:
 *
 * - Update the sign at index i + 1 so that its time becomes time[i] + time[i + 1].
 *
 * - Remove the sign at index i.
 *
 * Return the minimum total travel time (in minutes) to travel from 0 to l after exactly k merges.
 *
 * Example 1:
 *
 * Input: l = 10, n = 4, k = 1, position = [0,3,8,10], time = [5,8,3,6]
 *
 * Output: 62
 *
 * Explanation:
 *
 * -
 *
 * Merge the signs at indices 1 and 2. Remove the sign at index 1, and change the time at index 2 to 8 + 3 = 11.
 *
 * - After the merge:
 *
 * - position array: [0, 8, 10]
 *
 * - time array: [5, 11, 6]
 *
 * -
 *
 * -
 *
 * Segment |
 * Distance (km) |
 * Time per km (min) |
 * Segment Travel Time (min) |
 *
 * 0 -> 8 |
 * 8 |
 * 5 |
 * 8 x 5 = 40 |
 *
 * 8 -> 10 |
 * 2 |
 * 11 |
 * 2 x 11 = 22 |
 *
 * - Total Travel Time: 40 + 22 = 62, which is the minimum possible time after exactly 1 merge.
 *
 * Example 2:
 *
 * Input: l = 5, n = 5, k = 1, position = [0,1,2,3,5], time = [8,3,9,3,3]
 *
 * Output: 34
 *
 * Explanation:
 *
 * - Merge the signs at indices 1 and 2. Remove the sign at index 1, and change the time at index 2 to 3 + 9
 * = 12.
 *
 * - After the merge:
 *
 * - position array: [0, 2, 3, 5]
 *
 * - time array: [8, 12, 3, 3]
 *
 * -
 *
 * -
 *
 * Segment |
 * Distance (km) |
 * Time per km (min) |
 * Segment Travel Time (min) |
 *
 * 0 -> 2 |
 * 2 |
 * 8 |
 * 2 x 8 = 16 |
 *
 * 2 -> 3 |
 * 1 |
 * 12 |
 * 1 x 12 = 12 |
 *
 * 3 -> 5 |
 * 2 |
 * 3 |
 * 2 x 3 = 6 |
 *
 * - Total Travel Time: 16 + 12 + 6 = 34, which is the minimum possible time after exactly 1 merge.
 *
 * Constraints:
 *
 * - 1 <= l <= 10^5
 *
 * - 2 <= n <= min(l + 1, 50)
 *
 * - 0 <= k <= min(n - 2, 10)
 *
 * - position.length == n
 *
 * - position[0] = 0 and position[n - 1] = l
 *
 * - position is sorted in strictly increasing order.
 *
 * - time.length == n
 *
 * - 1 <= time[i] <= 100
 *
 * - 1 <= sum(time) <= 100
 */
public class Solution3538_MergeOperationsForMinimumTravelTime_Approach3 {
    public int minTravelTime(int l, int n, int k, int[] position, int[] time) {
        long[] pref_t = new long[n];
        pref_t[0] = time[0];
        for (int i = 1; i < n; i++) {
            pref_t[i] = pref_t[i - 1] + time[i];
        }

        List<Map<Integer, Long>>[] dp = new List[n];
        for (int i = 0; i < n; i++) {
            dp[i] = new ArrayList<>();
            for (int m = 0; m <= k; m++) {
                dp[i].add(new HashMap<>());
            }
        }
        dp[0].get(0).put(time[0], 0L);

        for (int i = 0; i < n; i++) {
            for (int m = 0; m <= k; m++) {
                for (Map.Entry<Integer, Long> e : dp[i].get(m).entrySet()) {
                    int accum = e.getKey();
                    long time_t = e.getValue();
                    for (int j = i + 1; j < n; j++) {
                        int rem = j - i - 1;
                        if (m + rem > k) continue;
                        long seg_time = (long)(position[j] - position[i]) * accum;
                        long new_time = time_t + seg_time;
                        int new_acc = (int)(pref_t[j] - pref_t[i]);
                        int rd = m + rem;
                        Long curr = dp[j].get(rd).get(new_acc);
                        if (curr == null || new_time < curr) {
                            dp[j].get(rd).put(new_acc, new_time);
                        }
                    }
                }
            }
        }

        long res = Long.MAX_VALUE;
        for (long time_t : dp[n - 1].get(k).values()) {
            res = Math.min(res, time_t);
        }
        return (int)res;
    }
}
