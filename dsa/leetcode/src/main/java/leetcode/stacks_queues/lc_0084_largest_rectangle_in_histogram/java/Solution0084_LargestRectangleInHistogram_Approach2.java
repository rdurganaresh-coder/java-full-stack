package leetcode.stacks_queues.lc_0084_largest_rectangle_in_histogram.java;

// Problem: Largest Rectangle in Histogram
// Approach 2/3: Easiest Explanation 🧠 | Nearest greator to Left & Right logic🎯 | Java, Javascript, Python, C++ 🔥
// Source: https://leetcode.com/problems/largest-rectangle-in-histogram/

import java.util.*;

// Java
/**
 * [PROBLEM STATEMENT]
 * #84 - Largest Rectangle in Histogram (Hard)
 *
 * Given an array of integers heights representing the histogram's bar height where the width of each bar is
 * 1, return the area of the largest rectangle in the histogram.
 *
 * Example 1:
 *
 * Input: heights = [2,1,5,6,2,3]
 * Output: 10
 * Explanation: The above is a histogram where width of each bar is 1.
 * The largest rectangle is shown in the red area, which has an area = 10 units.
 *
 * Example 2:
 *
 * Input: heights = [2,4]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= heights.length <= 10^5
 *
 * - 0 <= heights[i] <= 10^4
 */
public class Solution0084_LargestRectangleInHistogram_Approach2 {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();

        // Nearest Smaller to Left
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear(); // Reuse stack

        // Nearest Smaller to Right
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = right[i] - left[i] - 1;
            maxArea = Math.max(maxArea, heights[i] * width);
        }
        return maxArea;
    }
}
