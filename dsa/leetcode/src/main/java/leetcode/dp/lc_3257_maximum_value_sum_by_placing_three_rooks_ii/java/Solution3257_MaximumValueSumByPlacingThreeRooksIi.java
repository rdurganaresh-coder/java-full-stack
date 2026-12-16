package leetcode.dp.lc_3257_maximum_value_sum_by_placing_three_rooks_ii.java;

// Problem: Maximum Value Sum by Placing Three Rooks II
// Approach 1/1: Java Best Solution 
// Source: https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3257 - Maximum Value Sum by Placing Three Rooks II (Hard)
 *
 * You are given a m x n 2D array board representing a chessboard, where board[i][j] represents the value of
 * the cell (i, j).
 *
 * Rooks in the same row or column attack each other. You need to place three rooks on the chessboard such
 * that the rooks do not attack each other.
 *
 * Return the maximum sum of the cell values on which the rooks are placed.
 *
 * Example 1:
 *
 * Input: board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * We can place the rooks in the cells (0, 2), (1, 3), and (2, 1) for a sum of 1 + 1 + 2 = 4.
 *
 * Example 2:
 *
 * Input: board = [[1,2,3],[4,5,6],[7,8,9]]
 *
 * Output: 15
 *
 * Explanation:
 *
 * We can place the rooks in the cells (0, 0), (1, 1), and (2, 2) for a sum of 1 + 5 + 9 = 15.
 *
 * Example 3:
 *
 * Input: board = [[1,1,1],[1,1,1],[1,1,1]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * We can place the rooks in the cells (0, 2), (1, 1), and (2, 0) for a sum of 1 + 1 + 1 = 3.
 *
 * Constraints:
 *
 * - 3 <= m == board.length <= 500
 *
 * - 3 <= n == board[i].length <= 500
 *
 * - -10^9 <= board[i][j] <= 10^9
 */
public class Solution3257_MaximumValueSumByPlacingThreeRooksIi {
    class Cell {
        int i;
        int j;
        int val;
    public Cell(int i, int j, int val) {
        this.i = i;
        this.j = j;
        this.val = val;
    }
        }
    public long maximumValueSum(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        List<Cell> cellList = new ArrayList<>();
            for (int i = 0; i < rows; i++) {
                PriorityQueue<Cell> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
                for (int j = 0; j < cols; j++) {
                    minHeap.offer(new Cell(i, j, board[i][j]));
                    if (minHeap.size() > 3) {
                        minHeap.poll();
                    }
                }
                while (!minHeap.isEmpty()) {
                    cellList.add(minHeap.poll());
                }
            }
        Collections.sort(cellList, (a, b) -> b.val - a.val);
        List<Cell> filteredList = new ArrayList<>();
        Map<Integer, Integer> columnCount = new HashMap<>();
        for (Cell cell : cellList) {
            int j = cell.j;
            if (columnCount.getOrDefault(j, 0) < 3) {
                filteredList.add(cell);
                columnCount.put(j, columnCount.getOrDefault(j, 0) + 1);
            }
        }
        long ans = Long.MIN_VALUE;
        for (int i = 0; i < Math.min(filteredList.size(), 15); i++) {
            for (int j = i+1; j < Math.min(filteredList.size(), 15); j++) {
                for (int k = j+1; k < Math.min(filteredList.size(), 15); k++) {
                    Cell cellI = filteredList.get(i);
                    Cell cellJ = filteredList.get(j);
                    Cell cellK = filteredList.get(k);
                    if (cellI.i == cellJ.i || cellI.i == cellK.i || cellJ.i == cellK.i ||
                        cellI.j == cellJ.j || cellI.j == cellK.j || cellJ.j == cellK.j) {
                        continue;
                    }
                    ans = Math.max(ans, 0L + cellI.val + cellJ.val + cellK.val);
                }
            }
        }
    return ans;
    }
}
