package leetcode.graphs.lc_3594_minimum_time_to_transport_all_individuals.java;

// Problem: Minimum Time to Transport All Individuals
// Approach 2/2: Minimize Task Time Using Bitmask + DFS + Memoization
// Source: https://leetcode.com/problems/minimum-time-to-transport-all-individuals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3594 - Minimum Time to Transport All Individuals (Hard)
 *
 * You are given n individuals at a base camp who need to cross a river to reach a destination using a
 * single boat. The boat can carry at most k people at a time. The trip is affected by environmental
 * conditions that vary cyclically over m stages.
 *
 * Each stage j has a speed multiplier mul[j]:
 *
 * - If mul[j] > 1, the trip slows down.
 *
 * - If mul[j] < 1, the trip speeds up.
 *
 * Each individual i has a rowing strength represented by time[i], the time (in minutes) it takes them to
 * cross alone in neutral conditions.
 *
 * Rules:
 *
 * - A group g departing at stage j takes time equal to the maximum time[i] among its members, multiplied by
 * mul[j] minutes to reach the destination.
 *
 * - After the group crosses the river in time d, the stage advances by floor(d) % m steps.
 *
 * - If individuals are left behind, one person must return with the boat. Let r be the index of the
 * returning person, the return takes time[r] x mul[current_stage], defined as return_time, and the stage
 * advances by floor(return_time) % m.
 *
 * Return the minimum total time required to transport all individuals. If it is not possible to transport
 * all individuals to the destination, return -1.
 *
 * Example 1:
 *
 * Input: n = 1, k = 1, m = 2, time = [5], mul = [1.0,1.3]
 *
 * Output: 5.00000
 *
 * Explanation:
 *
 * - Individual 0 departs from stage 0, so crossing time = 5 x 1.00 = 5.00 minutes.
 *
 * - All team members are now at the destination. Thus, the total time taken is 5.00 minutes.
 *
 * Example 2:
 *
 * Input: n = 3, k = 2, m = 3, time = [2,5,8], mul = [1.0,1.5,0.75]
 *
 * Output: 14.50000
 *
 * Explanation:
 *
 * The optimal strategy is:
 *
 * - Send individuals 0 and 2 from the base camp to the destination from stage 0. The crossing time is
 * max(2, 8) x mul[0] = 8 x 1.00 = 8.00 minutes. The stage advances by floor(8.00) % 3 = 2, so the next
 * stage is (0 + 2) % 3 = 2.
 *
 * - Individual 0 returns alone from the destination to the base camp from stage 2. The return time is 2 x
 * mul[2] = 2 x 0.75 = 1.50 minutes. The stage advances by floor(1.50) % 3 = 1, so the next stage is (2 + 1)
 * % 3 = 0.
 *
 * - Send individuals 0 and 1 from the base camp to the destination from stage 0. The crossing time is
 * max(2, 5) x mul[0] = 5 x 1.00 = 5.00 minutes. The stage advances by floor(5.00) % 3 = 2, so the final
 * stage is (0 + 2) % 3 = 2.
 *
 * - All team members are now at the destination. The total time taken is 8.00 + 1.50 + 5.00 = 14.50 minutes.
 *
 * Example 3:
 *
 * Input: n = 2, k = 1, m = 2, time = [10,10], mul = [2.0,2.0]
 *
 * Output: -1.00000
 *
 * Explanation:
 *
 * - Since the boat can only carry one person at a time, it is impossible to transport both individuals as
 * one must always return. Thus, the answer is -1.00.
 *
 * Constraints:
 *
 * - 1 <= n == time.length <= 12
 *
 * - 1 <= k <= 5
 *
 * - 1 <= m <= 5
 *
 * - 1 <= time[i] <= 100
 *
 * - m == mul.length
 *
 * - 0.5 <= mul[i] <= 2.0
 */
public class Solution3594_MinimumTimeToTransportAllIndividuals_Approach2 {
    private double[][][][] dp = new double[4096][5][2][4];
    private int[] maxTime = new int[4096];

    private double dfs(int mask, int st, int across, int singles, int k, int m, int[] time, double[] mul) {
        if (mask == 0)
            return 0;

        if (singles > 3)
            return Double.MAX_VALUE;

        if (dp[mask][st][across][singles] == 0) {
            double res = Double.MAX_VALUE;

            if (across == 0) {
                for (int i = 1; i <= mask; i++) {
                    if ((i & mask) == i && Integer.bitCount(i) <= k) {
                        if (maxTime[i] == 0) {
                            for (int j = 0; j < time.length; j++) {
                                if (((1 << j) & i) != 0) {
                                    maxTime[i] = Math.max(maxTime[i], time[j]);
                                }
                            }
                        }

                        double took = mul[st] * maxTime[i];
                        int nextSt = (st + (int) Math.floor(took)) % m;

                        res = Math.min(res, took + dfs(mask - i, nextSt, 1,
                                singles + (Integer.bitCount(i) == 1 ? 1 : 0), k, m, time, mul));
                    }
                }
            } else {
                for (int i = 0; i < time.length; i++) {
                    if (((1 << i) & mask) == 0) {
                        double took = mul[st] * time[i];
                        int nextSt = (st + (int) Math.floor(took)) % m;

                        res = Math.min(res, took + dfs(mask + (1 << i), nextSt, 0, singles, k, m, time, mul));
                    }
                }
            }

            dp[mask][st][across][singles] = res;
        }

        return dp[mask][st][across][singles];
    }

    public double minTime(int n, int k, int m, int[] time, double[] mul) {
        if (k == 1 && n > 1)
            return -1;

        int fullMask = (1 << n) - 1;
        return dfs(fullMask, 0, 0, 0, k, m, time, mul);
    }
}
