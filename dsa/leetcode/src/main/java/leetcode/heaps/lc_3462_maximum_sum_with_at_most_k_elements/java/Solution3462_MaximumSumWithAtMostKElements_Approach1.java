package leetcode.heaps.lc_3462_maximum_sum_with_at_most_k_elements.java;

// Problem: Maximum Sum With at Most K Elements
// Approach 1/3: ✔️ Easiest Solution & Beginner Friendly ✔️ | 🌟 O(N * M * Log(N)) 🌟 | 🔥 MaxHeap + Greedy 🔥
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
public class Solution3462_MaximumSumWithAtMostKElements_Approach1
{
    public long maxSum(int[][] grid, int[] limits, int k)
    {
        int n = grid.length, m = grid[0].length;
        long sum = 0;

        // Step 1: Use a max heap to store elements in descending order
        PriorityQueue<int[]> result = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        // Step 2: Push all grid elements into the heap with their row indices
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < m; j++)
            {
                result.add(new int[]{grid[i][j], i});
            }
        }

        // Step 3: Track elements taken from each row
        int[] caught = new int[n]; 

        // Step 4: Extract the largest element from the heap while respecting constraints
        while (k > 0 && !result.isEmpty())
        {
            int[] limited = result.poll();
            int value = limited[0], row = limited[1];

            if (caught[row] < limits[row])
            {
                sum += value;
                caught[row]++;
                k--;
            }
        }

        return sum;
    }
}
