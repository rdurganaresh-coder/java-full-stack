package leetcode.math_bits.lc_3588_find_maximum_area_of_a_triangle.java;

// Problem: Find Maximum Area of a Triangle
// Approach 1/3: C++ | Very Easy To Understand | Beginner Friendly | Clean & Intuitive Solution 🚀
// Source: https://leetcode.com/problems/find-maximum-area-of-a-triangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3588 - Find Maximum Area of a Triangle (Medium)
 *
 * You are given a 2D array coords of size n x 2, representing the coordinates of n points in an infinite
 * Cartesian plane.
 *
 * Find twice the maximum area of a triangle with its corners at any three elements from coords, such that
 * at least one side of this triangle is parallel to the x-axis or y-axis. Formally, if the maximum area of
 * such a triangle is A, return 2 * A.
 *
 * If no such triangle exists, return -1.
 *
 * Note that a triangle cannot have zero area.
 *
 * Example 1:
 *
 * Input: coords = [[1,1],[1,2],[3,2],[3,3]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The triangle shown in the image has a base 1 and height 2. Hence its area is 1/2 * base * height = 1.
 *
 * Example 2:
 *
 * Input: coords = [[1,1],[2,2],[3,3]]
 *
 * Output: -1
 *
 * Explanation:
 *
 * The only possible triangle has corners (1, 1), (2, 2), and (3, 3). None of its sides are parallel to the
 * x-axis or the y-axis.
 *
 * Constraints:
 *
 * - 1 <= n == coords.length <= 10^5
 *
 * - 1 <= coords[i][0], coords[i][1] <= 10^6
 *
 * - All coords[i] are unique.
 */
public class Solution3588_FindMaximumAreaOfATriangle_Approach1 {
    public long maxArea(int[][] coords) {
        int n = coords.length;

        Map<Integer, TreeSet<Integer>> xMap = new HashMap<>();
        Map<Integer, TreeSet<Integer>> yMap = new HashMap<>();
        TreeSet<Integer> allX = new TreeSet<>();
        TreeSet<Integer> allY = new TreeSet<>();

        for (int[] coord : coords) {
            int x = coord[0], y = coord[1];
            xMap.computeIfAbsent(x, k -> new TreeSet<>()).add(y);
            yMap.computeIfAbsent(y, k -> new TreeSet<>()).add(x);
            allX.add(x);
            allY.add(y);
        }

        long ans = Long.MIN_VALUE;

        for (Map.Entry<Integer, TreeSet<Integer>> entry : xMap.entrySet()) {
            int x = entry.getKey();
            TreeSet<Integer> ySet = entry.getValue();
            if (ySet.size() < 2) continue;

            int minY = ySet.first();
            int maxY = ySet.last();
            int base = maxY - minY;

            int minX = allX.first();
            int maxX = allX.last();

            if (minX != x) ans = Math.max(ans, 1L * Math.abs(x - minX) * base);
            if (maxX != x) ans = Math.max(ans, 1L * Math.abs(x - maxX) * base);
        }

        for (Map.Entry<Integer, TreeSet<Integer>> entry : yMap.entrySet()) {
            int y = entry.getKey();
            TreeSet<Integer> xSet = entry.getValue();
            if (xSet.size() < 2) continue;

            int minX = xSet.first();
            int maxX = xSet.last();
            int base = maxX - minX;

            int minY = allY.first();
            int maxY = allY.last();

            if (minY != y) ans = Math.max(ans, 1L * Math.abs(y - minY) * base);
            if (maxY != y) ans = Math.max(ans, 1L * Math.abs(y - maxY) * base);
        }

        return ans == Long.MIN_VALUE ? -1 : ans;
    }
}
