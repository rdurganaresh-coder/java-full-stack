package leetcode.dp.lc_0085_maximal_rectangle.java;

// Problem: Maximal Rectangle
// Approach 2/3: Stack + Histogram Trick 🎯| FAANG Favourite and Easy Code🏆 | Java, JavaScript, Python, C++ 🔥
// Source: https://leetcode.com/problems/maximal-rectangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #85 - Maximal Rectangle (Hard)
 *
 * Given a rows x cols binary matrix filled with 0's and 1's, find the largest rectangle containing only 1's
 * and return its area.
 *
 * Example 1:
 *
 * Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
 * Output: 6
 * Explanation: The maximal rectangle is shown in the above picture.
 *
 * Example 2:
 *
 * Input: matrix = [["0"]]
 * Output: 0
 *
 * Example 3:
 *
 * Input: matrix = [["1"]]
 * Output: 1
 *
 * Constraints:
 *
 * - rows == matrix.length
 *
 * - cols == matrix[i].length
 *
 * - 1 <= rows, cols <= 200
 *
 * - matrix[i][j] is '0' or '1'.
 */
public class Solution0085_MaximalRectangle_Approach2 {
    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;

        int maxArea = 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];

        for (char[] row : matrix) {
            for (int i = 0; i < cols; i++) {
                // Update heights: increment if '1', reset if '0'
                heights[i] = (row[i] == '1') ? heights[i] + 1 : 0;
            }
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }

        return maxArea;
    }

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();

        // Nearest Smaller to Left
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            left[i] = (stack.isEmpty()) ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear(); // Reuse stack

        // Nearest Smaller to Right
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            right[i] = (stack.isEmpty()) ? n : stack.peek();
            stack.push(i);
        }

        // Compute max area
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = right[i] - left[i] - 1;
            maxArea = Math.max(maxArea, heights[i] * width);
        }

        return maxArea;
    }
}
