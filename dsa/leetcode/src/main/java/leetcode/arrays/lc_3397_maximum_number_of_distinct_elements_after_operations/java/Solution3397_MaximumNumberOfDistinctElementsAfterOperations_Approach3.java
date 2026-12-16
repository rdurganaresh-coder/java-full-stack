package leetcode.arrays.lc_3397_maximum_number_of_distinct_elements_after_operations.java;

// Problem: Maximum Number of Distinct Elements After Operations
// Approach 3/3: 🤔 Still confused? See it INSTANTLY clear! | 100% Beats | Java / C++
// Source: https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3397 - Maximum Number of Distinct Elements After Operations (Medium)
 *
 * You are given an integer array nums and an integer k.
 *
 * You are allowed to perform the following operation on each element of the array at most once:
 *
 * - Add an integer in the range [-k, k] to the element.
 *
 * Return the maximum possible number of distinct elements in nums after performing the operations.
 *
 * Example 1:
 *
 * Input: nums = [1,2,2,3,3,4], k = 2
 *
 * Output: 6
 *
 * Explanation:
 *
 * nums changes to [-1, 0, 1, 2, 3, 4] after performing operations on the first four elements.
 *
 * Example 2:
 *
 * Input: nums = [4,4,4,4], k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * By adding -1 to nums[0] and 1 to nums[1], nums changes to [3, 5, 4, 4].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^9
 */
public class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3 {
    public int maxDistinctElements(int[] nums, int k) {
        if (nums.length <= (k * 2) + 1) return nums.length;
        Arrays.sort(nums);
        long current = Long.MIN_VALUE; 
        int res = 0;
        
        for (int num : nums) {
            long target = Math.max(current + 1, num - k);

            if (target <= num + k) {
                current = target;
                res++;
            } else {
                current = Math.max(current, num);
            }
        }
        
        return res;
    }
}
