package leetcode.trees.lc_3382_maximum_area_rectangle_with_point_constraints_ii.java;

// Problem: Maximum Area Rectangle With Point Constraints II
// Approach 3/3: 3382. Maximum Area Rectangle With Point Constraints II
// Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3382 - Maximum Area Rectangle With Point Constraints II (Hard)
 *
 * There are n points on an infinite plane. You are given two integer arrays xCoord and yCoord where
 * (xCoord[i], yCoord[i]) represents the coordinates of the i^th point.
 *
 * Your task is to find the maximum area of a rectangle that:
 *
 * - Can be formed using four of these points as its corners.
 *
 * - Does not contain any other point inside or on its border.
 *
 * - Has its edges parallel to the axes.
 *
 * Return the maximum area that you can obtain or -1 if no such rectangle is possible.
 *
 * Example 1:
 *
 * Input: xCoord = [1,1,3,3], yCoord = [1,3,1,3]
 *
 * Output: 4
 *
 * Explanation:
 *
 * We can make a rectangle with these 4 points as corners and there is no other point that lies inside or on
 * the border. Hence, the maximum possible area would be 4.
 *
 * Example 2:
 *
 * Input: xCoord = [1,1,3,3,2], yCoord = [1,3,1,3,2]
 *
 * Output: -1
 *
 * Explanation:
 *
 * There is only one rectangle possible is with points [1,1], [1,3], [3,1] and [3,3] but [2,2] will always
 * lie inside it. Hence, returning -1.
 *
 * Example 3:
 *
 * Input: xCoord = [1,1,3,3,1,3], yCoord = [1,3,1,3,2,2]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The maximum area rectangle is formed by the points [1,3], [1,2], [3,2], [3,3], which has an area of 2.
 * Additionally, the points [1,1], [1,2], [3,1], [3,2] also form a valid rectangle with the same area.
 *
 * Constraints:
 *
 * - 1 <= xCoord.length == yCoord.length <= 2 * 10^5
 *
 * - 0 <= xCoord[i], yCoord[i] <= 8 * 10^7
 *
 * - All the given points are unique.
 */
public class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3 {
    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int n = xCoord.length;

        TreeMap<Integer, List<Integer>> xMap = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            xMap.putIfAbsent(xCoord[i], new ArrayList<>());
            xMap.get(xCoord[i]).add(yCoord[i]);
        }

        Map<String, int[]> coordinatePairMap = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> entry : xMap.entrySet()) {
            int x = entry.getKey();
            List<Integer> yList = entry.getValue();
            Collections.sort(yList);
            for (int i = 0; i < yList.size() - 1; i++) {
                coordinatePairMap.put(x + "_" + yList.get(i), new int[]{x, yList.get(i + 1)});
            }
        }

        Map<Integer, Integer> yxMap = new HashMap<>();
        TreeSet<Integer> sortedY = new TreeSet<>();
        long result = -1;
        for (Map.Entry<Integer, List<Integer>> entry : xMap.entrySet()) {
            int x = entry.getKey();
            List<Integer> yList = entry.getValue();
            for (int i = 0; i < yList.size() - 1; i++) {
                int y1 = yList.get(i);
                int y2 = yList.get(i + 1);
                if (sortedY.contains(y1)) {
                    int prevX = yxMap.get(y1);
                    String key = prevX + "_" + y1;
                    if (coordinatePairMap.containsKey(key) && coordinatePairMap.get(key)[1] == y2) {
                        result = Math.max(result, (long) (y2 - y1) * (x - prevX));
                    }
                }
            }

            for (int y : yList) {
                while (!sortedY.isEmpty()) {
                    Integer remY = sortedY.floor(y);
                    if (remY == null) {
                        break;
                    }
                    int remX = yxMap.get(remY);
                    String key = remX + "_" + remY;
                    if (coordinatePairMap.containsKey(key) && coordinatePairMap.get(key)[1] >= y) {
                        sortedY.remove(remY);
                    } else {
                        break;
                    }
                }
            }
            for (int i = 0; i < yList.size() - 1; i++) {
                sortedY.add(yList.get(i));
                yxMap.put(yList.get(i), x);
            }
        }
        return result;

    }
}
