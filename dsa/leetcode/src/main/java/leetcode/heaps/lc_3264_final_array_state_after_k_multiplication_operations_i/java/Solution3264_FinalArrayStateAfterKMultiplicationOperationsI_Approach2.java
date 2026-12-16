package leetcode.heaps.lc_3264_final_array_state_after_k_multiplication_operations_i.java;

// Problem: Final Array State After K Multiplication Operations I
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3264 - Final Array State After K Multiplication Operations I (Easy)
 *
 * You are given an integer array nums, an integer k, and an integer multiplier.
 *
 * You need to perform k operations on nums. In each operation:
 *
 * - Find the minimum value x in nums. If there are multiple occurrences of the minimum value, select the
 * one that appears first.
 *
 * - Replace the selected minimum value x with x * multiplier.
 *
 * Return an integer array denoting the final state of nums after performing all k operations.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3,5,6], k = 5, multiplier = 2
 *
 * Output: [8,4,6,5,6]
 *
 * Explanation:
 *
 * Operation |
 * Result |
 *
 * After operation 1 |
 * [2, 2, 3, 5, 6] |
 *
 * After operation 2 |
 * [4, 2, 3, 5, 6] |
 *
 * After operation 3 |
 * [4, 4, 3, 5, 6] |
 *
 * After operation 4 |
 * [4, 4, 6, 5, 6] |
 *
 * After operation 5 |
 * [8, 4, 6, 5, 6] |
 *
 * Example 2:
 *
 * Input: nums = [1,2], k = 3, multiplier = 4
 *
 * Output: [16,8]
 *
 * Explanation:
 *
 * Operation |
 * Result |
 *
 * After operation 1 |
 * [4, 2] |
 *
 * After operation 2 |
 * [4, 8] |
 *
 * After operation 3 |
 * [16, 8] |
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 *
 * - 1 <= k <= 10
 *
 * - 1 <= multiplier <= 5
 */
public class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2 {

    public int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            int valueComparison = Integer.compare(a[0], b[0]);
            if (valueComparison == 0) {
                return Integer.compare(a[1], b[1]);
            }
            return valueComparison;
        });

        for (int i = 0; i < nums.length; i++) {
            heap.offer(new int[] { nums[i], i });
        }

        while (k-- > 0) {
            int[] smallest = heap.poll();
            int index = smallest[1];

            nums[index] *= multiplier;
            heap.offer(new int[] { nums[index], index });
        }

        return nums;
    }
}
