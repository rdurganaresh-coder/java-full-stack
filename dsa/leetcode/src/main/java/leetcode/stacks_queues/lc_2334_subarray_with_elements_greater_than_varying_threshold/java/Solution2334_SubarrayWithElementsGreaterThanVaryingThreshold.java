package leetcode.stacks_queues.lc_2334_subarray_with_elements_greater_than_varying_threshold.java;

// Problem: Subarray With Elements Greater Than Varying Threshold
// Approach 1/1: Java Optimal Monotonic Stacks Solution O(N) Runtime and Memory
// Source: https://leetcode.com/problems/subarray-with-elements-greater-than-varying-threshold/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2334 - Subarray With Elements Greater Than Varying Threshold (Hard)
 *
 * You are given an integer array nums and an integer threshold.
 *
 * Find any subarray of nums of length k such that every element in the subarray is greater than threshold / k.
 *
 * Return the size of any such subarray. If there is no such subarray, return -1.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,3,4,3,1], threshold = 6
 * Output: 3
 * Explanation: The subarray [3,4,3] has a size of 3, and every element is greater than 6 / 3 = 2.
 * Note that this is the only valid subarray.
 *
 * Example 2:
 *
 * Input: nums = [6,5,6,5,8], threshold = 7
 * Output: 1
 * Explanation: The subarray [8] has a size of 1, and 8 > 7 / 1 = 7. So 1 is returned.
 * Note that the subarray [6,5] has a size of 2, and every element is greater than 7 / 2 = 3.5.
 * Similarly, the subarrays [6,5,6], [6,5,6,5], [6,5,6,5,8] also satisfy the given conditions.
 * Therefore, 2, 3, 4, or 5 may also be returned.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i], threshold <= 10^9
 */
public class Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold {
    public int validSubarraySize(int[] nums, int threshold) {
        int n=nums.length;
        Deque<Integer> stack=new ArrayDeque<>();
        for(int i=0;i<=n;i++){
            while(!stack.isEmpty() && (i==n || nums[i]<nums[stack.peek()])){
                int num = nums[stack.pop()];
                int len = stack.isEmpty() ? i : i-stack.peek()-1;
                if(num > threshold/len) return len;
            }
            stack.push(i);
        }
        return -1;
    }
}
