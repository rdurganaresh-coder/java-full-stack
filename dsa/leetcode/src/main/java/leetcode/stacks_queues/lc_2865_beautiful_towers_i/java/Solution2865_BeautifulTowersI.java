package leetcode.stacks_queues.lc_2865_beautiful_towers_i.java;

// Problem: Beautiful Towers I
// Approach 1/1: Monotonic Stack + Prefix Sum || Brute Force
// Source: https://leetcode.com/problems/beautiful-towers-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2865 - Beautiful Towers I (Medium)
 *
 * You are given an array heights of n integers representing the number of bricks in n consecutive towers.
 * Your task is to remove some bricks to form a mountain-shaped tower arrangement. In this arrangement, the
 * tower heights are non-decreasing, reaching a maximum peak value with one or multiple consecutive towers
 * and then non-increasing.
 *
 * Return the maximum possible sum of heights of a mountain-shaped tower arrangement.
 *
 * Example 1:
 *
 * Input: heights = [5,3,4,1,1]
 *
 * Output: 13
 *
 * Explanation:
 *
 * We remove some bricks to make heights = [5,3,3,1,1], the peak is at index 0.
 *
 * Example 2:
 *
 * Input: heights = [6,5,3,9,2,7]
 *
 * Output: 22
 *
 * Explanation:
 *
 * We remove some bricks to make heights = [3,3,3,9,2,2], the peak is at index 3.
 *
 * Example 3:
 *
 * Input: heights = [3,2,5,5,2,3]
 *
 * Output: 18
 *
 * Explanation:
 *
 * We remove some bricks to make heights = [2,2,5,5,2,2], the peak is at index 2 or 3.
 *
 * Constraints:
 *
 * - 1 <= n == heights.length <= 10^3
 *
 * - 1 <= heights[i] <= 10^9
 */
public class Solution2865_BeautifulTowersI {
    public long maximumSumOfHeights(int[] heights) {
        int n = heights.length;
        Stack<Integer> s = new Stack<>();

        long[] nextSum = new long[n]; // next equals or smaller sum
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && heights[s.peek()] > heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nextSum[i] = 1L * (n - i) * heights[i];
                // or
                // nextSum[i] = ((long)(n - i)) * heights[i];
            } else {
                nextSum[i] = 1L * (s.peek() - i) * heights[i];
                nextSum[i] += nextSum[s.peek()];
            }
            s.push(i);
        }

        long[] prevSum = new long[n]; // previous equals or smaller sum
        s.clear();
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && heights[s.peek()] > heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                prevSum[i] = 1L * (i + 1) * heights[i];
            } else {
                prevSum[i] = 1L * (i - s.peek()) * heights[i];
                prevSum[i] += prevSum[s.peek()];
            }
            s.push(i);
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, prevSum[i] + nextSum[i] - heights[i]);
        }
        return ans;
    }
}
