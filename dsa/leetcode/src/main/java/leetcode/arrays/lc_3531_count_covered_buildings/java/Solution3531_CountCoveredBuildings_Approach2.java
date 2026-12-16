package leetcode.arrays.lc_3531_count_covered_buildings.java;

// Problem: Count Covered Buildings
// Approach 2/3: Clean O(N) Solution | No Sort or TreeSet | Java | Python
// Source: https://leetcode.com/problems/count-covered-buildings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3531 - Count Covered Buildings (Medium)
 *
 * You are given a positive integer n, representing an n x n city. You are also given a 2D grid buildings,
 * where buildings[i] = [x, y] denotes a unique building located at coordinates [x, y].
 *
 * A building is covered if there is at least one building in all four directions: left, right, above, and below.
 *
 * Return the number of covered buildings.
 *
 * Example 1:
 *
 * Input: n = 3, buildings = [[1,2],[2,2],[3,2],[2,1],[2,3]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * - Only building [2,2] is covered as it has at least one building:
 *
 * - above ([1,2])
 *
 * - below ([3,2])
 *
 * - left ([2,1])
 *
 * - right ([2,3])
 *
 * - Thus, the count of covered buildings is 1.
 *
 * Example 2:
 *
 * Input: n = 3, buildings = [[1,1],[1,2],[2,1],[2,2]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * - No building has at least one building in all four directions.
 *
 * Example 3:
 *
 * Input: n = 5, buildings = [[1,3],[3,2],[3,3],[3,5],[5,3]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * - Only building [3,3] is covered as it has at least one building:
 *
 * - above ([1,3])
 *
 * - below ([5,3])
 *
 * - left ([3,2])
 *
 * - right ([3,5])
 *
 * - Thus, the count of covered buildings is 1.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= buildings.length <= 10^5
 *
 * - buildings[i] = [x, y]
 *
 * - 1 <= x, y <= n
 *
 * - All coordinates of buildings are unique.
 */
public class Solution3531_CountCoveredBuildings_Approach2 {
    public int countCoveredBuildings(int n, int[][] buildings) {
        Map<Integer, int[]> yRangeGivenX = new HashMap<>();
        Map<Integer, int[]> xRangeGivenY = new HashMap<>();
        
        for (int[] b : buildings) {
            int x = b[0], y = b[1];
            yRangeGivenX.putIfAbsent(x, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
            yRangeGivenX.get(x)[0] = Math.min(yRangeGivenX.get(x)[0], y);
            yRangeGivenX.get(x)[1] = Math.max(yRangeGivenX.get(x)[1], y);

            xRangeGivenY.putIfAbsent(y, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
            xRangeGivenY.get(y)[0] = Math.min(xRangeGivenY.get(y)[0], x);
            xRangeGivenY.get(y)[1] = Math.max(xRangeGivenY.get(y)[1], x);
        }
        
        int count = 0;
        for (int[] b : buildings) {
            int x = b[0], y = b[1];
            if (xRangeGivenY.get(y)[0] < x && x < xRangeGivenY.get(y)[1] &&
                yRangeGivenX.get(x)[0] < y && y < yRangeGivenX.get(x)[1]) {
                count++;
            }
        }
        
        return count;
    }
}
