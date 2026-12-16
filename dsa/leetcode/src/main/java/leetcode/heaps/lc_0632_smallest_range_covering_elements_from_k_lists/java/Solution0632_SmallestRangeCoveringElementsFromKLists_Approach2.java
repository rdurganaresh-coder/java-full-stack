package leetcode.heaps.lc_0632_smallest_range_covering_elements_from_k_lists.java;

// Problem: Smallest Range Covering Elements from K Lists
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #632 - Smallest Range Covering Elements from K Lists (Hard)
 *
 * You have k lists of sorted integers in non-decreasing order. Find the smallest range that includes at
 * least one number from each of the k lists.
 *
 * We define the range [a, b] is smaller than range [c, d] if b - a < d - c or a < c if b - a == d - c.
 *
 * Example 1:
 *
 * Input: nums = [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]
 * Output: [20,24]
 * Explanation:
 * List 1: [4, 10, 15, 24,26], 24 is in range [20,24].
 * List 2: [0, 9, 12, 20], 20 is in range [20,24].
 * List 3: [5, 18, 22, 30], 22 is in range [20,24].
 *
 * Example 2:
 *
 * Input: nums = [[1,2,3],[1,2,3],[1,2,3]]
 * Output: [1,1]
 *
 * Constraints:
 *
 * - nums.length == k
 *
 * - 1 <= k <= 3500
 *
 * - 1 <= nums[i].length <= 50
 *
 * - -10^5 <= nums[i][j] <= 10^5
 *
 * - nums[i] is sorted in non-decreasing order.
 */
public class Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2 {

    public int[] smallestRange(List<List<Integer>> nums) {
        // Priority queue to store (value, list index, element index)
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );
        int maxVal = Integer.MIN_VALUE, rangeStart = 0, rangeEnd =
            Integer.MAX_VALUE;

        // Insert the first element from each list into the min-heap
        for (int i = 0; i < nums.size(); i++) {
            pq.offer(new int[] { nums.get(i).get(0), i, 0 });
            maxVal = Math.max(maxVal, nums.get(i).get(0));
        }

        // Continue until we can't proceed further
        while (pq.size() == nums.size()) {
            int[] data = pq.poll();
            int minVal = data[0], row = data[1], col = data[2];

            // Update the smallest range
            if (maxVal - minVal < rangeEnd - rangeStart) {
                rangeStart = minVal;
                rangeEnd = maxVal;
            }

            // If possible, add the next element from the same row to the heap
            if (col + 1 < nums.get(row).size()) {
                int nextVal = nums.get(row).get(col + 1);
                pq.offer(new int[] { nextVal, row, col + 1 });
                maxVal = Math.max(maxVal, nextVal);
            }
        }

        return new int[] { rangeStart, rangeEnd };
    }
}
