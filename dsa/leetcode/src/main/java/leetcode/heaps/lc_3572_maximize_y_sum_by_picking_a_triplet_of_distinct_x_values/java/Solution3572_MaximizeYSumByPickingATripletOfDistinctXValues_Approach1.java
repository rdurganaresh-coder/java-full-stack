package leetcode.heaps.lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values.java;

// Problem: Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values
// Approach 1/3: 💡Three Solutions| Multiple Language | Beats 100% 🔥 (O(n) Time, O(1) Space)
// Source: https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3572 - Maximize YSum by Picking a Triplet of Distinct XValues (Medium)
 *
 * You are given two integer arrays x and y, each of length n. You must choose three distinct indices i, j,
 * and k such that:
 *
 * - x[i] != x[j]
 *
 * - x[j] != x[k]
 *
 * - x[k] != x[i]
 *
 * Your goal is to maximize the value of y[i] + y[j] + y[k] under these conditions. Return the maximum
 * possible sum that can be obtained by choosing such a triplet of indices.
 *
 * If no such triplet exists, return -1.
 *
 * Example 1:
 *
 * Input: x = [1,2,1,3,2], y = [5,3,4,6,2]
 *
 * Output: 14
 *
 * Explanation:
 *
 * - Choose i = 0 (x[i] = 1, y[i] = 5), j = 1 (x[j] = 2, y[j] = 3), k = 3 (x[k] = 3, y[k] = 6).
 *
 * - All three values chosen from x are distinct. 5 + 3 + 6 = 14 is the maximum we can obtain. Hence, the
 * output is 14.
 *
 * Example 2:
 *
 * Input: x = [1,2,1,2], y = [4,5,6,7]
 *
 * Output: -1
 *
 * Explanation:
 *
 * - There are only two distinct values in x. Hence, the output is -1.
 *
 * Constraints:
 *
 * - n == x.length == y.length
 *
 * - 3 <= n <= 10^5
 *
 * - 1 <= x[i], y[i] <= 10^6
 */
public class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1 {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < x.length; i++) {
            map.put(x[i], Math.max(map.getOrDefault(x[i], 0), y[i]));
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int val : map.values()) {
            maxHeap.add(val);
        }

        if (maxHeap.size() < 3) return -1;

        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += maxHeap.poll();
        }

        return sum;
    }
}
