package leetcode.binary_search.lc_2411_smallest_subarrays_with_maximum_bitwise_or.java;

// Problem: Smallest Subarrays With Maximum Bitwise OR
// Approach 3/3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 93.24% 🔥 | 🌟 O(N) 🌟 | 🔥 BM + Greedy + SW 🔥
// Source: https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2411 - Smallest Subarrays With Maximum Bitwise OR (Medium)
 *
 * You are given a 0-indexed array nums of length n, consisting of non-negative integers. For each index i
 * from 0 to n - 1, you must determine the size of the minimum sized non-empty subarray of nums starting at
 * i (inclusive) that has the maximum possible bitwise OR.
 *
 * - In other words, let B_ij be the bitwise OR of the subarray nums[i...j]. You need to find the smallest
 * subarray starting at i, such that bitwise OR of this subarray is equal to max(B_ik) where i <= k <= n -
 * 1.
 *
 * The bitwise OR of an array is the bitwise OR of all the numbers in it.
 *
 * Return an integer array answer of size n where answer[i] is the length of the minimum sized subarray
 * starting at i with maximum bitwise OR.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,0,2,1,3]
 * Output: [3,3,2,2,1]
 * Explanation:
 * The maximum possible bitwise OR starting at any index is 3.
 * - Starting at index 0, the shortest subarray that yields it is [1,0,2].
 * - Starting at index 1, the shortest subarray that yields the maximum bitwise OR is [0,2,1].
 * - Starting at index 2, the shortest subarray that yields the maximum bitwise OR is [2,1].
 * - Starting at index 3, the shortest subarray that yields the maximum bitwise OR is [1,3].
 * - Starting at index 4, the shortest subarray that yields the maximum bitwise OR is [3].
 * Therefore, we return [3,3,2,2,1].
 *
 * Example 2:
 *
 * Input: nums = [1,2]
 * Output: [2,1]
 * Explanation:
 * Starting at index 0, the shortest subarray that yields the maximum bitwise OR is of length 2.
 * Starting at index 1, the shortest subarray that yields the maximum bitwise OR is of length 1.
 * Therefore, we return [2,1].
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - 0 <= nums[i] <= 10^9
 */
public class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3 
{
    public int[] smallestSubarrays(int[] nums) 
    {
        int n = nums.length;
        int[] result = new int[n];

        // Step 2: Initialize latest array to track last seen position of each bit
        int[] latest = new int[32];
        Arrays.fill(latest, -1);

        // Step 3: Traverse the array from right to left
        for (int i = n - 1; i >= 0; i--) 
        {
            int farthest = i;  // Default: subarray ends at i

            // Step 4: Update latest seen positions for bits set in nums[i]
            for (int b = 0; b < 32; b++) 
            {
                if (((nums[i] >> b) & 1) != 0) 
                {
                    latest[b] = i;
                }

                // Step 5: For each bit, if seen, update farthest position needed
                if (latest[b] != -1) 
                {
                    farthest = Math.max(farthest, latest[b]);
                }
            }

            // Step 6: Store the length of smallest subarray starting at i
            result[i] = farthest - i + 1;
        }

        // Step 7: Return the result array
        return result;
    }
}
