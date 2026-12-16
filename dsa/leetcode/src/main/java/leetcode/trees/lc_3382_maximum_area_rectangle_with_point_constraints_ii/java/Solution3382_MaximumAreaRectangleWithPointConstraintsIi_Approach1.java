package leetcode.trees.lc_3382_maximum_area_rectangle_with_point_constraints_ii.java;

// Problem: Maximum Area Rectangle With Point Constraints II
// Approach 1/3: Java Solution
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
public class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1 {
    private int size;
    private int[] tree;

    private void update(int pos, int val) {
        pos += size;
        tree[pos] = val;
        for (pos >>= 1; pos >= 1; pos >>= 1) {
            tree[pos] = Math.max(tree[2 * pos], tree[2 * pos + 1]);
        }
    }

    // Max over [l, r], inclusive; returns -1 for an empty range
    private int query(int l, int r) {
        int res = -1;
        if (l > r) return res;
        for (l += size, r += size + 1; l < r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) res = Math.max(res, tree[l++]);
            if ((r & 1) == 1) res = Math.max(res, tree[--r]);
        }
        return res;
    }

    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int n = xCoord.length;

        // Compress y
        int[] ys = yCoord.clone();
        Arrays.sort(ys);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || ys[i] != ys[i - 1]) ys[m++] = ys[i];
        }

        // Sort points by x, then y
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> xCoord[a] != xCoord[b]
                ? Integer.compare(xCoord[a], xCoord[b])
                : Integer.compare(yCoord[a], yCoord[b]));

        size = 1;
        while (size < m) size <<= 1;
        tree = new int[2 * size];
        Arrays.fill(tree, -1);

        int[] lastX = new int[m];
        Arrays.fill(lastX, -1);
        HashMap<Long, Integer> pairLast = new HashMap<>();

        long best = -1;
        int i = 0;
        while (i < n) {
            int j = i;
            int x = xCoord[order[i]];
            while (j < n && xCoord[order[j]] == x) j++;

            // Check every adjacent pair in this column
            for (int k = i; k + 1 < j; k++) {
                int y1 = Arrays.binarySearch(ys, 0, m, yCoord[order[k]]);
                int y2 = Arrays.binarySearch(ys, 0, m, yCoord[order[k + 1]]);
                long key = (long) y1 * m + y2;

                Integer x0 = pairLast.get(key);
                if (x0 != null
                        && lastX[y1] == x0 && lastX[y2] == x0
                        && query(y1 + 1, y2 - 1) < x0) {
                    long area = (long) (x - x0) * (ys[y2] - ys[y1]);
                    best = Math.max(best, area);
                }
                pairLast.put(key, x);
            }

            // Record this column's points
            for (int k = i; k < j; k++) {
                int y = Arrays.binarySearch(ys, 0, m, yCoord[order[k]]);
                lastX[y] = x;
                update(y, x);
            }
            i = j;
        }
        return best;
    }
}
