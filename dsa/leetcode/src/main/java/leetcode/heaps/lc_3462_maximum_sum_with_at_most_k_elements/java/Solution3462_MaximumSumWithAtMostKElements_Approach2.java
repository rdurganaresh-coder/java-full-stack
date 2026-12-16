package leetcode.heaps.lc_3462_maximum_sum_with_at_most_k_elements.java;

// Problem: Maximum Sum With at Most K Elements
// Approach 2/3: Simple solution using priority queue
// Source: https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3462 - Maximum Sum With at Most K Elements (Medium)
 *
 * You are given a 2D integer matrix grid of size n x m, an integer array limits of length n, and an integer
 * k. The task is to find the maximum sum of at most k elements from the matrix grid such that:
 *
 * -
 *
 * The number of elements taken from the i^th row of grid does not exceed limits[i].
 *
 * Return the maximum sum.
 *
 * Example 1:
 *
 * Input: grid = [[1,2],[3,4]], limits = [1,2], k = 2
 *
 * Output: 7
 *
 * Explanation:
 *
 * - From the second row, we can take at most 2 elements. The elements taken are 4 and 3.
 *
 * - The maximum possible sum of at most 2 selected elements is 4 + 3 = 7.
 *
 * Example 2:
 *
 * Input: grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3
 *
 * Output: 21
 *
 * Explanation:
 *
 * - From the first row, we can take at most 2 elements. The element taken is 7.
 *
 * - From the second row, we can take at most 2 elements. The elements taken are 8 and 6.
 *
 * - The maximum possible sum of at most 3 selected elements is 7 + 8 + 6 = 21.
 *
 * Constraints:
 *
 * - n == grid.length == limits.length
 *
 * - m == grid[i].length
 *
 * - 1 <= n, m <= 500
 *
 * - 0 <= grid[i][j] <= 10^5
 *
 * - 0 <= limits[i] <= m
 *
 * - 0 <= k <= min(n * m, sum(limits))
 */
public class Solution3462_MaximumSumWithAtMostKElements_Approach2 {
    public long maxSum(int[][] grid, int[] limits, int k) {
        if(grid.length == 0) return 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> temp;
        for(int i = 0; i< grid.length; i++) {
            temp = new PriorityQueue<>(Collections.reverseOrder());
            for(int j = 0; j < grid[i].length; j++) {
                temp.add(grid[i][j]);
            }
            int cnt = 0;
            while(!temp.isEmpty() && cnt < limits[i]) {
                pq.add(temp.poll());
                cnt+=1;
            } 
        }
        long result = 0, count = 0;
        while(!pq.isEmpty() && count < k) {
            result+=pq.poll();
            count+=1;
        }
        return result;
    }
}
