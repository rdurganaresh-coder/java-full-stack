package leetcode.dp.lc_2163_minimum_difference_in_sums_after_removal_of_elements.java;

// Problem: Minimum Difference in Sums After Removal of Elements
// Approach 3/3: Best Explanation With Diagram & illustration, no GPT || Heap In Prefix-Suffix, Beats %93.81
// Source: https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2163 - Minimum Difference in Sums After Removal of Elements (Hard)
 *
 * You are given a 0-indexed integer array nums consisting of 3 * n elements.
 *
 * You are allowed to remove any subsequence of elements of size exactly n from nums. The remaining 2 * n
 * elements will be divided into two equal parts:
 *
 * - The first n elements belonging to the first part and their sum is sum_first.
 *
 * - The next n elements belonging to the second part and their sum is sum_second.
 *
 * The difference in sums of the two parts is denoted as sum_first - sum_second.
 *
 * - For example, if sum_first = 3 and sum_second = 2, their difference is 1.
 *
 * - Similarly, if sum_first = 2 and sum_second = 3, their difference is -1.
 *
 * Return the minimum difference possible between the sums of the two parts after the removal of n elements.
 *
 * Example 1:
 *
 * Input: nums = [3,1,2]
 * Output: -1
 * Explanation: Here, nums has 3 elements, so n = 1.
 * Thus we have to remove 1 element from nums and divide the array into two equal parts.
 * - If we remove nums[0] = 3, the array will be [1,2]. The difference in sums of the two parts will be 1 -
 * 2 = -1.
 * - If we remove nums[1] = 1, the array will be [3,2]. The difference in sums of the two parts will be 3 -
 * 2 = 1.
 * - If we remove nums[2] = 2, the array will be [3,1]. The difference in sums of the two parts will be 3 -
 * 1 = 2.
 * The minimum difference between sums of the two parts is min(-1,1,2) = -1.
 *
 * Example 2:
 *
 * Input: nums = [7,9,5,8,1,3]
 * Output: 1
 * Explanation: Here n = 2. So we must remove 2 elements and divide the remaining array into two parts
 * containing two elements each.
 * If we remove nums[2] = 5 and nums[3] = 8, the resultant array will be [7,9,1,3]. The difference in sums
 * will be (7+9) - (1+3) = 12.
 * To obtain the minimum difference, we should remove nums[1] = 9 and nums[4] = 1. The resultant array
 * becomes [7,5,8,3]. The difference in sums of the two parts is (7+5) - (8+3) = 1.
 * It can be shown that it is not possible to obtain a difference smaller than 1.
 *
 * Constraints:
 *
 * - nums.length == 3 * n
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3 {
    public long minimumDifference(int[] nums) {
        int n = nums.length;
        int k = n / 3;

        // Step 1: Build prefix sums using max-heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long[] prefix = new long[n];
        long sum = 0;

        // process starting k element
        for (int i = 0; i < k; ++i) {
            maxHeap.add(nums[i]);
            sum += nums[i];
        }
        prefix[k - 1] = sum;

        // process more element and choose k only
        for (int i = k; i < 2 * k; ++i) {
            if (maxHeap.peek() > nums[i]) {
                prefix[i] = prefix[i - 1] - maxHeap.peek() + nums[i];
                maxHeap.poll();
                maxHeap.add(nums[i]);
            } else {
                prefix[i] = prefix[i - 1]; // carry forward the previous sum
            }
        }

        // Step 2: Build suffix sums using min-heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        long[] suffix = new long[n];
        sum = 0;

        for (int i = n - 1; i >= n - k; --i) {
            minHeap.add(nums[i]);
            sum += nums[i];
        }
        suffix[n - k] = sum;

        for (int i = n - k - 1; i >= k; --i) {
            if (minHeap.peek() < nums[i]) {
                suffix[i] = suffix[i + 1] - minHeap.peek() + nums[i];
                minHeap.add(nums[i]);
                minHeap.poll();
            } else {
                suffix[i] = suffix[i + 1]; // carry forward the previous sum
            }
        }

        // Step 3: Compute minimum difference of partitions
        long ans = Long.MAX_VALUE;
        for (int i = k - 1; i < 2 * k; ++i) {
            ans = Math.min(ans, prefix[i] - suffix[i + 1]);
        }

        return ans;
    }
}
