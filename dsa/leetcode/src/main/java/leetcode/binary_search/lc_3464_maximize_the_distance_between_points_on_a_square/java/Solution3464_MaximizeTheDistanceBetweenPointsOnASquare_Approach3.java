package leetcode.binary_search.lc_3464_maximize_the_distance_between_points_on_a_square.java;

// Problem: Maximize the Distance Between Points on a Square
// Approach 3/3: Hard Made Easy | Flatten the Square | Binary Search + Greedy | C++ | Java | Python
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
public class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3 {
    public int maxDistance(int side, int[][] points, int k) {

        List<Long> arr = new ArrayList<>();

        for (int[] p : points) {
            long x = p[0], y = p[1];

            if (y == 0) arr.add(x);
            else if (x == side) arr.add((long)side + y);
            else if (y == side) arr.add(3L * side - x);
            else arr.add(4L * side - y);
        }

        Collections.sort(arr);
        int n = arr.size();

        long low = 0, high = side, ans = 0;

        while (low <= high) {
            long mid = (low + high) / 2;

            if (!notValid(arr, n, k, mid, side)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) ans;
    }

    private boolean notValid(List<Long> arr, int n, int k, long d, int side) {
        for (int i = 0; i < n; i++) {
            int ptr = i, cnt = 1;

            while (cnt < k) {
                long target = arr.get(ptr) + d;

                int j = lowerBound(arr, target);

                if (j == n) break;

                ptr = j;
                cnt++;

                if (d + arr.get(ptr) > arr.get(i) + 4L * side) {
                    cnt = 0;
                    break;
                }
            }

            if (cnt == k) return false;
        }

        return true;
    }

    private int lowerBound(List<Long> arr, long target) {
        int l = 0, r = arr.size();
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr.get(mid) < target) l = mid + 1;
            else r = mid;
        }
        return l;
    }
}
