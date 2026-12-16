package leetcode.matrix.lc_1030_matrix_cells_in_distance_order.java;

// Problem: Matrix Cells in Distance Order
// Approach 2/2: Easy to understand solution | Java
// Source: https://leetcode.com/problems/matrix-cells-in-distance-order/

import java.util.*;

class Pair {
    private int row;
    private int col;
    private int distance;

    public Pair(int row, int col, int distance) {
        this.row = row;
        this.col = col;
        this.distance = distance;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }

    public int getDist() {
        return this.distance;
    }

    public void setDistance(int d) {
        this.distance = d;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #1030 - Matrix Cells in Distance Order (Easy)
 *
 * You are given four integers row, cols, rCenter, and cCenter. There is a rows x cols matrix and you are on
 * the cell with the coordinates (rCenter, cCenter).
 *
 * Return the coordinates of all cells in the matrix, sorted by their distance from (rCenter, cCenter) from
 * the smallest distance to the largest distance. You may return the answer in any order that satisfies this
 * condition.
 *
 * The distance between two cells (r_1, c_1) and (r_2, c_2) is |r_1 - r_2| + |c_1 - c_2|.
 *
 * Example 1:
 *
 * Input: rows = 1, cols = 2, rCenter = 0, cCenter = 0
 * Output: [[0,0],[0,1]]
 * Explanation: The distances from (0, 0) to other cells are: [0,1]
 *
 * Example 2:
 *
 * Input: rows = 2, cols = 2, rCenter = 0, cCenter = 1
 * Output: [[0,1],[0,0],[1,1],[1,0]]
 * Explanation: The distances from (0, 1) to other cells are: [0,1,1,2]
 * The answer [[0,1],[1,1],[0,0],[1,0]] would also be accepted as correct.
 *
 * Example 3:
 *
 * Input: rows = 2, cols = 3, rCenter = 1, cCenter = 2
 * Output: [[1,2],[0,2],[1,1],[0,1],[1,0],[0,0]]
 * Explanation: The distances from (1, 2) to other cells are: [0,1,1,2,2,3]
 * There are other answers that would also be accepted as correct, such as [[1,2],[1,1],[0,2],[1,0],[0,1],[0,0]].
 *
 * Constraints:
 *
 * - 1 <= rows, cols <= 100
 *
 * - 0 <= rCenter < rows
 *
 * - 0 <= cCenter < cols
 */
public class Solution1030_MatrixCellsInDistanceOrder_Approach2 {
    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        List<Pair> cordinates = new ArrayList<>();
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                cordinates.add(new Pair(i, j, 0));
            }
        }
        
        for(Pair pair : cordinates) {
            int row = pair.getRow();
            int col = pair.getCol();
            int dist = pair.getDist();

            dist = Math.abs(rCenter - row) + Math.abs(cCenter - col);
            pair.setDistance(dist);
        }

        Collections.sort(cordinates, new Comparator<Pair>() {
            @Override 
            public int compare(Pair p1, Pair p2) {
                return p1.getDist() - p2.getDist();
            }
        });

        int[][] result = new int[rows * cols][2];
        int index = 0;

        for(Pair pair : cordinates) {
            int row = pair.getRow();
            int col = pair.getCol();

            result[index][0] = row;
            result[index][1] = col;

            index++;
        }

        return result;
    }
}
