package leetcode.matrix.lc_3548_equal_sum_grid_partition_ii.java;

// Problem: Equal Sum Grid Partition II
// Approach 3/3: 98% beat || O(mn) || Store every elem min & max row/col indices || work on lower, upper segments v.v
// Source: https://leetcode.com/problems/equal-sum-grid-partition-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3548 - Equal Sum Grid Partition II (Hard)
 *
 * You are given an m x n matrix grid of positive integers. Your task is to determine if it is possible to
 * make either one horizontal or one vertical cut on the grid such that:
 *
 * - Each of the two resulting sections formed by the cut is non-empty.
 *
 * - The sum of elements in both sections is equal, or can be made equal by discounting at most one single
 * cell in total (from either section).
 *
 * - If a cell is discounted, the rest of the section must remain connected.
 *
 * Return true if such a partition exists; otherwise, return false.
 *
 * Note: A section is connected if every cell in it can be reached from any other cell by moving up, down,
 * left, or right through other cells in the section.
 *
 * Example 1:
 *
 * Input: grid = [[1,4],[2,3]]
 *
 * Output: true
 *
 * Explanation:
 *
 * - A horizontal cut after the first row gives sums 1 + 4 = 5 and 2 + 3 = 5, which are equal. Thus, the
 * answer is true.
 *
 * Example 2:
 *
 * Input: grid = [[1,2],[3,4]]
 *
 * Output: true
 *
 * Explanation:
 *
 * - A vertical cut after the first column gives sums 1 + 3 = 4 and 2 + 4 = 6.
 *
 * - By discounting 2 from the right section (6 - 2 = 4), both sections have equal sums and remain
 * connected. Thus, the answer is true.
 *
 * Example 3:
 *
 * Input: grid = [[1,2,4],[2,3,5]]
 *
 * Output: false
 *
 * Explanation:
 *
 * - A horizontal cut after the first row gives 1 + 2 + 4 = 7 and 2 + 3 + 5 = 10.
 *
 * - By discounting 3 from the bottom section (10 - 3 = 7), both sections have equal sums, but they do not
 * remain connected as it splits the bottom section into two parts ([2] and [5]). Thus, the answer is false.
 *
 * Example 4:
 *
 * Input: grid = [[4,1,8],[3,2,6]]
 *
 * Output: false
 *
 * Explanation:
 *
 * No valid cut exists, so the answer is false.
 *
 * Constraints:
 *
 * - 1 <= m == grid.length <= 10^5
 *
 * - 1 <= n == grid[i].length <= 10^5
 *
 * - 2 <= m * n <= 10^5
 *
 * - 1 <= grid[i][j] <= 10^5
 */
public class Solution3548_EqualSumGridPartitionIi_Approach3 {
    public boolean canPartitionGrid(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int MAXV = 100000;
        long totalRowSum = 0L, totalColSum = 0L;

        long[] prefixRowWise = new long[n];
        long[] prefixColWise = new long[m];

        int[] minRow = new int[MAXV + 1];
        int[] maxRow = new int[MAXV + 1];
        int[] minCol = new int[MAXV + 1];
        int[] maxCol = new int[MAXV + 1];

        Arrays.fill(minRow, -1);
        Arrays.fill(maxRow, -1);
        Arrays.fill(minCol, -1);
        Arrays.fill(maxCol, -1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int v = grid[i][j];
                long val = v;

                prefixRowWise[i] += val;
                prefixColWise[j] += val;

                if (minRow[v] == -1) {
                    minRow[v] = maxRow[v] = i;
                    minCol[v] = maxCol[v] = j;
                } else {
                    minRow[v] = Math.min(minRow[v], i);
                    maxRow[v] = Math.max(maxRow[v], i);
                    minCol[v] = Math.min(minCol[v], j);
                    maxCol[v] = Math.max(maxCol[v], j);
                }
            }
        }

        for (long r : prefixRowWise) totalRowSum += r;
        totalColSum = totalRowSum;

        long currentRowUpperSum = 0;
        for (int i = 0; i < n - 1; i++) {
            currentRowUpperSum += prefixRowWise[i];
            long lowerSegmentSum = totalRowSum - currentRowUpperSum;

            if (currentRowUpperSum == lowerSegmentSum) return true;

            if (currentRowUpperSum > lowerSegmentSum) {
                long diff = currentRowUpperSum - lowerSegmentSum;

                if (diff <= MAXV && minRow[(int) diff] != -1) {
                    if (i == 0 || m == 1) {
                        if (diff == grid[0][0] || diff == grid[0][m - 1] || diff == grid[i][0])
                            return true;
                    } else if (minRow[(int) diff] <= i) {
                        return true;
                    }
                }
            } else {
                long diff = lowerSegmentSum - currentRowUpperSum;

                if (diff <= MAXV && maxRow[(int) diff] != -1) {
                    if (i == n - 2 || m == 1) {
                        if (diff == grid[i + 1][0] || diff == grid[i + 1][m - 1] || diff == grid[n - 1][0])
                            return true;
                    } else if (maxRow[(int) diff] > i) {
                        return true;
                    }
                }
            }
        }

        long currentColLeftSum = 0;
        for (int j = 0; j < m - 1; j++) {
            currentColLeftSum += prefixColWise[j];
            long rightSegmentSum = totalColSum - currentColLeftSum;

            if (currentColLeftSum == rightSegmentSum) return true;

            if (currentColLeftSum > rightSegmentSum) {
                long diff = currentColLeftSum - rightSegmentSum;

                if (diff <= MAXV && minCol[(int) diff] != -1) {
                    if (j == 0 || n == 1) {
                        if (diff == grid[0][0] || diff == grid[n - 1][0] || diff == grid[0][j])
                            return true;
                    } else if (minCol[(int) diff] <= j) {
                        return true;
                    }
                }
            } else {
                long diff = rightSegmentSum - currentColLeftSum;

                if (diff <= MAXV && maxCol[(int) diff] != -1) {
                    if (j == m - 2 || n == 1) {
                        if (diff == grid[0][j + 1] || diff == grid[n - 1][j + 1] || diff == grid[0][m - 1])
                            return true;
                    } else if (maxCol[(int) diff] > j) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
