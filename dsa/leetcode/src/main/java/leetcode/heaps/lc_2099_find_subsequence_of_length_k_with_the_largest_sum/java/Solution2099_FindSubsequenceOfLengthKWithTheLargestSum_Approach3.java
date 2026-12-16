package leetcode.heaps.lc_2099_find_subsequence_of_length_k_with_the_largest_sum.java;

// Problem: Find Subsequence of Length K With the Largest Sum
// Approach 3/3: CPP / JAVA / PYTHON / GO ||🫅Priority Queue ||👍100% beats ||😊Easy to understand
// Source: https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2099 - Find Subsequence of Length K With the Largest Sum (Easy)
 *
 * You are given an integer array nums and an integer k. You want to find a subsequence of nums of length k
 * that has the largest sum.
 *
 * Return any such subsequence as an integer array of length k.
 *
 * A subsequence is an array that can be derived from another array by deleting some or no elements without
 * changing the order of the remaining elements.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3,3], k = 2
 * Output: [3,3]
 * Explanation:
 * The subsequence has the largest sum of 3 + 3 = 6.
 *
 * Example 2:
 *
 * Input: nums = [-1,-2,3,4], k = 3
 * Output: [-1,3,4]
 * Explanation:
 * The subsequence has the largest sum of -1 + 3 + 4 = 6.
 *
 * Example 3:
 *
 * Input: nums = [3,4,3,3], k = 2
 * Output: [3,4]
 * Explanation:
 * The subsequence has the largest sum of 3 + 4 = 7.
 * Another possible subsequence is [4, 3].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - -10^5 <= nums[i] <= 10^5
 *
 * - 1 <= k <= nums.length
 */
public class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3 {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < nums.length; i++) {
            pq.offer(new int[]{nums[i], i});
            if (pq.size() > k) pq.poll();
        }
        int[][] indices = pq.toArray(new int[0][0]);
        Arrays.sort(indices, Comparator.comparingInt(a -> a[1]));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = nums[indices[i][1]];
        }
        return result;
    }
}
