package leetcode.arrays.lc_0452_minimum_number_of_arrows_to_burst_balloons.java;

// Problem: Minimum Number of Arrows to Burst Balloons
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #452 - Minimum Number of Arrows to Burst Balloons (Medium)
 *
 * There are some spherical balloons taped onto a flat wall that represents the XY-plane. The balloons are
 * represented as a 2D integer array points where points[i] = [x_start, x_end] denotes a balloon whose
 * horizontal diameter stretches between x_start and x_end. You do not know the exact y-coordinates of the
 * balloons.
 *
 * Arrows can be shot up directly vertically (in the positive y-direction) from different points along the
 * x-axis. A balloon with x_start and x_end is burst by an arrow shot at x if x_start <= x <= x_end. There
 * is no limit to the number of arrows that can be shot. A shot arrow keeps traveling up infinitely,
 * bursting any balloons in its path.
 *
 * Given the array points, return the minimum number of arrows that must be shot to burst all balloons.
 *
 * Example 1:
 *
 * Input: points = [[10,16],[2,8],[1,6],[7,12]]
 * Output: 2
 * Explanation: The balloons can be burst by 2 arrows:
 * - Shoot an arrow at x = 6, bursting the balloons [2,8] and [1,6].
 * - Shoot an arrow at x = 11, bursting the balloons [10,16] and [7,12].
 *
 * Example 2:
 *
 * Input: points = [[1,2],[3,4],[5,6],[7,8]]
 * Output: 4
 * Explanation: One arrow needs to be shot for each balloon for a total of 4 arrows.
 *
 * Example 3:
 *
 * Input: points = [[1,2],[2,3],[3,4],[4,5]]
 * Output: 2
 * Explanation: The balloons can be burst by 2 arrows:
 * - Shoot an arrow at x = 2, bursting the balloons [1,2] and [2,3].
 * - Shoot an arrow at x = 4, bursting the balloons [3,4] and [4,5].
 *
 * Constraints:
 *
 * - 1 <= points.length <= 10^5
 *
 * - points[i].length == 2
 *
 * - -2^31 <= x_start < x_end <= 2^31 - 1
 */
public class Solution0452_MinimumNumberOfArrowsToBurstBalloons {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt((int[] a) -> a[0])
                              .thenComparingInt((int[] a) -> a[1]));

        var res = points.length;
        var prev = points[0];
        for (int i = 1; i < points.length; i++) {
            int[] curr = points[i];
            if (curr[0] <= prev[1]) {
                res--;
                prev[0] = curr[0];
                prev[1] = Math.min(curr[1], prev[1]);
            } else {
                prev = curr;
            }
        }

        return res;
    }
}
