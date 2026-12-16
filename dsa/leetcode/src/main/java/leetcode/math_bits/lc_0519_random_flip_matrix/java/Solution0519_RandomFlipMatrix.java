package leetcode.math_bits.lc_0519_random_flip_matrix.java;

// Problem: Random Flip Matrix
// Approach 1/1: Java : Using HashMap
// Source: https://leetcode.com/problems/random-flip-matrix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #519 - Random Flip Matrix (Medium)
 *
 * There is an m x n binary grid matrix with all the values set 0 initially. Design an algorithm to randomly
 * pick an index (i, j) where matrix[i][j] == 0 and flips it to 1. All the indices (i, j) where matrix[i][j]
 * == 0 should be equally likely to be returned.
 *
 * Optimize your algorithm to minimize the number of calls made to the built-in random function of your
 * language and optimize the time and space complexity.
 *
 * Implement the Solution class:
 *
 * - Solution(int m, int n) Initializes the object with the size of the binary matrix m and n.
 *
 * - int[] flip() Returns a random index [i, j] of the matrix where matrix[i][j] == 0 and flips it to 1.
 *
 * - void reset() Resets all the values of the matrix to be 0.
 *
 * Example 1:
 *
 * Input
 * ["Solution", "flip", "flip", "flip", "reset", "flip"]
 * [[3, 1], [], [], [], [], []]
 * Output
 * [null, [1, 0], [2, 0], [0, 0], null, [2, 0]]
 *
 * Explanation
 * Solution solution = new Solution(3, 1);
 * solution.flip();  // return [1, 0], [0,0], [1,0], and [2,0] should be equally likely to be returned.
 * solution.flip();  // return [2, 0], Since [1,0] was returned, [2,0] and [0,0]
 * solution.flip();  // return [0, 0], Based on the previously returned indices, only [0,0] can be returned.
 * solution.reset(); // All the values are reset to 0 and can be returned.
 * solution.flip();  // return [2, 0], [0,0], [1,0], and [2,0] should be equally likely to be returned.
 *
 * Constraints:
 *
 * - 1 <= m, n <= 10^4
 *
 * - There will be at least one free cell for each call to flip.
 *
 * - At most 1000 calls will be made to flip and reset.
 */
public class Solution0519_RandomFlipMatrix {

    private final int rows ; 
    private final int cols ;

    private final Random rowIndexGenerator = new Random();
    private final Random colIndexGenerator = new Random();

    private final Map<Integer, Set<Integer>> map = new HashMap<>();

    public Solution0519_RandomFlipMatrix(int m, int n) {
        this.rows = m;
        this.cols = n;
    }
    
    public int[] flip() {
        int rowIndex = rowIndexGenerator.nextInt(this.rows);
        int colIndex = colIndexGenerator.nextInt(this.cols);

        while(map.containsKey(rowIndex) && map.get(rowIndex).contains(colIndex)) {
            // the generated pair is present
            rowIndex = rowIndexGenerator.nextInt(this.rows);
            colIndex = colIndexGenerator.nextInt(this.cols);
        }

        map.computeIfAbsent(rowIndex, _ -> new HashSet<>()).add(colIndex);

        return new int[]{rowIndex, colIndex};
    }
    
    public void reset() {
        map.clear();
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0519_RandomFlipMatrix(m, n);
 * int[] param_1 = obj.flip();
 * obj.reset();
 */
