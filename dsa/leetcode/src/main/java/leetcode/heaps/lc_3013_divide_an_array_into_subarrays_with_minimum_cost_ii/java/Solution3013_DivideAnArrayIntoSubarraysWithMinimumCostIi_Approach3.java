package leetcode.heaps.lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii.java;

// Problem: Divide an Array Into Subarrays With Minimum Cost II
// Approach 3/3: Binary Indexed Tree (BIT) with Binary Lifting approach to ensure a 100% performance score.
// Source: https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3013 - Divide an Array Into Subarrays With Minimum Cost II (Hard)
 *
 * You are given a 0-indexed array of integers nums of length n, and two positive integers k and dist.
 *
 * The cost of an array is the value of its first element. For example, the cost of [1,2,3] is 1 while the
 * cost of [3,4,1] is 3.
 *
 * You need to divide nums into k disjoint contiguous subarrays, such that the difference between the
 * starting index of the second subarray and the starting index of the kth subarray should be less than or
 * equal to dist. In other words, if you divide nums into the subarrays nums[0..(i_1 - 1)], nums[i_1..(i_2 -
 * 1)], ..., nums[i_k-1..(n - 1)], then i_k-1 - i_1 <= dist.
 *
 * Return the minimum possible sum of the cost of these subarrays.
 *
 * Example 1:
 *
 * Input: nums = [1,3,2,6,4,2], k = 3, dist = 3
 * Output: 5
 * Explanation: The best possible way to divide nums into 3 subarrays is: [1,3], [2,6,4], and [2]. This
 * choice is valid because i_k-1 - i_1 is 5 - 2 = 3 which is equal to dist. The total cost is nums[0] +
 * nums[2] + nums[5] which is 1 + 2 + 2 = 5.
 * It can be shown that there is no possible way to divide nums into 3 subarrays at a cost lower than 5.
 *
 * Example 2:
 *
 * Input: nums = [10,1,2,2,2,1], k = 4, dist = 3
 * Output: 15
 * Explanation: The best possible way to divide nums into 4 subarrays is: [10], [1], [2], and [2,2,1]. This
 * choice is valid because i_k-1 - i_1 is 3 - 1 = 2 which is less than dist. The total cost is nums[0] +
 * nums[1] + nums[2] + nums[3] which is 10 + 1 + 2 + 2 = 15.
 * The division [10], [1], [2,2,2], and [1] is not valid, because the difference between i_k-1 and i_1 is 5
 * - 1 = 4, which is greater than dist.
 * It can be shown that there is no possible way to divide nums into 4 subarrays at a cost lower than 15.
 *
 * Example 3:
 *
 * Input: nums = [10,8,18,9], k = 3, dist = 1
 * Output: 36
 * Explanation: The best possible way to divide nums into 3 subarrays is: [10], [8], and [18,9]. This choice
 * is valid because i_k-1 - i_1 is 2 - 1 = 1 which is equal to dist.The total cost is nums[0] + nums[1] +
 * nums[2] which is 10 + 8 + 18 = 36.
 * The division [10], [8,18], and [9] is not valid, because the difference between i_k-1 and i_1 is 3 - 1 =
 * 2, which is greater than dist.
 * It can be shown that there is no possible way to divide nums into 3 subarrays at a cost lower than 36.
 *
 * Constraints:
 *
 * - 3 <= n <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 3 <= k <= n
 *
 * - k - 2 <= dist <= n - 2
 */
public class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3 {
    public long minimumCost(int[] nums, int k, int dist) {
        int n = nums.length;
        int targetK = k - 1;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[m++] = sorted[i];
        }

        long[] bitSum = new long[m + 1];
        int[] bitCount = new int[m + 1];
        int maxPow2 = Integer.highestOneBit(m);

        long minExtra = Long.MAX_VALUE;
        for (int i = 1; i < n; i++) {
            int rank = Arrays.binarySearch(sorted, 0, m, nums[i]) + 1;
            update(rank, nums[i], 1, bitSum, bitCount, m);
            if (i > dist + 1) {
                int oldRank = Arrays.binarySearch(sorted, 0, m, nums[i - dist - 1]) + 1;
                update(oldRank, -nums[i - dist - 1], -1, bitSum, bitCount, m);
            }
            if (i >= targetK) {
                minExtra = Math.min(minExtra, query(targetK, bitSum, bitCount, sorted, m, maxPow2));
            }
        }
        return nums[0] + minExtra;
    }

    private void update(int idx, int val, int cnt, long[] bSum, int[] bCnt, int m) {
        for (; idx <= m; idx += idx & -idx) {
            bSum[idx] += val;
            bCnt[idx] += cnt;
        }
    }

    private long query(int k, long[] bSum, int[] bCnt, int[] sorted, int m, int maxPow2) {
        int idx = 0, curCnt = 0;
        long curSum = 0;
        for (int i = maxPow2; i > 0; i >>= 1) {
            if (idx + i <= m && curCnt + bCnt[idx + i] < k) {
                idx += i;
                curCnt += bCnt[idx];
                curSum += bSum[idx];
            }
        }
        if (curCnt < k) curSum += (long) (k - curCnt) * sorted[idx];
        return curSum;
    }
}
