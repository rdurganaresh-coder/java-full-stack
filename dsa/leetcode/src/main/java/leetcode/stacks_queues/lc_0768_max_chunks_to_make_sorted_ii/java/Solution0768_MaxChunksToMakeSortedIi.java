package leetcode.stacks_queues.lc_0768_max_chunks_to_make_sorted_ii.java;

// Problem: Max Chunks To Make Sorted II
// Approach 1/1: 🚀 From Multiset Matching to a Greedy Insight | O(N log N) → O(N) | Beats 100% | C++
// Source: https://leetcode.com/problems/max-chunks-to-make-sorted-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #768 - Max Chunks To Make Sorted II (Hard)
 *
 * You are given an integer array arr.
 *
 * We split arr into some number of chunks (i.e., partitions), and individually sort each chunk. After
 * concatenating them, the result should equal the sorted array.
 *
 * Return the largest number of chunks we can make to sort the array.
 *
 * Example 1:
 *
 * Input: arr = [5,4,3,2,1]
 * Output: 1
 * Explanation:
 * Splitting into two or more chunks will not return the required result.
 * For example, splitting into [5, 4], [3, 2, 1] will result in [4, 5, 1, 2, 3], which isn't sorted.
 *
 * Example 2:
 *
 * Input: arr = [2,1,3,4,4]
 * Output: 4
 * Explanation:
 * We can split into two chunks, such as [2, 1], [3, 4, 4].
 * However, splitting into [2, 1], [3], [4], [4] is the highest number of chunks possible.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 2000
 *
 * - 0 <= arr[i] <= 10^8
 */
public class Solution0768_MaxChunksToMakeSortedIi {
    public int maxChunksToSorted(int[] arr) {

        int n = arr.length;

        // rMin[i] = minimum element from i ... n-1
        int[] rMin = new int[n];
        rMin[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            rMin[i] = Math.min(rMin[i + 1], arr[i]);
        }

        int leftMax = arr[0];
        int chunks = 0;

        // Try every possible split.
        for (int i = 0; i < n - 1; i++) {
            leftMax = Math.max(leftMax, arr[i]);

            // Every element on the left is <= every element on the right.
            if (leftMax <= rMin[i + 1])
                chunks++;
        }

        // Last chunk.
        return chunks + 1;
    }
}
