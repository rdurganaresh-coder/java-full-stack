package leetcode.stacks_queues.lc_0084_largest_rectangle_in_histogram.java;

// Problem: Largest Rectangle in Histogram
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/largest-rectangle-in-histogram/

import java.util.*;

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
public class Solution0084_LargestRectangleInHistogram_Approach3 {
    public int largestRectangleArea(int[] heights) {
      int area = 0, n = heights.length;
      int start;
      Stack<Pair<Integer,Integer>> stack = new Stack<>();
      for(int i=0;i<heights.length;i++){
         int curHt =heights[i];
         start = i;
        while(!stack.isEmpty() && stack.peek().getValue() > curHt){
          Pair<Integer,Integer> pair = stack.pop();
          int index = pair.getKey();
          int h = pair.getValue();
          area = Math.max(area, h * (i - index));
          start = index;
        }
        stack.push(new Pair(start,curHt));
      }
      
       while(!stack.isEmpty()){
          Pair<Integer,Integer> pair = stack.pop();
          int index = pair.getKey();
          int h = pair.getValue();
          area = Math.max(area, h * (n - index));
       }
        return area;
    }
  
}
