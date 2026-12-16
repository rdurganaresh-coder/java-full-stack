package leetcode.stacks_queues.lc_2444_count_subarrays_with_fixed_bounds.java;

// Problem: Count Subarrays With Fixed Bounds
// Approach 2/2:  ✅💻Single-Pass 💯🚀+ Boundary Tracking 📌+ Subarray Counting 🧩|⚡CLEAN & EASY✅【C++/Py3/Java/JS】
// Source: https://leetcode.com/problems/count-subarrays-with-fixed-bounds/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2444 - Count Subarrays With Fixed Bounds (Hard)
 *
 * You are given an integer array nums and two integers minK and maxK.
 *
 * A fixed-bound subarray of nums is a subarray that satisfies the following conditions:
 *
 * - The minimum value in the subarray is equal to minK.
 *
 * - The maximum value in the subarray is equal to maxK.
 *
 * Return the number of fixed-bound subarrays.
 *
 * A subarray is a contiguous part of an array.
 *
 * Example 1:
 *
 * Input: nums = [1,3,5,2,7,5], minK = 1, maxK = 5
 * Output: 2
 * Explanation: The fixed-bound subarrays are [1,3,5] and [1,3,5,2].
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1], minK = 1, maxK = 1
 * Output: 10
 * Explanation: Every subarray of nums is a fixed-bound subarray. There are 10 possible subarrays.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^5
 *
 * - 1 <= nums[i], minK, maxK <= 10^6
 */
public class Solution2444_CountSubarraysWithFixedBounds_Approach2 {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        int pMin = -1, pMax = -1, bad = -1;
        long ans = 0;
        
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] == minK) pMin = i;
            if (nums[i] == maxK) pMax = i;
            if (nums[i] < minK || nums[i] > maxK) bad = i;
            if (pMin != -1 && pMax != -1) {
                ans += Math.max(0, Math.min(pMin, pMax) - bad);
            }
        }
        return ans;
    }
}
