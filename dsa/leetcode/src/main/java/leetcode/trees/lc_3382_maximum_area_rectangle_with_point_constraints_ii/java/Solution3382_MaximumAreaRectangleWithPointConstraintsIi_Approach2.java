package leetcode.trees.lc_3382_maximum_area_rectangle_with_point_constraints_ii.java;

// Problem: Maximum Area Rectangle With Point Constraints II
// Approach 2/3: Java | 107 ms | Beats 100% | O(n log n) | Sweep Line + Fenwick Tree   
// Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/

import java.util.*;

import java.util.Arrays;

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
public class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2 {
    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int[] yRankByIndex = new int[yCoord.length];
        int[] yByRank = new int[yCoord.length + 1];
        int maxYRank = this.calculateYRanks(yCoord, yRankByIndex, yByRank);

        long[] points = this.getSortedPoints(xCoord, yRankByIndex);

        FenwickTree fenwickTree = new FenwickTree(maxYRank);
        int[] maxX = new int[maxYRank + 1];
        int[] prevYRank = new int[maxYRank + 1];
        int[] prevInsertions = new int[maxYRank + 1];

        long maxArea = -1;
        long prevPoint = points[0];
        int prevPointYRank = (int) prevPoint;

        fenwickTree.increment(prevPointYRank);
        maxX[prevPointYRank] = (int) (prevPoint >> 32);

        for (int i = 1; i < points.length; i++) {
            int prevPointX = (int) (prevPoint >> 32);
            int prevPointY = yByRank[prevPointYRank];

            int x = (int) (points[i] >> 32);
            int yRank = (int) points[i];

            fenwickTree.increment(yRank);

            if (prevPointX == x) {
                int currentInsertions = fenwickTree.rangeSum(prevPointYRank, yRank);

                if (prevYRank[yRank] == prevPointYRank && currentInsertions == prevInsertions[yRank] + 2) {
                    long area = (long) (yByRank[yRank] - prevPointY) * (x - maxX[yRank]);
                    maxArea = Math.max(area, maxArea);
                }

                prevYRank[yRank] = prevPointYRank;
                prevInsertions[yRank] = currentInsertions;
            }

            maxX[yRank] = x;
            prevPointYRank = yRank;
            prevPoint = points[i];
        }

        return maxArea;
    }

    private int calculateYRanks(int[] yCoord, int[] yRankByIndex, int[] yByRank) {
        long[] sortedYs = new long[yCoord.length];

        for (int i = 0; i < yCoord.length; i++) {
            sortedYs[i] = ((long) yCoord[i] << 32) | i;
        }
        Arrays.sort(sortedYs);

        int yRank = 0;
        yByRank[0] = Integer.MIN_VALUE;

        for (long sortedY : sortedYs) {
            int y = (int) (sortedY >> 32);

            if (y != yByRank[yRank]) {
                yByRank[++yRank] = y;
            }

            yRankByIndex[(int) sortedY] = yRank;
        }

        return yRank;
    }

    private long[] getSortedPoints(int[] xCoord, int[] yRankByIndex) {
        long[] points = new long[xCoord.length];

        for (int i = 0; i < xCoord.length; i++) {
            points[i] = ((long) xCoord[i] << 32) | yRankByIndex[i];
        }
        Arrays.sort(points);

        return points;
    }

    private static class FenwickTree {
        private final int[] tree;

        public FenwickTree(int n) {
            tree = new int[n + 1];
        }

        public void increment(int i) {
            while (i < tree.length) {
                tree[i]++;
                i += i & -i;
            }
        }

        public int rangeSum(int from, int to) {
            int left = from - 1;
            int right = to;
            int sum = 0;

            while (left != right) {
                if (right > left) {
                    sum += tree[right];
                    right -= right & -right;
                } else {
                    sum -= tree[left];
                    left -= left & -left;
                }
            }

            return sum;
        }
    }
}
