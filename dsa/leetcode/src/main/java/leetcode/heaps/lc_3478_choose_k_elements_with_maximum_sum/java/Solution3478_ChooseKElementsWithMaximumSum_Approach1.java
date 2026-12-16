package leetcode.heaps.lc_3478_choose_k_elements_with_maximum_sum.java;

// Problem: Choose K Elements With Maximum Sum
// Approach 1/3: Very intuitive || Easy to understand || Implemented using Priority Queue 
// Source: https://leetcode.com/problems/choose-k-elements-with-maximum-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3478 - Choose K Elements With Maximum Sum (Medium)
 *
 * You are given two integer arrays, nums1 and nums2, both of length n, along with a positive integer k.
 *
 * For each index i from 0 to n - 1, perform the following:
 *
 * - Find all indices j where nums1[j] is less than nums1[i].
 *
 * - Choose at most k values of nums2[j] at these indices to maximize the total sum.
 *
 * Return an array answer of size n, where answer[i] represents the result for the corresponding index i.
 *
 * Example 1:
 *
 * Input: nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2
 *
 * Output: [80,30,0,80,50]
 *
 * Explanation:
 *
 * - For i = 0: Select the 2 largest values from nums2 at indices [1, 2, 4] where nums1[j] < nums1[0],
 * resulting in 50 + 30 = 80.
 *
 * - For i = 1: Select the 2 largest values from nums2 at index [2] where nums1[j] < nums1[1], resulting in 30.
 *
 * - For i = 2: No indices satisfy nums1[j] < nums1[2], resulting in 0.
 *
 * - For i = 3: Select the 2 largest values from nums2 at indices [0, 1, 2, 4] where nums1[j] < nums1[3],
 * resulting in 50 + 30 = 80.
 *
 * - For i = 4: Select the 2 largest values from nums2 at indices [1, 2] where nums1[j] < nums1[4],
 * resulting in 30 + 20 = 50.
 *
 * Example 2:
 *
 * Input: nums1 = [2,2,2,2], nums2 = [3,1,2,3], k = 1
 *
 * Output: [0,0,0,0]
 *
 * Explanation:
 *
 * Since all elements in nums1 are equal, no indices satisfy the condition nums1[j] < nums1[i] for any i,
 * resulting in 0 for all positions.
 *
 * Constraints:
 *
 * - n == nums1.length == nums2.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums1[i], nums2[i] <= 10^6
 *
 * - 1 <= k <= n
 */
public class Solution3478_ChooseKElementsWithMaximumSum_Approach1 {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        long[] ans = new long[n];
        int[][] idx = new int[n][2];

        for (int i = 0; i < n; i++)
            idx[i] = new int[]{nums1[i], i};

        Arrays.sort(idx, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Map<Integer, Long> map = new HashMap<>();
        long sum = 0;
        int j = 0;

        for (int i = 0; i < n; i++) {
            int index = idx[i][1];

            while (j < i) {
                int prevIndex = idx[j][1];
                if (idx[j][0] >= idx[i][0]) break;

                pq.add(nums2[prevIndex]);
                sum += nums2[prevIndex];

                if (pq.size() > k) {
                    sum -= pq.poll();
                }
                j++;
            }

            map.put(index, sum);
        }

        for (int i = 0; i < n; i++)
            ans[i] = map.getOrDefault(i, 0L);

        return ans;
    }
}
