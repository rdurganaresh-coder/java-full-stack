package leetcode.binary_search.lc_3464_maximize_the_distance_between_points_on_a_square.java;

// Problem: Maximize the Distance Between Points on a Square
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3464 - Maximize the Distance Between Points on a Square (Hard)
 *
 * You are given an integer side, representing the edge length of a square with corners at (0, 0), (0,
 * side), (side, 0), and (side, side) on a Cartesian plane.
 *
 * You are also given a positive integer k and a 2D integer array points, where points[i] = [x_i, y_i]
 * represents the coordinate of a point lying on the boundary of the square.
 *
 * You need to select k elements among points such that the minimum Manhattan distance between any two
 * points is maximized.
 *
 * Return the maximum possible minimum Manhattan distance between the selected k points.
 *
 * The Manhattan Distance between two cells (x_i, y_i) and (x_j, y_j) is |x_i - x_j| + |y_i - y_j|.
 *
 * Example 1:
 *
 * Input: side = 2, points = [[0,2],[2,0],[2,2],[0,0]], k = 4
 *
 * Output: 2
 *
 * Explanation:
 *
 * Select all four points.
 *
 * Example 2:
 *
 * Input: side = 2, points = [[0,0],[1,2],[2,0],[2,2],[2,1]], k = 4
 *
 * Output: 1
 *
 * Explanation:
 *
 * Select the points (0, 0), (2, 0), (2, 2), and (2, 1).
 *
 * Example 3:
 *
 * Input: side = 2, points = [[0,0],[0,1],[0,2],[1,2],[2,0],[2,2],[2,1]], k = 5
 *
 * Output: 1
 *
 * Explanation:
 *
 * Select the points (0, 0), (0, 1), (0, 2), (1, 2), and (2, 2).
 *
 * Constraints:
 *
 * - 1 <= side <= 10^9
 *
 * - 4 <= points.length <= min(4 * side, 15 * 10^3)
 *
 * - points[i] == [x_i, y_i]
 *
 * - The input is generated such that:
 *
 * - points[i] lies on the boundary of the square.
 *
 * - All points[i] are unique.
 *
 * - 4 <= k <= min(25, points.length)
 */
public class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1 {

    public int maxDistance(int side, int[][] points, int k) {
        List<Long> arr = new ArrayList<>();

        for (int[] p : points) {
            int x = p[0];
            int y = p[1];
            if (x == 0) {
                arr.add((long) y);
            } else if (y == side) {
                arr.add((long) side + x);
            } else if (x == side) {
                arr.add(side * 3L - y);
            } else {
                arr.add(side * 4L - x);
            }
        }
        Collections.sort(arr);

        long lo = 1;
        long hi = side;
        int ans = 0;

        while (lo <= hi) {
            long mid = (lo + hi) / 2;
            if (check(arr, side, k, mid)) {
                lo = mid + 1;
                ans = (int) mid;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }

    private boolean check(List<Long> arr, int side, int k, long limit) {
        long perimeter = side * 4L;

        for (long start : arr) {
            long end = start + perimeter - limit;
            long cur = start;

            for (int i = 0; i < k - 1; i++) {
                int idx = lowerBound(arr, cur + limit);
                if (idx == arr.size() || arr.get(idx) > end) {
                    cur = -1;
                    break;
                }
                cur = arr.get(idx);
            }

            if (cur >= 0) {
                return true;
            }
        }
        return false;
    }

    private int lowerBound(List<Long> arr, long target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
