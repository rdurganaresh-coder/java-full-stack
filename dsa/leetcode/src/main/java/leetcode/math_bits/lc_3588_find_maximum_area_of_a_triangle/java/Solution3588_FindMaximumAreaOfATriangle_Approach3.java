package leetcode.math_bits.lc_3588_find_maximum_area_of_a_triangle.java;

// Problem: Find Maximum Area of a Triangle
// Approach 3/3: JAVA || Using <Integer, TreeSet<Integer> 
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
public class Solution3588_FindMaximumAreaOfATriangle_Approach3 {
    public long maxArea(int[][] coords) {
        HashMap<Integer, TreeSet<Integer>> mapX = new HashMap<>();
        HashMap<Integer, TreeSet<Integer>> mapY = new HashMap<>();

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (int[] coord : coords) {
            int x = coord[0], y = coord[1];
            mapX.computeIfAbsent(x, set -> new TreeSet<>()).add(y);
            mapY.computeIfAbsent(y, set -> new TreeSet<>()).add(x);

            minX = Math.min(minX, x);
            minY = Math.min(minY, y);
            maxX = Math.max(maxX, x);
            maxY = Math.max(maxY, y);
        }

        long ans = Long.MIN_VALUE;
        // now lest calculate all those whose base is parallel to y Axis
        for (var item : mapX.entrySet()) {
            int key = item.getKey();
            TreeSet<Integer> values = item.getValue();
            if (values.size() <= 1) continue;

            int base = values.getLast() - values.getFirst();
            ans = Math.max(ans, (long) base * Math.abs(key - minX));
            ans = Math.max(ans, (long) base * Math.abs(key - maxX));
        }
        // now for base parallel to x Axis
        for (var item : mapY.entrySet()) {
            int key = item.getKey();
            TreeSet<Integer> values = item.getValue();
            if (values.size() <= 1) continue;

            int base = values.getLast() - values.getFirst();
            ans = Math.max(ans, (long) base * Math.abs(key - minY));
            ans = Math.max(ans, (long) base * Math.abs(key - maxY));
        }

        if (ans == Long.MIN_VALUE || ans == 0) {
            return -1;
        }

        return ans;
    }
}
