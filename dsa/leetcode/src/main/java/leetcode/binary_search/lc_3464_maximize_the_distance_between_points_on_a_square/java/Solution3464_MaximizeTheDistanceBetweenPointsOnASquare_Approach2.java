package leetcode.binary_search.lc_3464_maximize_the_distance_between_points_on_a_square.java;

// Problem: Maximize the Distance Between Points on a Square
// Approach 2/3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS 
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
public class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2 {
    public int maxDistance(int side, int[][] points, int k) {
        long[] res = new long[points.length];
        long lSide = (long) side;

        for (int i = 0; i < points.length; i++) {
            long x = points[i][0];
            long y = points[i][1];
            if (x == 0) res[i] = y;
            else if (y == lSide) 
                res[i] = lSide + x;
            else if (x == lSide) 
                res[i] = lSide * 3 - y;
            else res[i] = lSide * 4 - x;
        }
        Arrays.sort(res);

        int left = 1;
        int right = (int) ((lSide * 4) / k) + 1;
        
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (check(mid, res, lSide, k)) 
                left = mid;
            else right = mid;
        }
        return left;
    }

    private boolean check(int n, long[] res, long lSide, int k) {
        int m = res.length;
        int[] idx = new int[k];
        long perimeter = lSide * 4;
        
        idx[0] = 0;
        long curr = res[0];
        for (int i = 1; i < k; i++) {
            int pos = Arrays.binarySearch(res, curr + n);
            if (pos < 0) 
                pos = -(pos + 1);
            if (pos == m) 
                return false;
            idx[i] = pos;
            curr = res[pos];
        }
        
        if (res[idx[k - 1]] - res[0] <= perimeter - n) 
            return true;

        for (idx[0] = 1; idx[0] < idx[1]; idx[0]++) {
            for (int j = 1; j < k; j++) {
                while (idx[j] < m && res[idx[j]] < res[idx[j - 1]] + n) {
                    idx[j]++;
                }
                if (idx[j] == m) 
                    return false;
            }
            if (res[idx[k - 1]] - res[idx[0]] <= perimeter - n) 
                return true;
        }
        return false;
    }
}
