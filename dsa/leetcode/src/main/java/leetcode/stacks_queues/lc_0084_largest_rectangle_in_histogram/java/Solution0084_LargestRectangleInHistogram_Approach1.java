package leetcode.stacks_queues.lc_0084_largest_rectangle_in_histogram.java;

// Problem: Largest Rectangle in Histogram
// Approach 1/3: Video Explanation
// Source: https://leetcode.com/problems/largest-rectangle-in-histogram/

import java.util.*;

import java.util.Stack;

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
public class Solution0084_LargestRectangleInHistogram_Approach1 {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            while (stack.peek() != -1 && heights[i] <= heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }

        while (stack.peek() != -1) {
            int height = heights[stack.pop()];
            int width = heights.length - stack.peek() - 1;
            maxArea = Math.max(maxArea, height * width);
        }

        return maxArea;
    }
}
