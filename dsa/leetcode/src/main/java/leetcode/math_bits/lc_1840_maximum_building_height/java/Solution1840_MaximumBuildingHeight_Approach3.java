package leetcode.math_bits.lc_1840_maximum_building_height.java;

// Problem: Maximum Building Height
// Approach 3/3: Constraint Propagation + Peak Calculation | video solution available
// Source: https://leetcode.com/problems/maximum-building-height/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1840 - Maximum Building Height (Hard)
 *
 * You want to build n new buildings in a city. The new buildings will be built in a line and are labeled
 * from 1 to n.
 *
 * However, there are city restrictions on the heights of the new buildings:
 *
 * - The height of each building must be a non-negative integer.
 *
 * - The height of the first building must be 0.
 *
 * - The height difference between any two adjacent buildings cannot exceed 1.
 *
 * Additionally, there are city restrictions on the maximum height of specific buildings. These restrictions
 * are given as a 2D integer array restrictions where restrictions[i] = [id_i, maxHeight_i] indicates that
 * building id_i must have a height less than or equal to maxHeight_i.
 *
 * It is guaranteed that each building will appear at most once in restrictions, and building 1 will not be
 * in restrictions.
 *
 * Return the maximum possible height of the tallest building.
 *
 * Example 1:
 *
 * Input: n = 5, restrictions = [[2,1],[4,1]]
 * Output: 2
 * Explanation: The green area in the image indicates the maximum allowed height for each building.
 * We can build the buildings with heights [0,1,2,1,2], and the tallest building has a height of 2.
 *
 * Example 2:
 *
 * Input: n = 6, restrictions = []
 * Output: 5
 * Explanation: The green area in the image indicates the maximum allowed height for each building.
 * We can build the buildings with heights [0,1,2,3,4,5], and the tallest building has a height of 5.
 *
 * Example 3:
 *
 * Input: n = 10, restrictions = [[5,3],[2,5],[7,4],[10,3]]
 * Output: 5
 * Explanation: The green area in the image indicates the maximum allowed height for each building.
 * We can build the buildings with heights [0,1,2,3,3,4,4,5,4,3], and the tallest building has a height of 5.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^9
 *
 * - 0 <= restrictions.length <= min(n - 1, 10^5)
 *
 * - 2 <= id_i <= n
 *
 * - id_i is unique.
 *
 * - 0 <= maxHeight_i <= 10^9
 */
public class Solution1840_MaximumBuildingHeight_Approach3 {
    public int maxBuilding(int n, int[][] restrictions) {
        List<int[]> list = new ArrayList<>();

        for (int[] r : restrictions) {
            list.add(new int[]{r[0], r[1]});
        }

        list.add(new int[]{1, 0});
        list.sort((a, b) -> Integer.compare(a[0], b[0]));

        if (list.get(list.size() - 1)[0] != n) {
            list.add(new int[]{n, n - 1});
        }

        int m = list.size();

        // Left -> Right
        for (int i = 1; i < m; i++) {
            int dist = list.get(i)[0] - list.get(i - 1)[0];
            list.get(i)[1] =Math.min(list.get(i)[1],list.get(i - 1)[1] + dist);
        }

        // Right -> Left
        for (int i = m - 2; i >= 0; i--) {
            int dist = list.get(i + 1)[0] - list.get(i)[0];
            list.get(i)[1] =Math.min(list.get(i)[1],list.get(i + 1)[1] + dist);
        }

        long ans = 0;

        for (int i = 1; i < m; i++) {
            long x1 = list.get(i - 1)[0];
            long h1 = list.get(i - 1)[1];

            long x2 = list.get(i)[0];
            long h2 = list.get(i)[1];

            long d = x2 - x1;
            ans = Math.max(ans, (h1 + h2 + d) / 2);
        }

        return (int) ans;
    }
}
