package leetcode.graphs.lc_3594_minimum_time_to_transport_all_individuals.java;

// Problem: Minimum Time to Transport All Individuals
// Approach 1/2: Full Explanation || Dijkstra || 90%beat || bitmask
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
public class Solution3594_MinimumTimeToTransportAllIndividuals_Approach1 {

    class State {
        int mask, stage, side;
        double cost;

        State(int mask, int stage, int side, double cost) {
            this.mask = mask;
            this.stage = stage;
            this.side = side;
            this.cost = cost;
        }
    }

    // Count number of set bits (people selected)
    int countBits(int x) {
        int count = 0;
        while (x > 0) {
            count += x & 1;
            x >>= 1;
        }
        return count;
    }

    // Get max time among selected people (those whose bit is set in val)
    int calcMaxTime(int[] time, int val) {
        int max = Integer.MIN_VALUE;
        int i = 0;
        while (val > 0) {
            if ((val & 1) == 1) max = Math.max(max, time[i]);
            val >>= 1;
            i++;
        }
        return max;
    }

    public double minTime(int n, int k, int m, int[] time, double[] mul) {
        int maxMask = 1 << n;

        // Edge case: impossible if only 1 person can go at a time and n > 1
        if (k == 1 && n > 1) return -1;

        // Visited[mask][stage][side] to mark if we have processed a state
        boolean[][][] visited = new boolean[maxMask][m][2];

        // Precompute all possible valid groups of people with at most k members
        List<int[]> validGroups = new ArrayList<>();
        for (int i = 1; i < maxMask; i++) {
            if (countBits(i) <= k) {
                validGroups.add(new int[]{i, calcMaxTime(time, i)});
            }
        }

        // Min-heap: (total_time_so_far, mask, stage, side)
        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingDouble(s -> s.cost));
        pq.offer(new State(0, 0, 0, 0.0));  // Start from empty camp (mask=0), stage 0, boat on camp side

        while (!pq.isEmpty()) {
            State curr = pq.poll();

            if (curr.mask == (1 << n) - 1) return curr.cost; // All people transferred

            if (visited[curr.mask][curr.stage][curr.side]) continue;
            visited[curr.mask][curr.stage][curr.side] = true;

            if (curr.side == 0) {
                // Boat is at camp → send group to other side
                for (int[] group : validGroups) {
                    int groupMask = group[0], maxTime = group[1];
                    if ((curr.mask & groupMask) != 0) continue; // group already transferred

                    double travelTime = maxTime * mul[curr.stage];
                    int newStage = (curr.stage + (int)Math.floor(travelTime)) % m;
                    int newMask = curr.mask | groupMask;

                    if (!visited[newMask][newStage][1]) {
                        pq.offer(new State(newMask, newStage, 1, curr.cost + travelTime));
                    }
                }
            } else {
                // Boat is at destination → send 1 person back
                for (int i = 0; i < n; i++) {
                    if ((curr.mask & (1 << i)) != 0) {
                        double travelTime = time[i] * mul[curr.stage];
                        int newStage = (curr.stage + (int)Math.floor(travelTime)) % m;
                        int newMask = curr.mask ^ (1 << i); // person returns

                        if (!visited[newMask][newStage][0]) {
                            pq.offer(new State(newMask, newStage, 0, curr.cost + travelTime));
                        }
                    }
                }
            }
        }

        return -1; // If we never reached the full mask
    }
}
